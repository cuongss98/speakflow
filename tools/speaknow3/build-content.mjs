#!/usr/bin/env node
// Builds app/src/main/assets/speaknow3/speaknow3.json from the local "Speak Now 3" folder.
// The source material is copyrighted (Oxford University Press): keep the source out of git,
// and the output only in a private repository, for personal use.
//
// Steps (see docs/SPEAKNOW2_PLAN.md §9):
//   1. powershell -File tools/speaknow3/extract-office.ps1 .   (.doc -> .docx, .ppt -> .txt; needs Word/PowerPoint)
//   2. FFMPEG=<ffmpeg> bash tools/speaknow3/encode-media.sh .   (audio/video into the assets folder)
//   3. FFPROBE=<ffprobe> node tools/speaknow3/build-content.mjs .
// The review report goes to tools/speaknow3/review.md.
//
// Differences from Speak Now 2: the audio script is a Word 97 .doc, there are no clean worksheet
// PDFs (the Workbook, Teacher's and Student's books are scans with an unusable OCR layer), but
// there are video scripts (.docx) and grammar slide decks (.ppt).

import { readFileSync, writeFileSync, existsSync, readdirSync, mkdirSync } from "node:fs";
import { join, basename } from "node:path";
import { inflateRawSync } from "node:zlib";
import { execFileSync } from "node:child_process";

const root = process.argv[2] ?? process.cwd();
const SRC = join(root, "Speak Now 3");
const EXTRACTED = join(SRC, "_extracted");
const OUT = join(root, "app", "src", "main", "assets", "speaknow3");
const REVIEW = join(root, "tools", "speaknow3", "review.md");
const AUDIO_DOCX = join(EXTRACTED, "audio-script.docx");
const VIDEO_DOCX = join(SRC, "Speak Now 3 - Video Scripts.docx");
const GRAMMAR_DIR = join(EXTRACTED, "grammar");
const PREFIX = "SN3";
const warnings = [];
const warn = (where, msg) => warnings.push({ where, msg });

// Unit themes, from the contents page of the Workbook (a scan: read by hand, the OCR is garbled).
const TOPICS = ["People", "Vacation", "Errands", "Stories", "Friends", "Business", "Culture", "Future"];

// Lesson titles that are wrong in the audio script (checked against the Student's/Teacher's book).
const TITLE_FIXES = { 27: "What will happen if…?" };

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
const SPEAKER_RE = /^(?:\d+\.\s*)?_?\s*([A-Z][A-Za-z.'\/ -]{0,24}?)\s*:\s*(.+)$/;
const INSTRUCTION_RE = /^(Listen|Notice|Practice|Write|Check|Circle|Number|Complete|Then|Now|Match|Underline|Mark|Read|Look)\b/;
const HEADING_RE = /(syllable|sound|stress|intonation|\+|rising|falling|reduced|linked|thought group)/i;
const PAGE_RE = /^page\s+(\d+)\s*[,.]\s*(conversation|pronunciation|listening)\s*,?\s*(.*?)\.?$/i;
// "Conversation Part C" with no page number (CD2 Track 34)
const PAGELESS_RE = /^(conversation|pronunciation|listening)\s*,?\s*(?:part\s+)?([A-D](?:\s+and\s+[A-D])?)\.?$/i;

const sentenceCase = (s) => s.toLowerCase().replace(/^\w|\bi\b/g, (c) => c.toUpperCase());

function parseAudioScript(paras) {
  const tracks = [];
  let cur = null, lessonNo = 0;
  const lessons = new Map();
  for (const rawLine of paras) {
    let line = rawLine.replace(/^\d+\s+(?=\[CD)/, "").replace(/^Narrator:\s*(?=page\s)/i, "");
    if (!line || /^\d+$/.test(line)) continue; // bare digits: lesson numbers printed as page markers
    const h = line.match(/^\[CD\s*(\d)\s*Track\s*(\d+)\]\s*:?\s*(.*)$/);
    if (h) {
      let track = +h[2];
      // a header number used twice ([CD1 Track 38] stands where Track 40 should be): renumber it
      // to follow the previous track, when that number is free
      const prev = tracks[tracks.length - 1];
      if (tracks.some((x) => x.cd === +h[1] && x.track === track) && prev?.cd === +h[1]) {
        const next = prev.track + 1;
        warn(`CD${h[1]}_T${String(next).padStart(2, "0")}`, `header "[CD${h[1]} Track ${track}]" used twice: renumbered to Track ${next} (audio duration checked)`);
        track = next;
      }
      cur = { cd: +h[1], track, lesson: lessonNo, lines: [] };
      tracks.push(cur);
      continue;
    }
    if (!cur) continue;
    // the next lesson number, printed as a page marker, is sometimes glued to the last line ("dog food23")
    const glued = line.match(/^(.*[^\d\s])(\d{1,2})$/);
    if (glued && +glued[2] === lessonNo + 1) {
      warn(`CD${cur.cd}_T${String(cur.track).padStart(2, "0")}`, `lesson marker "${glued[2]}" removed from "${line.slice(-40)}"`);
      line = glued[1];
    }
    const l = line.match(/^Lesson\s+(\d+)\s*:?\s+(.+)$/);
    if (l) {
      lessonNo = +l[1];
      let title = l[2].trim();
      if (title === title.toUpperCase()) title = sentenceCase(title); // most titles are in capitals
      if (TITLE_FIXES[lessonNo]) {
        warn(`L${lessonNo}`, `title "${title}" in the audio script replaced by "${TITLE_FIXES[lessonNo]}"`);
        title = TITLE_FIXES[lessonNo];
      }
      lessons.set(lessonNo, title);
      cur.lesson = lessonNo;
      continue;
    }
    if (cur.page === undefined) {
      const pg = line.match(PAGE_RE);
      if (pg) {
        cur.page = +pg[1];
        cur.activity = pg[2].toLowerCase();
        cur.part = pg[3].trim() || null;
        continue;
      }
      const pl = line.match(PAGELESS_RE);
      if (pl) {
        cur.pagelessFrom = line;
        cur.activity = pl[1].toLowerCase();
        cur.part = pl[2].trim();
        continue;
      }
    }
    cur.lines.push(line);
  }

  const out = [];
  for (const [ti, t] of tracks.entries()) {
    const id = `CD${t.cd}_T${String(t.track).padStart(2, "0")}`;
    if (t.pagelessFrom) {
      const prev = tracks.slice(0, ti).reverse().find((x) => x.lesson === t.lesson && x.page !== undefined);
      if (prev) {
        t.page = prev.page;
        warn(id, `header "${t.pagelessFrom}" has no page number: page ${prev.page} taken from the previous track`);
      }
    }
    if (t.page === undefined) { // the CD intro tracks
      if (t.track !== 1) warn(id, "no 'Page N, Activity' line; skipped");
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
      audio: `audio/${PREFIX}_SB_${id}.ogg`, durationMs: null,
    };
    if (t.activity === "pronunciation") {
      const groups = [];
      // "1. Let me just confirm that. 2. Could you give me your phone number?" is one paragraph
      for (const raw of body.flatMap((x) => x.split(/\s+(?=\d+\.\s)/))) {
        const text = raw.replace(/^\d+\.\s*/, "").trim();
        const isHeading = HEADING_RE.test(text) && text.split(" ").length <= 6 && !/[.?!]$/.test(text);
        if (isHeading || groups.length === 0) groups.push({ heading: isHeading ? text : null, items: [] });
        // keep "A: ..." / "B: ..." speakers: they are part of the drill
        if (!isHeading && text) groups[groups.length - 1].items.push(text);
      }
      track.groups = groups;
    } else {
      const turns = [];
      let item = null; // listening tracks are split into numbered parts "1.", "2. text"
      for (const raw of body) {
        const num = raw.match(/^(\d+)\.\s*(.*)$/);
        if (num) item = +num[1];
        if (num && !num[2]) continue;
        let m = raw.match(SPEAKER_RE);
        const tag = item !== null ? { item } : {};
        if (!m) {
          // "Brandon Yeah." – a known speaker of this track with the colon missing
          const known = new Set(turns.map((x) => x.speaker).filter(Boolean));
          const k = raw.replace(/^\d+\.\s*/, "").match(/^([A-Z][a-z]+)\s+([A-Z].*)$/);
          if (k && known.has(k[1])) {
            m = [raw, k[1], k[2]];
            warn(id, `missing colon after speaker fixed: "${raw.slice(0, 50)}"`);
          }
        }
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

// Conversation C = Conversation A plus two or three sentences: compute them as the answer.
const NUMBER_WORDS = { one: 1, two: 2, three: 3, four: 4 };
const sentences = (s) => s.match(/[^.!?…]+[.!?…]*/g)?.map((x) => x.trim()).filter(Boolean) ?? [];
const norm = (s) => s.toLowerCase().replace(/[’']/g, "'").replace(/[^a-z0-9' ]/g, "").replace(/\s+/g, " ").trim();
function addExtraSentences(tracks) {
  for (const c of tracks) {
    if (c.activity !== "conversation" || !/^C\b/.test(c.part ?? "")) continue;
    const a = tracks.find((x) => x.lesson === c.lesson && x.activity === "conversation" && /^A\b/.test(x.part ?? ""));
    if (!a) { warn(c.id, "Conversation C without a Conversation A in the same lesson"); continue; }
    c.variantOf = a.id;
    // compare turn by turn when C has the same turns as A: a sentence such as "I'm not sure." can be
    // new in one turn while being said in another turn of A (CD2_T16)
    const sameShape = a.turns.length === c.turns.length && a.turns.every((x, k) => x.speaker === c.turns[k].speaker);
    const allA = new Set(a.turns.flatMap((x) => sentences(x.text)).map(norm));
    c.extraSentences = c.turns.flatMap((x, k) => {
      const known = sameShape ? new Set(sentences(a.turns[k].text).map(norm)) : allA;
      return sentences(x.text).filter((s) => !known.has(norm(s))).map((s) => ({ speaker: x.speaker, text: s }));
    });
    const word = (c.instruction ?? "").match(/write the (\w+) extra sentences/i)?.[1]?.toLowerCase();
    const expected = NUMBER_WORDS[word] ?? null;
    if (expected === null) warn(c.id, "instruction does not say how many extra sentences");
    else if (c.extraSentences.length !== expected)
      warn(c.id, `expected ${expected} extra sentences vs ${a.id}, found ${c.extraSentences.length}: ` +
        c.extraSentences.map((x) => `"${x.text}"`).join(", "));
  }
}

// ---------- video scripts ----------
function parseVideoScripts(paras) {
  const units = new Map();
  let cur = null;
  for (const line of paras) {
    if (!line) continue;
    const u = line.match(/^unit\s+(\d+)$/i);
    if (u) { cur = []; units.set(+u[1], cur); continue; }
    if (!cur) continue;
    const m = line.match(/^([A-Z][A-Za-z.'\/ ,&-]{0,40}?)\s*:\s*(.+)$/);
    if (m) cur.push({ speaker: m[1].trim(), text: m[2].trim() });
    else if (cur.length) {
      cur[cur.length - 1].text += " " + line;
      warn("video script", `line without speaker joined to previous line: "${line.slice(0, 60)}"`);
    } else cur.push({ speaker: null, text: line });
  }
  return units;
}

// ---------- grammar slides ----------
// Slide decks repeat the same text on several slides (animation steps): keep each line once,
// drop slide numbers, quiz feedback and credits.
function grammarText(raw) {
  const seen = new Set();
  const out = [];
  for (const slide of raw.split(/^--- slide \d+$/m)) {
    const lines = [];
    for (const l of slide.split(/\r?\n/)) {
      const line = l.replace(/\s+/g, " ").trim();
      if (!line || /^\d+$/.test(line) || /^(correct|incorrect|the end|or)$/i.test(line) || /^created by\b/i.test(line)) continue;
      const key = norm(line);
      if (!key || seen.has(key)) continue;
      seen.add(key);
      lines.push(line);
    }
    if (lines.length) out.push(lines.join("\n"));
  }
  return out.join("\n\n");
}

function grammarDocs() {
  const byUnit = new Map();
  if (!existsSync(GRAMMAR_DIR)) { warn("grammar", `missing ${GRAMMAR_DIR}: run extract-office.ps1 first`); return byUnit; }
  for (const f of readdirSync(GRAMMAR_DIR).filter((x) => x.endsWith(".txt")).sort()) {
    // "BK 3 Unit 1 to 4 Uses of Need.txt": the numbers are lessons (Unit 1 = Lessons 1–4)
    const m = f.match(/^BK 3 Unit (\d+) to (\d+) (.+)\.txt$/);
    if (!m) { warn(f, "unexpected grammar file name; skipped"); continue; }
    const unit = Math.ceil(+m[1] / 4);
    if (Math.ceil(+m[2] / 4) !== unit) warn(f, "lesson range spans two units");
    // a typo in one file name: "Anything, Anyone, Noting, No One"
    const title = m[3].replace(/\bNoting\b/, "Nothing");
    const text = grammarText(readFileSync(join(GRAMMAR_DIR, f), "utf8"));
    if (!byUnit.has(unit)) byUnit.set(unit, []);
    byUnit.get(unit).push({ id: title, text });
  }
  return byUnit;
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
if (!existsSync(AUDIO_DOCX)) throw new Error(`missing ${AUDIO_DOCX}: run tools/speaknow3/extract-office.ps1 first`);
const { tracks, lessons } = parseAudioScript(docxParagraphs(AUDIO_DOCX));
addExtraSentences(tracks);
const videoScripts = existsSync(VIDEO_DOCX) ? parseVideoScripts(docxParagraphs(VIDEO_DOCX)) : new Map();
const grammar = grammarDocs();

const mp3s = new Set();
const avDir = join(SRC, "Speak Now 3 - Video & Audio");
for (const d of readdirSync(avDir)) for (const f of readdirSync(join(avDir, d))) if (f.endsWith(".mp3")) mp3s.add(f);
for (const t of tracks) {
  const mp3 = `${PREFIX}_SB_${t.id}.mp3`;
  if (!mp3s.delete(mp3)) warn(t.id, `no source audio ${mp3}`);
  if (!existsSync(join(OUT, t.audio))) warn(t.id, `no encoded audio ${t.audio}`);
  t.durationMs = durationMs(join(OUT, t.audio));
}
for (const left of mp3s) warn(left, "audio file has no script entry");

const units = [];
for (let u = 1; u <= 8; u++) {
  const first = (u - 1) * 4 + 1;
  const videoDir = join(OUT, "video");
  const videoName = existsSync(videoDir) && readdirSync(videoDir).find((f) => new RegExp(`^${PREFIX}_U${u}(_\\w+)?\\.mp4$`).test(f));
  if (!videoName) warn(`U${u}`, "no encoded video");
  const script = videoScripts.get(u) ?? [];
  if (!script.length) warn(`U${u}`, "no video script");
  if (!grammar.get(u)?.length) warn(`U${u}`, "no grammar presentation");
  units.push({
    unit: u,
    topic: TOPICS[u - 1],
    video: videoName ? {
      file: `video/${videoName}`,
      durationMs: durationMs(join(videoDir, videoName)),
      clozeText: null,
      clozeAnswers: [],
      script,
    } : null,
    grammar: grammar.get(u) ?? [],
    lessons: [first, first + 1, first + 2, first + 3].map((n) => {
      if (!lessons.has(n)) warn(`L${n}`, "lesson title not found in the audio script");
      const lt = tracks.filter((t) => t.lesson === n);
      if (!lt.length) warn(`L${n}`, "no tracks");
      return { lesson: n, title: lessons.get(n) ?? null, tracks: lt, vocabulary: null, readingWriting: null };
    }),
  });
}

const stats = {
  units: units.length,
  lessons: units.reduce((a, u) => a + u.lessons.length, 0),
  tracks: tracks.length,
  byActivity: tracks.reduce((a, t) => ({ ...a, [t.activity]: (a[t.activity] ?? 0) + 1 }), {}),
  turns: tracks.reduce((a, t) => a + (t.turns?.length ?? 0), 0),
  variants: tracks.filter((t) => t.variantOf).length,
  videos: units.filter((u) => u.video).length,
  videoLines: units.reduce((a, u) => a + (u.video?.script.length ?? 0), 0),
  grammarDocs: units.reduce((a, u) => a + u.grammar.length, 0),
  warnings: warnings.length,
};

mkdirSync(OUT, { recursive: true });
writeFileSync(join(OUT, "speaknow3.json"), JSON.stringify({ schema: 1, title: "Speak Now 3", stats, units }, null, 1));
writeFileSync(REVIEW,
  `# Speak Now 3 content review\n\n\`\`\`json\n${JSON.stringify(stats, null, 2)}\n\`\`\`\n\n## Warnings (${warnings.length})\n\n` +
  warnings.map((w) => `- **${w.where}**: ${w.msg}`).join("\n") + "\n");
console.log(JSON.stringify(stats, null, 2));
if (warnings.length) console.log(warnings.map((w) => `${w.where}: ${w.msg}`).join("\n"));
