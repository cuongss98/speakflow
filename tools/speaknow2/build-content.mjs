#!/usr/bin/env node
// Builds app/src/main/assets/speaknow2/speaknow2.json from the local "Speak Now 2" folder.
// The source material is copyrighted (Oxford University Press): keep the source out of git,
// and the output only in a private repository, for personal use.
//
// Usage: node tools/speaknow2/build-content.mjs [projectRoot]
// Needs: pdftotext in PATH. Optional: FFPROBE=<path to ffprobe> to fill durations.
// Audio/video are encoded beforehand with ffmpeg into the same assets folder
// (commands in docs/SPEAKNOW2_PLAN.md). The review report goes to tools/speaknow2/review.md.

import { readFileSync, writeFileSync, existsSync, readdirSync, mkdirSync } from "node:fs";
import { join, basename } from "node:path";
import { inflateRawSync } from "node:zlib";
import { execFileSync } from "node:child_process";

const root = process.argv[2] ?? process.cwd();
const SRC = join(root, "Speak Now 2");
const OUT = join(root, "app", "src", "main", "assets", "speaknow2");
const REVIEW = join(root, "tools", "speaknow2", "review.md");
const DOCX = join(SRC, "Speak Now 2 - Class Audio Script.docx");
const DOC_DIR = join(SRC, "Speak Now 2 - iTools", "files", "button1", ".shared", "assets", "document");
const warnings = [];
const warn = (where, msg) => warnings.push({ where, msg });

// ---------- docx -> paragraphs ----------
function readZipEntry(zipPath, entryName) {
  const buf = readFileSync(zipPath);
  let eocd = buf.length - 22;
  while (eocd >= 0 && buf.readUInt32LE(eocd) !== 0x06054b50) eocd--;
  if (eocd < 0) throw new Error("not a zip: " + zipPath);
  let p = buf.readUInt32LE(eocd + 16);
  const count = buf.readUInt16LE(eocd + 10);
  for (let i = 0; i < count; i++) {
    const method = buf.readUInt16LE(p + 10);
    const csize = buf.readUInt32LE(p + 20);
    const nlen = buf.readUInt16LE(p + 28), xlen = buf.readUInt16LE(p + 30), clen = buf.readUInt16LE(p + 32);
    const local = buf.readUInt32LE(p + 42);
    const name = buf.toString("utf8", p + 46, p + 46 + nlen);
    if (name === entryName) {
      const lnlen = buf.readUInt16LE(local + 26), lxlen = buf.readUInt16LE(local + 28);
      const data = buf.subarray(local + 30 + lnlen + lxlen, local + 30 + lnlen + lxlen + csize);
      return method === 0 ? data : inflateRawSync(data);
    }
    p += 46 + nlen + xlen + clen;
  }
  throw new Error(`${entryName} not found in ${zipPath}`);
}

const decode = (s) => s.replace(/&lt;/g, "<").replace(/&gt;/g, ">").replace(/&quot;/g, '"')
  .replace(/&apos;/g, "'").replace(/&amp;/g, "&");

function docxParagraphs(path) {
  const xml = readZipEntry(path, "word/document.xml").toString("utf8");
  return xml.split("</w:p>").map((p) => {
    let text = "";
    for (const m of p.matchAll(/<w:t(?:\s[^>]*)?>([^<]*)<\/w:t>|<w:tab\/>|<w:br\/>/g)) {
      text += m[1] !== undefined ? decode(m[1]) : " ";
    }
    return text.replace(/ /g, " ").replace(/\s+/g, " ").trim();
  });
}

// ---------- audio script -> tracks ----------
const ACTIVITY = { conversation: "conversation", pronunciation: "pronunciation", listening: "listening" };
const SPEAKER_RE = /^(?:\d+\.\s*)?([A-Z][A-Za-z.'\/ -]{0,24}?)\s*:\s*(.+)$/;
const INSTRUCTION_RE = /^(Listen|Notice|Practice|Write|Check|Circle|Number|Complete|Then|Now|Match)\b/;
const HEADING_RE = /(syllable|sound|stress|intonation|\+|rising|falling|reduced|linked)/i;

function parseAudioScript(paras) {
  const tracks = [];
  let cur = null, lessonNo = 0, lessonTitle = "";
  const lessons = new Map();
  for (const rawLine of paras) {
    // page numbers of the book appear as bare digits, sometimes glued before a header
    const line = rawLine.replace(/^\d+\s+(?=\[CD)/, "").replace(/^Narrator:\s*(?=page\s)/i, "");
    if (!line || /^\d+$/.test(line)) continue;
    const h = line.match(/^\[CD\s*(\d)\s*Track\s*(\d+)\]\s*:?\s*(.*)$/);
    if (h) {
      cur = { cd: +h[1], track: +h[2], lesson: lessonNo, header: [], lines: [] };
      tracks.push(cur);
      if (h[3]) cur.header.push(h[3]);
      continue;
    }
    if (!cur) continue;
    const l = line.match(/^Lesson\s+(\d+)\s*:\s*(.+)$/);
    if (l) {
      lessonNo = +l[1]; lessonTitle = l[2].trim();
      if (lessonTitle === lessonTitle.toUpperCase()) // some titles are in capitals in the script
        lessonTitle = lessonTitle.toLowerCase().replace(/^\w|\bi\b/g, (c) => c.toUpperCase());
      lessons.set(lessonNo, lessonTitle);
      cur.lesson = lessonNo;
      continue;
    }
    const pg = line.match(/^page\s+(\d+)\s*,\s*(\w+)\s*,?\s*(.*?)\.?$/i);
    if (pg && cur.page === undefined) {
      cur.page = +pg[1];
      cur.activity = ACTIVITY[pg[2].toLowerCase()] ?? pg[2].toLowerCase();
      cur.part = pg[3].trim() || null;
      continue;
    }
    cur.lines.push(line);
  }

  const out = [];
  for (const t of tracks) {
    const id = `CD${t.cd}_T${String(t.track).padStart(2, "0")}`;
    if (t.page === undefined) { // the CD intro tracks
      if (t.track !== 1) warn(id, "no 'page N, Activity' line; skipped");
      continue;
    }
    const instr = [];
    let i = 0;
    while (i < t.lines.length && INSTRUCTION_RE.test(t.lines[i]) && !SPEAKER_RE.test(t.lines[i])) instr.push(t.lines[i++]);
    const body = t.lines.slice(i);
    const track = {
      id, cd: t.cd, track: t.track, unit: Math.ceil(t.lesson / 4), lesson: t.lesson,
      page: t.page, activity: t.activity, part: t.part,
      instruction: instr.join(" ") || null,
      audio: `audio/SN2_SB_${id}.ogg`, durationMs: null,
    };
    if (t.activity === "pronunciation") {
      const groups = [];
      for (const raw of body) {
        const text = raw.replace(SPEAKER_RE, (_, _s, rest) => rest).trim();
        const isHeading = HEADING_RE.test(text) && text.split(" ").length <= 6 && !/[.?!]$/.test(text);
        if (isHeading || groups.length === 0) groups.push({ heading: isHeading ? text : null, items: [] });
        if (!isHeading) groups[groups.length - 1].items.push(text);
      }
      track.groups = groups;
    } else {
      const turns = [];
      let item = null; // listening tracks are split into numbered parts "1.", "2. text"
      for (const raw of body) {
        const num = raw.match(/^(\d+)\.\s*(.*)$/);
        if (num) item = +num[1];
        if (num && !num[2]) continue;
        const m = raw.match(SPEAKER_RE);
        const tag = item !== null ? { item } : {};
        if (m) turns.push({ speaker: m[1].trim(), text: m[2].trim(), ...tag });
        else if (num) turns.push({ speaker: null, text: num[2].trim(), ...tag });
        else if (turns.length) {
          turns[turns.length - 1].text += " " + raw;
          warn(id, `line without speaker joined to previous turn: "${raw.slice(0, 60)}"`);
        } else turns.push({ speaker: null, text: raw });
      }
      for (let k = 1; k < turns.length; k++) {
        if (t.activity === "conversation" && turns[k].speaker && turns[k].speaker === turns[k - 1].speaker)
          warn(id, `same speaker twice in a row (${turns[k].speaker}) at turn ${k + 1}: check the script`);
      }
      track.turns = turns;
      track.speakers = [...new Set(turns.map((x) => x.speaker).filter(Boolean))];
    }
    out.push(track);
  }
  return { tracks: out, lessons };
}

// Conversation C = Conversation A plus two sentences: compute them as the answer.
const sentences = (s) => s.match(/[^.!?…]+[.!?…]*/g)?.map((x) => x.trim()).filter(Boolean) ?? [];
function addExtraSentences(tracks) {
  for (const c of tracks) {
    if (c.activity !== "conversation" || !/^C\b/.test(c.part ?? "")) continue;
    const a = tracks.find((x) => x.lesson === c.lesson && x.activity === "conversation" && /^A\b/.test(x.part ?? ""));
    if (!a) continue;
    const known = new Set(a.turns.flatMap((x) => sentences(x.text)).map(norm));
    c.variantOf = a.id;
    c.extraSentences = c.turns.flatMap((x) => sentences(x.text).filter((s) => !known.has(norm(s))).map((s) => ({ speaker: x.speaker, text: s })));
    if (c.extraSentences.length !== 2) warn(c.id, `expected 2 extra sentences vs ${a.id}, found ${c.extraSentences.length}`);
  }
}
const norm = (s) => s.toLowerCase().replace(/[’']/g, "'").replace(/[^a-z0-9' ]/g, "").replace(/\s+/g, " ").trim();

// ---------- PDFs ----------
function pdfText(path) {
  return execFileSync("pdftotext", ["-layout", "-enc", "UTF-8", path, "-"], { encoding: "utf8" })
    .split(/\r?\n/)
    .filter((l) => !/Oxford University Press|reproduce for classroom use|^\s*Speak Now 2\s*$/.test(l))
    .join("\n").replace(/�/g, "–").replace(/[‐‑]/g, "-").replace(/[\u0000-\u0008\u000B-\u001F]/g, " ")
    .replace(/\n{3,}/g, "\n\n").trim();
}
function findPdfs() {
  const map = {};
  if (!existsSync(DOC_DIR)) return map;
  for (const d of readdirSync(DOC_DIR)) {
    for (const f of readdirSync(join(DOC_DIR, d))) if (f.endsWith(".pdf")) map[basename(f, ".pdf")] = join(DOC_DIR, d, f);
  }
  return map;
}

// Short dialogue lines in vocabulary worksheets → extra speaking drills.
function miniDialogues(text) {
  const out = [];
  let cur = null;
  for (const raw of text.split("\n")) {
    const line = raw.trim();
    if (!line) continue;
    const m = line.match(/^([A-Z][A-Za-z ]{0,20}):\s*(.+)$/);
    if (m && !/^(Part|Lesson|Example)/.test(m[1])) {
      cur = { speaker: m[1].trim(), text: m[2].replace(/\s{2,}.*$/, "").trim() };
      out.push(cur);
    } else if (cur && /^\s{2,}\S/.test(raw) && !/^\d+\.|^Part\b/.test(line) && line.length < 90 && /[a-z]/.test(line)) {
      cur.text += " " + line;
    } else cur = null;
  }
  return out.filter((x) => x.text.split(" ").length >= 2 && x.text.split(" ").length <= 25);
}

// Answer key → sections keyed "L1 Vocabulary", "L1-4 Video Cloze", ...
function answerKeySections(text) {
  const sections = {}, topics = {};
  let key = null;
  for (const line of text.split("\n")) {
    const m = line.match(/^Lessons?\s+(\d+(?:-\d+)?)\s+(Vocabulary|Reading & Writing|Video Cloze|Grammar(?: [AB])?)\s*(.*)$/);
    if (m) {
      key = `L${m[1]} ${m[2]}`;
      sections[key] = [];
      if (m[3].trim() && !m[1].includes("-")) topics[+m[1]] = m[3].trim();
      continue;
    }
    if (key && !/Speak Now 2 Worksheets|Answer Key|^\s*\d+\s*$/.test(line)) sections[key].push(line);
  }
  for (const k of Object.keys(sections)) sections[k] = sections[k].join("\n").trim();
  return { sections, topics };
}

function clozeAnswers(text) {
  // the key is laid out in two columns: "1. text      9. updated"
  return [...text.matchAll(/(?:^|\s{2,})(\d+)\.\s+(\S.*?)(?=\s{2,}\d+\.|\s*$)/gm)]
    .map((m) => ({ n: +m[1], answer: m[2].trim() })).sort((a, b) => a.n - b.n);
}

// ---------- durations ----------
function durationMs(file) {
  if (!process.env.FFPROBE || !existsSync(file)) return null;
  try {
    const s = execFileSync(process.env.FFPROBE, ["-v", "error", "-show_entries", "format=duration", "-of", "csv=p=0", file],
      { encoding: "utf8", stdio: ["ignore", "pipe", "pipe"] });
    return Math.round(parseFloat(s) * 1000);
  } catch (e) {
    warn(basename(file), "ffprobe could not read the file (incomplete encode?)");
    return null;
  }
}

// ---------- main ----------
const { tracks, lessons } = parseAudioScript(docxParagraphs(DOCX));
addExtraSentences(tracks);
const pdfs = findPdfs();
const ak = pdfs.SN2_WKS_AK ? answerKeySections(pdfText(pdfs.SN2_WKS_AK)) : { sections: {}, topics: {} };

const mp3s = new Set();
const avDir = join(SRC, "Speak Now 2 - Video & Audio");
for (const d of readdirSync(avDir)) for (const f of readdirSync(join(avDir, d))) if (f.endsWith(".mp3")) mp3s.add(f);
for (const t of tracks) {
  const mp3 = `SN2_SB_${t.id}.mp3`;
  if (!mp3s.delete(mp3)) warn(t.id, `no source audio ${mp3}`);
  t.durationMs = durationMs(join(OUT, t.audio));
}
for (const left of mp3s) warn(left, "audio file has no script entry");

const units = [];
for (let u = 1; u <= 8; u++) {
  const first = (u - 1) * 4 + 1, range = `${first}-${first + 3}`;
  const videoPdf = pdfs[`SN2_VIDEO_L${range}`];
  const grammarKeys = Object.keys(pdfs).filter((k) => k === `SN2_Grammar_W${u}` || k.startsWith(`SN2_Grammar_W${u}_`));
  const videoDir = join(OUT, "video");
  const videoName = existsSync(videoDir) && readdirSync(videoDir).find((f) => new RegExp(`^SN2_U${u}(_\\w+)?\\.mp4$`).test(f));
  const videoFile = videoName ? `video/${videoName}` : `video/SN2_U${u}.mp4`;
  units.push({
    unit: u,
    topic: ak.topics[first] ?? null,
    video: existsSync(join(OUT, videoFile)) ? {
      file: videoFile,
      durationMs: durationMs(join(OUT, videoFile)),
      clozeText: videoPdf ? pdfText(videoPdf) : null,
      clozeAnswers: clozeAnswers(ak.sections[`L${range} Video Cloze`] ?? ""),
    } : null,
    grammar: grammarKeys.map((k) => ({ id: k, text: pdfText(pdfs[k]) })),
    lessons: [first, first + 1, first + 2, first + 3].map((n) => {
      const vocab = pdfs[`SN2_Vocab_L${n}`] ? pdfText(pdfs[`SN2_Vocab_L${n}`]) : null;
      const rw = pdfs[`SN2_RW_L${n}`] ? pdfText(pdfs[`SN2_RW_L${n}`]) : null;
      if (!vocab) warn(`L${n}`, "no vocabulary worksheet");
      return {
        lesson: n,
        title: lessons.get(n) ?? null,
        tracks: tracks.filter((t) => t.lesson === n),
        vocabulary: vocab && { text: vocab, drills: miniDialogues(vocab), answers: ak.sections[`L${n} Vocabulary`] ?? null },
        readingWriting: rw && { text: rw, answers: ak.sections[`L${n} Reading & Writing`] ?? null },
      };
    }),
  });
}

const stats = {
  units: units.length,
  lessons: units.reduce((a, u) => a + u.lessons.length, 0),
  tracks: tracks.length,
  byActivity: tracks.reduce((a, t) => ({ ...a, [t.activity]: (a[t.activity] ?? 0) + 1 }), {}),
  turns: tracks.reduce((a, t) => a + (t.turns?.length ?? 0), 0),
  vocabDrills: units.flatMap((u) => u.lessons).reduce((a, l) => a + (l.vocabulary?.drills.length ?? 0), 0),
  videos: units.filter((u) => u.video).length,
  warnings: warnings.length,
};

mkdirSync(OUT, { recursive: true });
writeFileSync(join(OUT, "speaknow2.json"), JSON.stringify({ schema: 1, title: "Speak Now 2", stats, units }, null, 1));
writeFileSync(REVIEW,
  `# Speak Now 2 content review\n\n\`\`\`json\n${JSON.stringify(stats, null, 2)}\n\`\`\`\n\n## Warnings (${warnings.length})\n\n` +
  warnings.map((w) => `- **${w.where}**: ${w.msg}`).join("\n") + "\n");
console.log(JSON.stringify(stats, null, 2));
