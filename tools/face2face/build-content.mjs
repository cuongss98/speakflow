#!/usr/bin/env node
// Builds the face2face Elementary, Intermediate and Upper-Intermediate courses for SpeakFlow:
// app/src/main/assets/f2f<level>/f2f<level>.json + audio/R<unit>_<n>.ogg, and tools/face2face/review-<level>.md.
//
// Inputs:
//   tools/face2face/ocr-<level>/      Windows OCR of the Student's Book (tools/workplace/ocr-pdf.ps1)
//   tools/face2face/marks/<level><cd>.tsv  times of the spoken labels "Recording 2 point 3" on each CD
//                                      (find-marks.ps1); the audio of a recording runs from the end of its
//                                      label to the start of the next one
//   $F2F_SRC (default C:/Dev/FacetoFace)  the CD mp3s, only needed to cut audio
//
// Only conversations and pronunciation drills are kept (the user's choice, 2026-12-14): a recording
// with two or more speakers and short turns is a conversation; a list of short lines without speakers
// is a drill; long listening texts (monologues, interviews, stories) are left out.
//
// Usage: FFMPEG=<ffmpeg> node tools/face2face/build-content.mjs [projectRoot] [elem|int|upper ...]
import { existsSync, mkdirSync, readFileSync, readdirSync, renameSync, rmSync, statSync, writeFileSync } from "node:fs";
import { join } from "node:path";
import { execFileSync } from "node:child_process";
import { recordings, toTurns, parseLabel } from "./scripts.mjs";
import { pageRows } from "../workplace/layout.mjs";
import { fix, splitDrill, known } from "./fix.mjs";

const ROOT = process.argv[2] ?? ".";
const ONLY = process.argv.slice(3);
const TOOLS = join(ROOT, "tools/face2face");
const SRC = process.env.F2F_SRC ?? "C:/Dev/FacetoFace";
const FFMPEG = process.env.FFMPEG ?? "ffmpeg";

const BOOKS = {
  elem: {
    asset: "f2felem", title: "face2face Elementary",
    // Unit topics as printed on each unit's first page (the OCR of the contents is too broken to use).
    topics: ["Meeting people", "People and possessions", "Daily life", "Time off", "Homes and shops", "Good times, bad times",
      "Films, music, news", "Holiday", "All in a day's work", "Mind and body", "Future plans", "Life experiences"],
    cds: ["Face2Face (Elementary)/Face to Face Elementary CD1.mp3", "Face2Face (Elementary)/Face to Face Elementary CD2.mp3", "Face2Face (Elementary)/Face to Face Elementary CD3.mp3"],
  },
  int: {
    asset: "f2fint", title: "face2face Intermediate",
    // Unit 1's title is cut off in the scan ("How d... you"); "How do you feel?" fits its lessons (Be happy!).
    topics: ["How do you feel?", "We haven't got time", "The tourist trade", "Born to be wild", "Home truths", "Decisions and choices",
      "Technology", "One world", "Look after yourself", "Happy ever after?", "All part of the job", "Real or imaginary"],
    cds: ["Face2Face Intermediate Level/Face2Face_Intermediate_CD1.mp3", "Face2Face Intermediate Level/Face2Face_Intermediate_CD2.mp3", "Face2Face Intermediate Level/Face2Face_Intermediate_CD3.mp3"],
  },
  upper: {
    asset: "f2fupper", title: "face2face Upper-Intermediate",
    topics: ["A life of learning", "Time for a change", "It's against the law", "Telling stories", "Nature's best", "Breaking codes",
      "Small world", "Making ends meet", "Out and about", "The great divide", "Making a living", "That's weird!"],
    cds: ["Face2Face Level Upper Intermediate/Face2Face_Upper-Intermediate_CD1.mp3", "Face2Face Level Upper Intermediate/Face2Face_Upper-Intermediate_CD2.mp3", "Face2Face Level Upper Intermediate/Face2Face_Upper-Intermediate_CD3.mp3"],
  },
};

const pad3 = (n) => String(n).padStart(3, "0");
const pageText = (dir, p) => readFileSync(join(dir, `p${pad3(p)}.txt`), "utf8");
const pagesOf = (dir) => readdirSync(dir).filter((f) => /^p\d{3}\.txt$/.test(f)).map((f) => +f.slice(1, 4)).sort((a, b) => a - b);
const unitNo = (s) => +s.replace(/[Il]/g, "1").replace(/O/g, "0");
const LETTERS = "ABCD";

// ---------- lessons: titles from the contents pages, start pages from the unit pages ----------

function lessonsOf(dir) {
  const pages = pagesOf(dir);
  const found = new Map();
  const topics = new Map();
  for (const p of pages.slice(0, 12)) {
    const lines = pageText(dir, p).split("\n").map((l) => l.trim());
    lines.forEach((l, i) => {
      const m = /^([1-9IlO][0-9IlO]?)\s?([A-D])\s+(\S.{2,60})$/.exec(l);
      if (!m) return;
      const unit = unitNo(m[1]);
      if (unit < 1 || unit > 12) return;
      const key = `${unit}${m[2]}`;
      if (!found.has(key)) found.set(key, { unit, letter: m[2], title: fix(m[3]).replace(/\s+p\d+$/, "") });
      // The unit topic is printed just above its lesson A.
      if (m[2] === "A" && !topics.has(unit)) {
        for (let j = i - 1; j >= Math.max(0, i - 3); j--) {
          const t = lines[j];
          if (/^[A-Z][a-z]+(?:[ ,&]+[a-z]+){0,4}$/.test(t) && !/^(Grammar|Vocabulary|Real World|Help|Reading|Listening|Vocabula|Hel)/.test(t)) { topics.set(unit, t); break; }
        }
      }
    });
  }
  // Contents laid out as a table (Upper-Intermediate): the code and the title are cells of one row.
  for (const p of pages.slice(0, 12)) {
    for (const r of pageRows(dir, p, p)) {
      const i = r.cells.findIndex((c) => /^[1-9IlO][0-9IlO]?\s?[A-D]$/.test(c.t));
      if (i < 0 || !r.cells[i + 1] || !/[a-z]/.test(r.cells[i + 1].t)) continue;
      const code = r.cells[i].t.replace(/\s/g, "");
      const unit = unitNo(code.slice(0, -1));
      const key = `${unit}${code.at(-1)}`;
      if (unit >= 1 && unit <= 12 && !found.has(key)) found.set(key, { unit, letter: code.at(-1), title: fix(r.cells[i + 1].t) });
    }
  }
  // Start page of a lesson: the first unit page that shows its title near the top.
  const norm = (s) => s.toLowerCase().replace(/[^a-z]/g, "");
  const lessons = [...found.values()].sort((a, b) => a.unit - b.unit || a.letter.localeCompare(b.letter));
  let from = 10;
  for (const l of lessons) {
    const key = norm(l.title).slice(0, 14);
    const p = key.length >= 5 ? pages.find((p) => p >= from && p < pages.length * 0.8 && norm(pageText(dir, p).split("\n").slice(0, 12).join(" ")).includes(key)) : undefined;
    if (p) { l.page = p; from = p; }
  }
  return { lessons, topics };
}

/** Recording labels printed on the unit pages ("R2.3", "Look at R2.9, p149") → lesson by page. */
function labelLessons(dir, lessons, scriptStart) {
  const starts = lessons.filter((l) => l.page).sort((a, b) => a.page - b.page);
  const out = new Map();
  for (const p of pagesOf(dir)) {
    if (p >= scriptStart) break;
    const lesson = starts.filter((l) => l.page <= p).at(-1);
    if (!lesson) continue;
    for (const m of pageText(dir, p).matchAll(/\bR\s?[0-9IlO]{1,2}\s?[.,]\s?[0-9IlO]{1,2}\b/g)) {
      const lab = parseLabel(m[0]);
      if (lab && lab.unit === lesson.unit && !out.has(`R${lab.unit}.${lab.n}`)) out.set(`R${lab.unit}.${lab.n}`, lesson.letter);
    }
  }
  return out;
}

// ---------- audio: label times on the CDs ----------

/**
 * Markers of one CD in time order. Good ones (confidence ≥ 0.85, nothing else heard with them) only;
 * the unit number is often misheard, so it is rebuilt from where the numbering starts again at 1.
 */
function cdMarks(level, cd, cdDuration) {
  const file = join(TOOLS, "marks", `${level}${cd}.tsv`);
  // A real label is short (about 2 s) and heard on its own; anything else is speech that sounds alike.
  const cands = readFileSync(file, "utf8").split("\n").filter(Boolean).map((l) => {
    const [pos, dur, conf, text] = l.split("\t");
    const m = /^recording (\d+) point (\d+)$/.exec(text.trim());
    return m && +dur <= 2.6 && +conf >= 0.6 ? { start: +pos, end: +pos + +dur, unit: +m[1], n: +m[2], w: +conf >= 0.9 ? 1 : 0.3 } : null;
  }).filter(Boolean).sort((a, b) => a.start - b.start);
  // Best chain in time order where n goes up by one, or starts again at 1 (next unit); a missing
  // label (n + 2) costs a little. Weak candidates only get in where they fill the sequence.
  const best = cands.map((c) => ({ score: c.w, prev: -1 }));
  for (let i = 0; i < cands.length; i++) {
    for (let j = 0; j < i; j++) {
      if (cands[i].start - cands[j].start < 4) continue;
      const a = cands[j], b = cands[i];
      const step = b.n === a.n + 1 ? 0 : b.n === 1 && a.n >= 3 ? 0.4 : b.n === a.n + 2 ? 0.7 : null;
      if (step === null) continue;
      const s = best[j].score + b.w - step;
      if (s > best[i].score) best[i] = { score: s, prev: j };
    }
  }
  let k = best.reduce((m, b, i) => (b.score > best[m].score ? i : m), 0);
  const raw = [];
  for (; k >= 0; k = best[k].prev) raw.unshift(cands[k]);
  // Groups: a new unit starts when n does not go up.
  const groups = [];
  for (const m of raw) {
    const g = groups.at(-1);
    if (g && m.n > g.at(-1).n) g.push(m); else groups.push([m]);
  }
  // Most common (heard unit − group index) gives the first unit on this CD.
  const votes = new Map();
  groups.forEach((g, k) => g.forEach((m) => votes.set(m.unit - k, (votes.get(m.unit - k) ?? 0) + 1)));
  const first = [...votes].sort((a, b) => b[1] - a[1])[0][0];
  const marks = [];
  groups.forEach((g, k) => g.forEach((m) => marks.push({ ...m, unit: first + k, heard: m.unit })));
  marks.forEach((m, i) => { m.to = i + 1 < marks.length ? marks[i + 1].start - 0.15 : cdDuration; m.cd = cd; m.cdTrack = i + 2; });
  return marks;
}

function durationOf(file) {
  const out = execFileSync(process.env.FFPROBE ?? FFMPEG.replace(/ffmpeg(\.exe)?$/i, "ffprobe$1"), ["-v", "error", "-show_entries", "format=duration", "-of", "csv=p=0", file], { encoding: "utf8" });
  return +out.trim();
}

function cut(src, from, to, out) {
  if (existsSync(out) && statSync(out).size > 0) return;
  const part = out.replace(/\.ogg$/, ".part.ogg");
  execFileSync(FFMPEG, ["-nostdin", "-hide_banner", "-loglevel", "error", "-y", "-ss", from.toFixed(2), "-to", to.toFixed(2), "-i", src,
    "-ac", "1", "-af", "loudnorm=I=-18:TP=-1.5:LRA=11", "-ar", "48000", "-c:a", "libopus", "-b:a", "24k", "-application", "audio",
    "-vbr", "on", "-compression_level", "10", part]);
  renameSync(part, out);
}

// ---------- content ----------

const words = (s) => s.split(/\s+/).filter((w) => /[A-Za-z]/.test(w)).length;

/** conversation | pronunciation | null (left out), with the cleaned lines. */
function classify(rec, seen = new Map()) {
  let turns = toTurns(rec).map((t) => ({ ...t, text: fix(t.text) })).filter((t) => t.text);
  // An initial whose name was given in an earlier recording of the unit (a conversation in parts).
  // Each initial stands for the latest full name before it with that letter.
  for (const t of turns) {
    if (t.speaker?.length > 2) seen.set(t.speaker[0], t.speaker);
    else if (t.speaker) t.speaker = seen.get(t.speaker[0]) ?? t.speaker;
  }
  // Answer keys printed under a script are not spoken.
  const ans = turns.findIndex((t) => /^ANSWERS?\b/.test(t.speaker ?? "") || /^ANSWERS?\b/.test(t.text));
  if (ans >= 0) turns = turns.slice(0, ans);
  const speakers = [...new Set(turns.map((t) => t.speaker).filter(Boolean))];
  const spoken = turns.filter((t) => t.speaker);
  const avg = spoken.length ? spoken.reduce((s, t) => s + words(t.text), 0) / spoken.length : 0;
  if (speakers.length >= 2 && spoken.length >= 4 && avg <= 30 && spoken.length >= turns.length * 0.7) {
    const odd = oddWords(spoken.map((t) => t.text)).share;
    if (odd > 0.08) return { activity: null, why: `conversation, OCR too poor (${(odd * 100).toFixed(0)}% unknown words)` };
    return { activity: "conversation", turns: spoken.map((t) => ({ speaker: titleCase(t.speaker), text: t.text })), speakers: speakers.map(titleCase), avg };
  }
  if (!speakers.length) {
    // Drill lines that are still full of stress and linking marks are of no use to read aloud.
    const items = turns.flatMap((t) => splitDrill(t.text)).map((s) => s.trim()).filter((s) => words(s) >= 1 && oddWords([s]).share <= 0.15);
    const avgItem = items.length ? items.reduce((s, t) => s + words(t), 0) / items.length : 99;
    if (items.length >= 3 && avgItem <= 14) return { activity: "pronunciation", items, avg: avgItem };
  }
  return { activity: null, avg, speakers, turns };
}

const titleCase = (s) => s.split(/\s+/).map((w) => w[0] + w.slice(1).toLowerCase()).join(" ");

/** Share of words that are not in the word list – a measure of how clean the OCR is. */
function oddWords(texts) {
  const all = texts.join(" ").split(/[^A-Za-z']+/).filter((w) => w.length > 2);
  const odd = all.filter((w) => !known(w.replace(/'s$/, "")) && !/^[A-Z]/.test(w));
  return { share: all.length ? odd.length / all.length : 0, sample: [...new Set(odd)].slice(0, 8) };
}

function build(level) {
  const book = BOOKS[level];
  const dir = join(TOOLS, `ocr-${level}`);
  const outDir = join(ROOT, "app/src/main/assets", book.asset);
  mkdirSync(join(outDir, "audio"), { recursive: true });
  const warn = [];

  const { lessons, topics } = lessonsOf(dir);
  const recs = recordings(dir);
  const scriptStart = Math.min(...recs.map((r) => r.page));
  const onPage = labelLessons(dir, lessons, scriptStart);

  // Split "[end of R1.7]": the first part is R1.7, the rest is the next recording.
  const all = [];
  for (const r of recs) {
    all.push(r);
    if (!r.also) continue;
    const at = r.rows.findIndex((row) => /\[end of/i.test(row.text));
    if (at < 0) continue;
    const row = r.rows[at];
    const cutAt = row.text.search(/\[end of[^\]J)]*[\]J)]?/i);
    const head = row.text.slice(0, cutAt).trim();
    const tail = row.text.slice(cutAt).replace(/^\[end of[^\]J)]*[\]J)]?\s*/i, "");
    const rest = [{ ...row, text: tail, cells: [{ ...row.cells[0], t: tail }], indent: 99 }, ...r.rows.slice(at + 1)];
    r.rows = [...r.rows.slice(0, at), ...(head ? [{ ...row, text: head, cells: row.cells.filter((c) => !/\[end/i.test(c.t)) }] : [])];
    const id = r.also[0];
    const lab = parseLabel(id);
    all.push({ ...lab, id, page: r.page, rows: rest, continues: r.id });
  }

  // Audio markers of the three CDs.
  const marks = new Map();
  book.cds.forEach((rel, i) => {
    const src = join(SRC, rel);
    const dur = existsSync(src) ? durationOf(src) : 1e9;
    for (const m of cdMarks(level, i + 1, dur)) {
      const id = `R${m.unit}.${m.n}`;
      if (marks.has(id)) warn.push(`${id}: label heard twice (CD${m.cd} ${m.start.toFixed(0)} s), second ignored`);
      else marks.set(id, { ...m, src });
    }
  });

  // Lesson letter of every recording: from the unit pages, else the nearest labelled one before it.
  const letterOf = (unit, n) => {
    for (let k = n; k >= 1; k--) if (onPage.has(`R${unit}.${k}`)) return onPage.get(`R${unit}.${k}`);
    return null;
  };

  const kept = [];
  const dropped = [];
  const seen = new Map();
  let seenUnit = 0;
  for (const r of all) {
    if (r.unit < 1 || r.unit > 12) continue; // Elementary's Welcome unit (R0.x) is not used
    if (r.unit !== seenUnit) { seen.clear(); seenUnit = r.unit; }
    const c = classify(r, seen);
    if (!c.activity) { dropped.push({ id: r.id, why: c.why ?? (c.speakers?.length ? `listening (${c.speakers.length} speakers, ${c.avg.toFixed(0)} words/turn)` : "listening / text") }); continue; }
    const m = marks.get(r.id);
    if (!m) { warn.push(`${r.id}: no audio label found on the CDs – left out`); continue; }
    const len = m.to - m.end;
    const textWords = c.activity === "conversation" ? c.turns.reduce((s, t) => s + words(t.text), 0) : c.items.reduce((s, t) => s + words(t), 0);
    const rate = textWords / Math.max(len, 1) * 60;
    // Speech runs at ~120–200 words a minute. Much more text than that means the label of the next
    // script was lost in the OCR and two scripts ran together: the text does not match the audio.
    if (rate > 260) { warn.push(`${r.id}: ${textWords} words in ${len.toFixed(0)} s (${rate.toFixed(0)}/min) – script runs into the next one, left out`); continue; }
    // Much less is fine for drills (pauses to repeat) but worth a look for a conversation.
    if (c.activity === "conversation" && rate < 60) warn.push(`${r.id}: ${textWords} words in ${len.toFixed(0)} s (${rate.toFixed(0)}/min) – pauses or a short script, check`);
    if (len > 300) { warn.push(`${r.id}: ${len.toFixed(0)} s of audio – a label is missing, left out`); continue; }
    kept.push({ r, c, m, len, letter: letterOf(r.unit, r.n) });
  }

  // Audio files.
  if (process.env.FFMPEG || existsSync(join(SRC, book.cds[0]))) {
    for (const k of kept) cut(k.m.src, k.m.end + 0.05, k.m.to, join(outDir, "audio", `R${k.r.unit}_${k.r.n}.ogg`));
  }

  // Course JSON: one lesson per unit (lesson number = unit), titled with the unit topic. The lesson
  // letter (1A–12D) of a track is only known where its label is printed on a unit page, so it is
  // kept as the track's part instead of splitting units into lessons that could be wrong.
  const units = [];
  for (let u = 1; u <= 12; u++) {
    const tracks = kept.filter((k) => k.r.unit === u).sort((a, b) => a.r.n - b.r.n).map((k) => {
      const info = k.letter && lessons.find((l) => l.unit === u && l.letter === k.letter);
      return {
        id: k.r.id,
        cd: k.m.cd,
        track: k.m.cdTrack,
        unit: u,
        lesson: u,
        page: info?.page ?? k.r.page,
        activity: k.c.activity,
        ...(k.letter ? { part: `${u}${k.letter}` } : {}),
        ...(info?.title ? { instruction: `${u}${k.letter} ${info.title}` } : {}),
        audio: `audio/R${k.r.unit}_${k.r.n}.ogg`,
        durationMs: Math.round(k.len * 1000),
        ...(k.c.activity === "conversation"
          ? { turns: k.c.turns, speakers: k.c.speakers }
          : { groups: [{ heading: null, items: k.c.items }], turns: k.c.items.map((text, j) => ({ text, item: j + 1 })) }),
      };
    });
    const topic = book.topics[u - 1];
    if (tracks.length) units.push({ unit: u, topic, lessons: [{ lesson: u, title: `Unit ${u}: ${topic}`, tracks }] });
  }
  // Audio of recordings that are no longer kept.
  const used = new Set(units.flatMap((u) => u.lessons[0].tracks.map((t) => t.audio.slice(6))));
  for (const f of readdirSync(join(outDir, "audio"))) if (!used.has(f)) rmSync(join(outDir, "audio", f));
  const course = { schema: 1, title: book.title, units };
  writeFileSync(join(outDir, `${book.asset}.json`), JSON.stringify(course, null, 1) + "\n");

  // Review report.
  const tracks = units.flatMap((u) => u.lessons.flatMap((l) => l.tracks));
  const conv = tracks.filter((t) => t.activity === "conversation");
  const pron = tracks.filter((t) => t.activity === "pronunciation");
  const odd = oddWords(tracks.flatMap((t) => t.turns.map((x) => x.text)));
  const sameSpeaker = conv.filter((t) => t.turns.some((x, i) => i && x.speaker === t.turns[i - 1].speaker)).map((t) => t.id);
  const minutes = tracks.reduce((s, t) => s + t.durationMs, 0) / 60000;
  const report = [
    `# ${book.title} – review`, "",
    `Built by \`tools/face2face/build-content.mjs\`. Audio labels found on the CDs: ${marks.size}; recordings with a script: ${all.length}.`, "",
    `| | |`, `|---|---|`,
    `| Conversations | ${conv.length} |`, `| Pronunciation drills | ${pron.length} |`, `| Audio | ${minutes.toFixed(1)} min |`,
    `| Left out (listening, no script) | ${dropped.length} |`,
    `| Words not in the word list | ${(odd.share * 100).toFixed(1)}% (e.g. ${odd.sample.join(", ")}) |`, "",
    `## Warnings (${warn.length})`, "", ...warn.map((w) => `- ${w}`), "",
    `## Conversations where one speaker has two turns in a row (${sameSpeaker.length})`, "",
    "A speaker initial was probably lost in the OCR; check against the audio.", "", sameSpeaker.join(", "), "",
    `## Left out`, "", ...dropped.map((d) => `- ${d.id}: ${d.why}`), "",
  ].join("\n");
  writeFileSync(join(TOOLS, `review-${level}.md`), report);
  console.log(`${level}: ${conv.length} conversations, ${pron.length} drills, ${minutes.toFixed(1)} min, ${warn.length} warnings, ${dropped.length} left out`);
}

for (const level of ONLY.length ? ONLY : Object.keys(BOOKS)) build(level);
