#!/usr/bin/env node
// Builds app/src/main/assets/speakingnaturally/speakingnaturally.json from the OCR of the scanned book
// "Speaking Naturally" (Tillitt & Bruder, Cambridge University Press 1985) and its cassette audio.
// The material is copyrighted: keep the source ("Speaking Naturally/", git-ignored) out of git and the
// output only in a private repository, for personal use.
//
// Steps (see docs/SPEAKNOW2_PLAN.md §10):
//   1. powershell -ExecutionPolicy Bypass -File tools/speakingnaturally/ocr-pdf.ps1 -Pdf "Speaking Naturally/book.pdf" -OutDir tools/speakingnaturally/ocr
//   2. FFMPEG=<ffmpeg> bash tools/speakingnaturally/encode-audio.sh .
//   3. FFPROBE=<ffprobe> node tools/speakingnaturally/build-content.mjs .
// The review report goes to tools/speakingnaturally/review.md.
//
// The PDF is a scan without a text layer. The Windows OCR reads the print well, but it returns the
// speaker column and the text column of a dialogue as separate lines, so the pages are rebuilt here
// from word boxes: words are cut into cells at wide gaps, cells are put into rows by height, and the
// table columns of the Phrases sections come from the x position of their headings.

import { readFileSync, writeFileSync, existsSync, readdirSync, mkdirSync } from "node:fs";
import { join } from "node:path";
import { execFileSync } from "node:child_process";

const root = process.argv[2] ?? process.cwd();
const OCR = join(root, "tools", "speakingnaturally", "ocr");
const OUT = join(root, "app", "src", "main", "assets", "speakingnaturally");
const REVIEW = join(root, "tools", "speakingnaturally", "review.md");
const AUDIO_MAP = join(root, "tools", "speakingnaturally", "audio-map.tsv");
const warnings = [];
const warn = (where, msg) => warnings.push({ where, msg });

/** Book page 1 is PDF page 13. */
const PDF_OFFSET = 12;
/** Units, from the contents page: title and first book page. The book ends on page 115 (PDF 127). */
const UNITS = [
  ["Openings and closings", 1],
  ["Introductions and address systems", 12],
  ["Invitations", 23],
  ["Thanking people and replying to thanks", 34],
  ["Apologizing", 46],
  ["Expressing anger and resolving conflict", 56],
  ["Giving compliments and replying to compliments", 66],
  ["Getting people's attention and interrupting", 74],
  ["Agreeing and disagreeing", 85],
  ["Controlling the conversation", 94],
  ["Getting information", 104],
];
const LAST_BOOK_PAGE = 115;

/**
 * Which tables of section 3 each phrases recording reads, by heading. A recording that covers the
 * whole section (one file for all its tables) has the pattern /./.
 */
const PHRASE_AUDIO = {
  1: [["U01_P1", /^GREETINGS/], ["U01_P2", /^PRECLOSINGS/], ["U01_P3", /^CLOSINGS/]],
  2: [["U02_P1", /^INTRODUC/], ["U02_P2", /^SELF/]],
  3: [["U03_P1", /^MAKING AN INVITATION/], ["U03_P2", /^OFFERING/], ["U03_P3", /^MAKING A NON/]],
  4: [["U04_P1", /^EXPRESSING THANKS(?! FOR A FAILED)/], ["U04_P2", /FAILED/]],
  5: [["U05_P1", /./]],
  6: [["U06_P1", /^BLOWING/], ["U06_P2", /^RESOLVING/]],
  7: [["U07_P1", /./]],
  8: [["U08_P1", /./]],
  9: [["U09_P1", /./]],
  10: [["U10_P1", /./]],
  11: [["U11_P1", /./]],
};
const PHRASE_TITLES = {
  U01_P1: "Greetings", U01_P2: "Preclosings", U01_P3: "Closings",
  U02_P1: "Introductions", U02_P2: "Self-introductions",
  U03_P1: "Making an invitation", U03_P2: "Offering to bring something", U03_P3: "Making a non-invitation",
  U04_P1: "Expressing thanks", U04_P2: "Thanks for a failed attempt",
  U05_P1: "Apology", U06_P1: "Blowing off steam", U06_P2: "Resolving conflict",
  U07_P1: "Compliments", U08_P1: "Attention and interrupting", U09_P1: "Agreement and disagreement",
  U10_P1: "Controlling the conversation", U11_P1: "Getting information",
};
const PHRASE_INSTRUCTION =
  "Nghe và đọc theo, rồi tập nói. Cụm câu ở trên trang trọng hơn ở dưới; câu bên phải (→) là cách đáp.";

/**
 * OCR slips, fixed by exact text after the page is rebuilt. Each entry must be used at least once
 * (an unused one is reported, so the list stays in step with the OCR).
 */
const FIXES = [
  [/\b0K\b/g, "OK"],
  [/\bGETr1NG\b/g, "GETTING"],
  [/^uretchen:/g, "Gretchen:"],
  [/\bimpresSion\b/g, "impression"],
  [/^oh, Miss\?$/g, "Oh, Miss?"],
  [/^well, OK\.$/g, "Well, OK."],
  [/\bDr I mean Henry\b/g, "Dr. — I mean Henry"],
  [/^OK\. see you\.$/g, "OK. See you."],
  [/\bAND 1$/g, "AND I"],
  [/\s+III! Ill(?= Jennifer|$)/g, ""],
  [/\bMm-hmm\. 7m M\/$/g, "Mm-hmm."],
  [/^I know you're busy$/g, "I know you're busy…"],
];
const fixUse = new Map(FIXES.map((f) => [String(f[0]), 0]));
function fix(text) {
  let t = text;
  for (const [re, to] of FIXES) {
    t = t.replace(re, (...m) => { fixUse.set(String(re), fixUse.get(String(re)) + 1); return typeof to === "function" ? to(...m) : to; });
  }
  return t;
}

/**
 * Lines the OCR lost or misread, checked against the page images. A turn patch sets the text of a
 * turn (by index); a phrase patch replaces one item of a phrases track by one or more items.
 */
const TURN_PATCHES = [
  { track: "U10_DA", index: 1, speaker: "Mel", text: "No…" }, // printed "No . . ." is lost
];
const PHRASE_PATCHES = [
  { track: "U07_P1", item: "I really like your… → Thank you. | Yours is nice, too.", to: ["I really like your…! → Thank you. | Yours is nice, too."] },
  { track: "U09_P1", item: "I agree completely…", to: ["I agree completely."] }, // printed "completely. ."
  { track: "U09_P1", item: "I refuse to believe that…", to: ["I refuse to believe that…*"] },
  { track: "U09_P1", item: "NO way!*", to: ["No way!*", "Uh-uh!*"] }, // the last line is not read
];

// ---------- page model ----------
/** Words closer than this (px at 2000 px page width) are one cell. */
const GAP = 50;

function loadPage(pdfPage) {
  const file = join(OCR, `p${String(pdfPage).padStart(3, "0")}.tsv`);
  const words = readFileSync(file, "utf8").split("\n").filter(Boolean).map((s) => {
    const [line, x0, y0, x1, y1, ...t] = s.split("\t");
    return { line: +line, x0: +x0, y0: +y0, x1: +x1, y1: +y1, t: t.join("\t") };
  });
  // cells: runs of words of one OCR line, cut at wide gaps
  const cells = [];
  const byLine = new Map();
  for (const w of words) (byLine.get(w.line) ?? byLine.set(w.line, []).get(w.line)).push(w);
  for (const ws of byLine.values()) {
    ws.sort((a, b) => a.x0 - b.x0);
    let cur = null;
    for (const w of ws) {
      if (cur && w.x0 - cur.x1 <= GAP) {
        cur.t += " " + w.t; cur.x1 = w.x1; cur.y0 = Math.min(cur.y0, w.y0); cur.y1 = Math.max(cur.y1, w.y1);
      } else {
        cur = { ...w }; cells.push(cur);
      }
    }
  }
  // rows: cells whose vertical middles fall inside one band
  cells.sort((a, b) => (a.y0 + a.y1) - (b.y0 + b.y1));
  const rows = [];
  for (const c of cells) {
    const m = (c.y0 + c.y1) / 2;
    const r = rows.find((r) => m > r.y0 && m < r.y1);
    if (r) { r.cells.push(c); r.y0 = Math.min(r.y0, c.y0); r.y1 = Math.max(r.y1, c.y1); } else rows.push({ y0: c.y0, y1: c.y1, cells: [c] });
  }
  rows.sort((a, b) => a.y0 - b.y0);
  for (const r of rows) {
    r.cells.sort((a, b) => a.x0 - b.x0);
    for (const c of r.cells) c.t = fix(c.t.replace(/\s+([,.!?;:])(?=\s|$)/g, "$1").trim());
    r.x0 = r.cells[0].x0;
    r.x1 = r.cells.at(-1).x1;
    r.text = r.cells.map((c) => c.t).join(" ");
    r.page = pdfPage - PDF_OFFSET;
  }
  // left margin of the page's text (line numbers sit further left, in short cells)
  const left = Math.min(...rows.flatMap((r) => r.cells.filter((c) => c.t.length >= 12).map((c) => c.x0)));
  for (const r of rows) r.left = left;
  return rows;
}

/** Drops the running head ("Unit 3" or the unit title) and the page number. */
function bodyRows(rows, unitNo, topic) {
  const out = rows.slice();
  const head = out[0]?.text;
  const squash = (s) => s.replace(/[^a-z]/gi, "").toLowerCase();
  if (head && (/^Unit\s+\S{1,2}$/.test(head) || squash(head) === squash(topic))) out.shift();
  const foot = out.at(-1)?.text;
  if (foot && /^[\dIlOS]{1,3}$/.test(foot)) out.pop();
  return out;
}

// ---------- text helpers ----------
/**
 * Joins wrapped lines into paragraphs; a hyphen at a line end joins the word. Picture text (all
 * capitals) is left out, but not the "A:" / "B:" cue lines of the practice dialogues.
 */
function paragraphs(rowsIn) {
  const rows = rowsIn.filter((r) => /[a-z]/.test(r.text) || /^[A-Z]{1,2}:/.test(r.text) || /^\d+\.?$/.test(r.text) === false && /^[A-Z][A-Z .'-]*:\s/.test(r.text));
  if (!rows.length) return "";
  const out = [];
  rows.forEach((r, i) => {
    const t = r.text;
    const prev = rows[i - 1];
    const right = Math.max(...rows.filter((x) => x.page === r.page).map((x) => x.x1));
    const startsNew = !prev
      || /^(\d+\.|[A-D]\.|•|Situation \d|Directions:|Discussion$|Note:|Remember:|[A-Z][A-Za-z.]{0,20}:\s|[A-Z]{1,2}:$)/.test(t)
      || (!/^[a-z(]/.test(t) && (
        r.x0 > r.left + 25 && r.x0 < r.left + 80 // indented first line of a paragraph
        || (prev.page === r.page && prev.x1 < right - 220) // previous line ended short
        || /^[A-Z][^.!?]{0,60}$/.test(prev.text) && !/[,;]$/.test(prev.text) && prev.text.split(" ").length <= 8)); // a heading
    if (startsNew || !out.length) out.push(t);
    else if (/[a-z]-$/.test(out.at(-1))) out[out.length - 1] = out.at(-1).slice(0, -1) + t;
    else out[out.length - 1] += " " + t;
  });
  return out.join("\n");
}

/**
 * The practice pages carry a former owner's handwriting, which the OCR turns into junk such as
 * "I-IQtOJVJ}.CtW": such cells are left out, and the two columns of a cued dialogue are kept apart.
 */
const weirdToken = (w) => /[^A-Za-z0-9'’.,!?;:()"\/-]/.test(w) || /\d[a-z]|[a-z]\d/i.test(w) || /[a-z][A-Z]/.test(w) || /[a-z]\.[a-z]/i.test(w);
function practiceRows(rows) {
  const out = [];
  for (const r of rows) {
    const cells = r.cells.filter((c) => {
      const ws = c.t.split(/\s+/);
      const bad = ws.filter(weirdToken).length;
      return !(bad >= 2 || bad / ws.length >= 0.4);
    });
    if (!cells.length) continue;
    const text = cells.reduce((acc, c, k) => (k === 0 ? c.t : acc + (c.x0 - cells[k - 1].x1 > 100 ? "  |  " : " ") + c.t), "");
    out.push({ ...r, cells, text, x0: cells[0].x0, x1: cells.at(-1).x1 });
  }
  return out;
}

const numberFix = (t) => t.replace(/^I\.(?=\s)/, "1.").replace(/^IO\./, "10.");
const sentenceCase = (s) => s.charAt(0) + s.slice(1).toLowerCase().replace(/\bi\b/g, "I").replace(/\bi'/g, "I'");

// ---------- unit sections ----------
const SECTION_RE = /^([1-4])\s+([A-Z][A-Z ,'&-]{4,})$/;

function unitRows(u) {
  const [topic, first] = UNITS[u - 1];
  const last = u < UNITS.length ? UNITS[u][1] - 1 : LAST_BOOK_PAGE;
  const rows = [];
  for (let p = first; p <= last; p++) rows.push(...bodyRows(loadPage(p + PDF_OFFSET), u, topic));
  return rows;
}

function splitSections(u, rows) {
  const sec = { intro: [], 1: [], 2: [], 3: [], 4: [] };
  const titles = {};
  let cur = "intro";
  // the unit title ("<n> | <title>", maybe on two rows) opens the first page; it may already be gone
  // as a running head. Its letters are a prefix of the topic's letters.
  const squash = (x) => x.replace(/^\S{1,2}\s+(?=[A-Z])/, "").replace(/[^a-z]/gi, "").toLowerCase();
  const want = squash(UNITS[u - 1][0]);
  let i = 0, acc = "";
  while (i < 2 && rows[i]) {
    const q = squash(rows[i].text);
    // the second row of a wrapped title may have an OCR slip ("address systenns"): same length is enough
    const ok = q && (want.startsWith(acc + q) || (i === 1 && want.startsWith(acc) && Math.abs(want.length - acc.length - q.length) <= 1 && rows[i].text.length < 40));
    if (!ok) break;
    acc += q; i++;
  }
  if (i && acc !== want && !(i === 2)) warn(`U${u}`, `unit title read as "${rows.slice(0, i).map((r) => r.text).join(" / ")}"`);
  for (; i < rows.length; i++) {
    const m = SECTION_RE.exec(rows[i].text);
    if (m && +m[1] === (cur === "intro" ? 1 : +cur + 1)) {
      cur = m[1]; titles[cur] = m[2].trim();
      continue;
    }
    sec[cur].push(rows[i]);
  }
  for (const s of [1, 2, 3, 4]) if (!titles[s]) warn(`U${u}`, `section ${s} heading not found`);
  return { sec, titles };
}

// ---------- section 1: dialogues ----------
const SPEAKER_RE = /^([A-Z][A-Za-z0-9.'’ -]{0,28}?|[A-Z]):\s*(.*)$/;
const NOTE_NAMES = /^(\*?Usage note|Note|Remember)$/;
const GLOSS_RE = /^\*|^[a-z][^:]{0,40}:\s+\S/;

/** Text of a row without the line number in the margin (5, 10, 15 … read as "IO", "I5" sometimes). */
function rowText(r) {
  const cells = r.cells.slice();
  if (cells.length > 1 && /^(\d{1,2}|IO|I5|2O|S)$/.test(cells[0].t)) cells.shift();
  return { t: cells.map((c) => c.t).join(" ").replace(/^(?:[1-9]|[12][05]|IO|I5)\s+(?=[A-Z(])/, ""), x: cells[0].x0 };
}

function parseDialogues(u, rows) {
  const dialogues = [];
  let d = null;
  let mode = "none"; // turns | after | discussion
  for (const r of rows) {
    const label = /^Dialogue ([A-F])$/.exec(r.text);
    if (label) {
      d = { part: label[1], page: r.page, turns: [], notes: [], discussion: [], dropped: [] };
      dialogues.push(d); mode = "turns"; continue;
    }
    if (!d) { if (r.text.trim()) warn(`U${u}`, `text before the first dialogue: "${r.text}"`); continue; }
    if (/^Discussion$/.test(r.text)) { mode = "discussion"; continue; }
    if (mode === "discussion") { d.discussion.push(r); continue; }
    const { t, x } = rowText(r);
    // picture text (speech balloons) is in capitals; so are stray marks
    const upper = (t.match(/[A-Z]/g) ?? []).length, lower = (t.match(/[a-z]/g) ?? []).length;
    const open = d.turns.length && !/[.!?)"…]$/.test(d.turns.at(-1).text);
    if (!open && (!lower || (upper > lower * 2 && t.split(" ").length <= 3))) { d.dropped.push(t); continue; }
    const s = SPEAKER_RE.exec(t);
    const known = s && d.turns.some((y) => y.speaker === s[1].trim());
    if (s && NOTE_NAMES.test(s[1].trim())) { mode = "after"; d.notes.push(t.replace(/^\*/, "")); continue; }
    // glossary lines under a dialogue start at the speaker column; wrapped turn text is further right
    const atLeft = x <= r.left + 15;
    // "Oh, nuts: expression of dismay" – a gloss that starts with a capital
    const gloss = GLOSS_RE.test(t) || (atLeft && !s && /^[A-Z][^:]{0,30}:\s+[a-z]/.test(t));
    if (mode === "turns" && d.turns.length && gloss && atLeft) mode = "after";
    if (mode === "after") {
      if (known) mode = "turns";
      else {
        if (gloss) d.notes.push(t.replace(/^\*/, ""));
        else if (/^[a-z(]/.test(t) && d.notes.length) {
          const n = d.notes.length - 1;
          d.notes[n] = /[a-z]-$/.test(d.notes[n]) ? d.notes[n].slice(0, -1) + t : `${d.notes[n]} ${t}`;
        }
        else d.dropped.push(t);
        continue;
      }
    }
    if (s) {
      d.turns.push({ speaker: s[1].trim(), text: s[2] });
    } else if (/^\([^)]*\)?$/.test(t) && (d.turns.length === 0 || /[.!?)"…]$/.test(d.turns.at(-1).text))) {
      d.turns.push({ speaker: null, text: t }); // stage direction
    } else if (d.turns.length === 0) {
      d.turns.push({ speaker: null, text: t }); // the setting, in italics before the first turn
    } else {
      const last = d.turns.at(-1);
      last.text = /[a-z]-$/.test(last.text) ? last.text.slice(0, -1) + t : `${last.text} ${t}`;
    }
  }
  for (const d of dialogues) {
    for (const t of d.turns) {
      t.text = t.text.replace(/\s*\*(?=\s|$)/g, "").replace(/\s{2,}/g, " ").trim();
      // a turn that starts in the middle ("... you know, I think") lost its printed ". . ."
      if (t.speaker && /^[a-z]/.test(t.text)) t.text = "… " + t.text;
    }
    // a speaker said only once in a dialogue is suspect (an OCR slip in a name), unless it is the
    // full name of a speaker who goes on by first name ("Harry Carpenter" then "Harry")
    const names = [...new Set(d.turns.map((t) => t.speaker).filter(Boolean))];
    const counts = d.turns.reduce((a, t) => (t.speaker ? { ...a, [t.speaker]: (a[t.speaker] ?? 0) + 1 } : a), {});
    for (const [n, c] of Object.entries(counts)) {
      if (c === 1 && !names.some((m) => m !== n && (n.startsWith(m + " ") || m.startsWith(n + " ")))) warn(`U${u} ${d.part}`, `speaker "${n}" has one turn only`);
    }
    if (d.dropped.length) warn(`U${u} ${d.part}`, `dropped (picture text?): ${d.dropped.map((x) => `"${x}"`).join(", ")}`);
  }
  return dialogues;
}

// ---------- section 3: phrases ----------
const isHeaderText = (t) => /^[A-Z][A-Z0-9 ,'’&()/-]+$/.test(t) && /[A-Z]{3}/.test(t);

function parsePhrases(u, rows) {
  // skip "Directions:" paragraph
  let i = 0;
  if (/^Directions:/.test(rows[0]?.text ?? "")) {
    i = 1;
    while (i < rows.length && !isHeaderText(rows[i].cells.at(-1).t) && !/^[A-Z]{3}/.test(rows[i].text)) i++;
  } else warn(`U${u}`, "phrases: no Directions paragraph");
  const groups = [];
  let g = null; // { heading, cols: [{x, name}], entries: [[cell texts]], title }
  let pendingTitle = null;
  const left = () => (g?.cols[0].x ?? 0);
  for (; i < rows.length; i++) {
    const r = rows[i];
    if (/^(Note|Remember):/.test(r.text)) {
      // a note under the tables, then usually only picture text
      const note = [r.text];
      while (rows[i + 1] && /^[a-z(]/.test(rows[i + 1].text)) note.push(rows[++i].text);
      groups.push({ heading: "Ghi chú", items: [note.join(" ")] });
      const rest = rows.slice(i + 1).map((x) => x.text);
      if (rest.length) warn(`U${u}`, `phrases: dropped after the note: ${rest.map((x) => `"${x}"`).join(", ")}`);
      break;
    }
    if (/^Starred/.test(r.text)) { groups.push({ heading: "Ghi chú", items: [r.text] }); continue; }
    // margin labels (More / formal / Less) sit left of the first column
    const cells = r.cells.filter((c) => !(g && c.x1 < left() - 8) && !/^(More|Less|formal|Rude|t)$/.test(c.t));
    if (!cells.length) continue;
    const allHeader = cells.every((c) => isHeaderText(c.t));
    if (allHeader) {
      if (g && g.entries.length === 0 && g.headerRow === i - 1) {
        // second header line: words that continue the column names
        for (const c of cells) {
          const k = colOf(g, c.x0);
          g.cols[k].name = g.cols[k].name.endsWith("-") ? g.cols[k].name.slice(0, -1) + c.t : `${g.cols[k].name} ${c.t}`;
        }
        continue;
      }
      const next = rows[i + 1];
      if (cells.length === 1 && next && next.cells.length > 1 && next.cells.every((c) => isHeaderText(c.t))) {
        pendingTitle = cells[0].t; continue; // e.g. INTRODUCTIONS over INTRODUCER | RESPONSE A | RESPONSE B
      }
      g = { title: pendingTitle, cols: cells.map((c) => ({ x: c.x0, name: c.t })), entries: [], headerRow: i };
      pendingTitle = null;
      groups.push(g);
      continue;
    }
    if (!g) { warn(`U${u}`, `phrases: text before the first table: "${r.text}"`); continue; }
    for (const c of cells) {
      const k = colOf(g, c.x0);
      const indented = c.x0 > g.cols[k].x + 20;
      // wrapped text is indented or starts in lower case; "(cough)" with an answer beside it is a row
      const paren = /^\(/.test(c.t) && cells.length === 1 && !/^\([^)]+\)\s+[A-Z]/.test(c.t);
      const cont = indented || /^[a-z…]/.test(c.t) || paren || /^\.\.?$/.test(c.t);
      const e = g.entries.at(-1);
      const owner = cont ? g.entries.findLast((x) => x[k] != null) : null;
      if (owner) owner[k] = owner[k].endsWith("-") ? owner[k].slice(0, -1) + c.t : `${owner[k]} ${c.t}`;
      else if (k === 0 || !e) g.entries.push(Object.assign(new Array(g.cols.length).fill(null), { [k]: c.t }));
      else if (e[k] == null) e[k] = c.t;
      else e[k] = `${e[k]} / ${c.t}`; // a second answer on its own line
    }
  }
  return groups.map((x) => {
    if (x.items) return x;
    const names = x.cols.map((c) => sentenceCase(c.name.replace(/\s+/g, " ")));
    const heading = names.length === 1 ? names[0]
      : `${names[0]} → ${names.slice(1).join(" | ")}`;
    const items = x.entries.map((e) => {
      const [a, ...rest] = e.map((s, k) => (s == null ? null : tidyPhrase(s, k === 0)));
      // keep the column of an answer: an empty column before a filled one shows as "—"
      const lastFilled = rest.findLastIndex(Boolean);
      const answers = rest.slice(0, lastFilled + 1).map((x) => x ?? "—");
      return a ? (answers.length ? `${a} → ${answers.join(" | ")}` : a) : `→ ${answers.join(" | ")}`;
    });
    if (!items.length) warn(`U${u}`, `phrases: table "${heading}" has no rows`);
    return { heading: x.title ? `${sentenceCase(x.title)}: ${heading}` : heading, key: x.title ?? x.cols[0].name, items };
  });
}

function colOf(g, x) {
  let k = 0;
  g.cols.forEach((c, j) => { if (x >= c.x - 25) k = j; });
  return k;
}

/**
 * The book's "for ..." (a blank to fill) is read as "for..", "for." or "for". In a cue (left column)
 * a final preposition gets the "…" back; in an answer "for." is a real sentence end.
 */
function tidyPhrase(s, cue) {
  let t = s.replace(/\s{2,}/g, " ").trim()
    .replace(/\s*\.{2,}\s*'?$/, "…")
    .replace(/,\s*\.$/, ", …")
    .replace(/\s*\.\.\s*\?$/, " … ?")
    .replace(/\.\s+\.$/, ".");
  // a line that ends in a preposition ("appreciation for", "It burns me up when") lost its "..."
  t = t.replace(/\b(for|about|of|on|but|when|your|thought)$/, "$1…");
  if (cue) t = t.replace(/\b(for|about|of|on|but|thought)\.$/, "$1…");
  return t.replace(/\.\s*…/g, "…").replace(/\s+…/g, "…").replace(/…\s+\?/g, "…?").replace(/\s+\*$/, "*");
}

// ---------- durations ----------
function durationMs(file) {
  if (!process.env.FFPROBE || !existsSync(file)) return null;
  try {
    const s = execFileSync(process.env.FFPROBE, ["-v", "error", "-show_entries", "format=duration", "-of", "csv=p=0", file],
      { encoding: "utf8", stdio: ["ignore", "pipe", "pipe"] });
    return Math.round(parseFloat(s) * 1000);
  } catch {
    warn(file, "ffprobe could not read the file (incomplete encode?)");
    return null;
  }
}

// ---------- main ----------
if (!existsSync(OCR)) throw new Error(`missing ${OCR}: run tools/speakingnaturally/ocr-pdf.ps1 first`);
const audioIds = new Set(readFileSync(AUDIO_MAP, "utf8").split("\n").filter((l) => l && !l.startsWith("#")).map((l) => l.split("\t")[1].trim()));
const units = [];
const tracks = [];
const timing = [];
for (let u = 1; u <= UNITS.length; u++) {
  const [topic] = UNITS[u - 1];
  const { sec, titles } = splitSections(u, unitRows(u));
  const dialogues = parseDialogues(u, sec[1]);
  const unitTracks = [];
  for (const d of dialogues) {
    const id = `U${String(u).padStart(2, "0")}_D${d.part}`;
    unitTracks.push({
      id, cd: 1, track: 0, unit: u, lesson: u, page: d.page, activity: "conversation", part: d.part,
      instruction: null, audio: `audio/${id}.ogg`, durationMs: null,
      turns: d.turns.map((t) => (t.speaker ? { speaker: t.speaker, text: t.text } : { text: t.text })),
      speakers: [...new Set(d.turns.map((t) => t.speaker).filter(Boolean))],
    });
    timing.push({ id, words: d.turns.reduce((a, t) => a + t.text.split(/\s+/).length, 0) });
  }
  const groups = parsePhrases(u, sec[3]);
  const used = new Set();
  for (const [id, re] of PHRASE_AUDIO[u]) {
    const mine = groups.filter((gr, k) => !used.has(k) && (gr.key ? re.test(gr.key) : false));
    groups.forEach((gr, k) => { if (mine.includes(gr)) used.add(k); });
    // notes go with the recording before them
    if (re.source === ".") groups.forEach((gr, k) => { if (!used.has(k)) { mine.push(gr); used.add(k); } });
    if (!mine.length) warn(id, "no table matches this recording");
    unitTracks.push({
      id, cd: 1, track: 0, unit: u, lesson: u, page: sec[3][0]?.page ?? 0, activity: "phrases",
      part: PHRASE_TITLES[id], instruction: PHRASE_INSTRUCTION, audio: `audio/${id}.ogg`, durationMs: null,
      groups: mine.map(({ heading, items }) => ({ heading, items })),
    });
    timing.push({ id, words: mine.reduce((a, gr) => a + gr.items.join(" ").split(/\s+/).length, 0) });
  }
  groups.forEach((gr, k) => {
    if (used.has(k)) return;
    // a note follows the table it belongs to: give it to the last phrases track of the unit
    const lastPh = unitTracks.filter((t) => t.activity === "phrases").at(-1);
    if (gr.heading === "Ghi chú" && lastPh) lastPh.groups.push({ heading: gr.heading, items: gr.items });
    else warn(`U${u}`, `phrases table without a recording: "${gr.heading}"`);
  });
  tracks.push(...unitTracks);

  const discussion = dialogues.map((d) => {
    const parts = [`Dialogue ${d.part}`];
    if (d.notes.length) parts.push(...d.notes.map((n) => `  ${n}`));
    if (d.discussion.length) parts.push("Discussion", ...paragraphs(d.discussion).split("\n").map(numberFix));
    return parts.join("\n");
  }).join("\n\n");
  const docs = [
    { id: `SNAT_U${u}_intro`, title: "Giới thiệu unit", text: paragraphs(sec.intro) },
    { id: `SNAT_U${u}_discussion`, title: "Hội thoại: từ vựng & câu hỏi thảo luận", text: discussion },
    { id: `SNAT_U${u}_reading`, title: `Đọc: ${sentenceCase(titles[2] ?? "Reading")}`, text: paragraphs(sec[2]).split("\n").map(numberFix).join("\n") },
    { id: `SNAT_U${u}_practice`, title: "Luyện tập nhóm (tình huống, roleplay)", text: paragraphs(practiceRows(sec[4])).split("\n").map(numberFix).join("\n") },
  ].filter((x) => x.text.trim());
  units.push({ unit: u, topic, video: null, grammar: docs, lessons: [{ lesson: u, title: topic, tracks: unitTracks, vocabulary: null, readingWriting: null }] });
}

for (const p of TURN_PATCHES) {
  const t = tracks.find((x) => x.id === p.track)?.turns?.[p.index];
  if (!t || t.speaker !== p.speaker) { warn(p.track, `turn patch ${p.index} does not fit`); continue; }
  if (t.text) warn(p.track, `turn patch ${p.index}: the OCR has text now ("${t.text}")`);
  t.text = p.text;
}
for (const p of PHRASE_PATCHES) {
  const g = tracks.find((x) => x.id === p.track)?.groups?.find((y) => y.items.includes(p.item));
  if (!g) { warn(p.track, `phrase patch: "${p.item}" not found`); continue; }
  g.items.splice(g.items.indexOf(p.item), 1, ...p.to);
}
// OCR fixes for text that was joined across lines (a hyphenated word, a picture mark at a line end)
for (const t of tracks) {
  for (const x of t.turns ?? []) { x.text = fix(x.text); if (!x.text) warn(t.id, `empty turn of ${x.speaker}`); }
  for (const g of t.groups ?? []) g.items = g.items.map(fix);
}
tracks.forEach((t, k) => { t.track = k + 1; });
for (const t of tracks) {
  if (!audioIds.delete(t.id)) warn(t.id, "not in audio-map.tsv");
  if (!existsSync(join(OUT, t.audio))) warn(t.id, `no encoded audio ${t.audio}`);
  t.durationMs = durationMs(join(OUT, t.audio));
}
for (const left of audioIds) warn(left, "recording has no track in the book");
for (const [re, n] of fixUse) if (!n) warn("FIXES", `fix ${re} was not used`);

// speaking rate per recording: a dialogue mapped to the wrong file stands out
const rates = timing.map((x) => {
  const t = tracks.find((y) => y.id === x.id);
  return { ...x, sec: t.durationMs ? t.durationMs / 1000 : null, wps: t.durationMs ? +(x.words / (t.durationMs / 1000)).toFixed(2) : null };
});

const stats = {
  units: units.length,
  lessons: units.length,
  tracks: tracks.length,
  byActivity: tracks.reduce((a, t) => ({ ...a, [t.activity]: (a[t.activity] ?? 0) + 1 }), {}),
  turns: tracks.reduce((a, t) => a + (t.turns?.length ?? 0), 0),
  phraseItems: tracks.reduce((a, t) => a + (t.groups ?? []).reduce((b, g) => b + g.items.length, 0), 0),
  textDocs: units.reduce((a, u) => a + u.grammar.length, 0),
  audioMinutes: +(tracks.reduce((a, t) => a + (t.durationMs ?? 0), 0) / 60000).toFixed(1),
  warnings: warnings.length,
};

mkdirSync(OUT, { recursive: true });
writeFileSync(join(OUT, "speakingnaturally.json"), JSON.stringify({ schema: 1, title: "Speaking Naturally", stats, units }, null, 1));
writeFileSync(REVIEW,
  `# Speaking Naturally content review\n\n\`\`\`json\n${JSON.stringify(stats, null, 2)}\n\`\`\`\n\n` +
  `## Speaking rate per recording (words in the book / seconds)\n\n| track | words | s | words/s |\n|---|---|---|---|\n` +
  rates.map((r) => `| ${r.id} | ${r.words} | ${r.sec ?? "?"} | ${r.wps ?? "?"} |`).join("\n") +
  `\n\n## Warnings (${warnings.length})\n\n` + warnings.map((w) => `- **${w.where}**: ${w.msg}`).join("\n") + "\n");
console.log(JSON.stringify(stats, null, 2));
if (warnings.length) console.log(warnings.map((w) => `${w.where}: ${w.msg}`).join("\n"));
