#!/usr/bin/env node
// Builds app/src/main/assets/workplace<N>/workplace<N>.json from the OCR of the scanned books
// "Collins Workplace English 1" and "2" (HarperCollins) and their CD audio.
// The material is copyrighted: keep the source ("Collins Workplace English/", git-ignored) out of git
// and the output only in a private repository, for personal use.
//
// Steps (see docs/SPEAKNOW2_PLAN.md §11):
//   1. powershell -ExecutionPolicy Bypass -File tools/workplace/ocr-pdf.ps1 -Pdf "Collins Workplace English/1/book.pdf" -OutDir tools/workplace/ocr1
//      (the same for book 2 into ocr2)
//   2. FFMPEG=<ffmpeg> bash tools/workplace/encode-audio.sh .
//      FFMPEG=<ffmpeg> bash tools/workplace/cut-video-audio.sh .   (conversation audio from the DVD)
//   3. FFPROBE=<ffprobe> node tools/workplace/build-content.mjs . [1|2]
// The review report goes to tools/workplace/review<N>.md.
//
// The PDFs are scans with a poor text layer, so they are OCR'd again (Windows OCR) and the pages are
// rebuilt from word boxes (layout.mjs). Every CD track is found on its page by the "Track NN" text or
// by the CD icon in the margin; its text comes from the exercise there (conversation, speaking prompts,
// phrases to repeat) or from the same exercise in the answer key / audio script at the back (model
// conversations, conversations put in order).

import { readFileSync, writeFileSync, existsSync, mkdirSync, readdirSync } from "node:fs";
import { join } from "node:path";
import { execFileSync } from "node:child_process";
import { pageRows, columnRows, cellsOf, loadWords, columnSplit, rowsOf } from "./layout.mjs";

const root = process.argv[2] ?? process.cwd();
const only = process.argv[3] ? [+process.argv[3]] : [1, 2];

// ---------- book data ----------
/**
 * Where each CD track is: [pdf page, CD icon on that page (1-based, from the top)] or a special kind.
 * Tracks with a "Track NN" text on the page are found by it; the icon is the fallback.
 * Video units ("DVD") have no CD track for their conversation: it is cut from the DVD (video-cuts.tsv).
 */
const BOOKS = {
  1: {
    title: "Workplace English 1",
    firstPdf: 4, // unit 1; 24 units of 4 pages
    bookPage: (pdf) => pdf + 2,
    answers: [100, 125],
    video: [1, 2, 3, 4, 5, 6, 19, 20, 21, 22, 23, 24],
    tracks: {
      1: [7], 2: [7], 3: [10], 4: [11], 5: [11], 6: [15], 7: [15], 8: [19], 9: [19], 10: [23], 11: [23],
      12: [26], 13: [27], 14: [27], 15: [35], 16: [52, 1, "conv"], 17: [55], 18: [55], 19: [56, 1, "conv"], 20: [58],
      21: [59], 22: [59], 23: [60, 1, "conv"], 24: [63, 1, "listen"], 25: [63, 2], 26: [63, 2], 27: [65, 1, "conv"],
      28: [66], 29: [67], 30: [67], 31: [68, 1, "conv"], 32: [70], 33: [71], 34: [71], 35: [72, 1, "conv"],
      36: [74], 37: [75], 38: [75], 39: [79], 40: [79], 41: [83], 42: [83], 43: [87], 44: [87], 45: [91],
      46: [91], 47: [94], 48: [95], 49: [95], 50: [99], 51: [99],
      52: [160, 1, "reference", 13], // "On the phone - useful phrases" (resource bank), given to unit 13
    },
    /** Tracks whose text is not a dialogue or a list the parser reads, checked against the page image. */
    groups: {
      24: [
        { heading: "Numbers (Language tip)", items: ["13 – 30", "14 – 40", "15 – 50", "16 – 60", "17 – 70", "18 – 80", "19 – 90"] },
        { heading: "Letters that sound alike", items: ["A H J K", "B C D E G P T Z (US)", "F L M N S X Z (UK)", "I Y", "O", "Q U W", "R"] },
      ],
    },
  },
  2: {
    title: "Workplace English 2",
    firstPdf: 1,
    bookPage: (pdf) => pdf + 7,
    answers: [129, 152],
    video: [1, 2, 3, 4, 5, 6, 19, 20, 21, 22, 23, 24],
    tracks: {
      1: [3], 2: [4], 3: [4], 4: [4], 5: [7], 6: [8], 7: [8], 8: [8], 9: [12], 10: [12, 2], 11: [12],
      12: [16], 13: [16], 14: [19], 15: [20], 16: [20], 17: [20], 18: [20], 19: [24, 1], 20: [24], 21: [24],
      22: [25, 1, "conv"], 23: [28, 1], 24: [28], 25: [28], 26: [33, 1, "conv"], 27: [35], 28: [36, 1], 29: [36],
      30: [36], 31: [37, 1, "conv"], 32: [40, 1], 33: [40], 34: [40], 35: [45, 1, "conv"], 36: [47], 37: [48, 1],
      38: [48], 39: [48], 40: [53, 1, "conv"], 41: [55, 1], 42: [56], 43: [56], 44: [57, 1, "conv"], 45: [60, 1],
      46: [60], 47: [60], 48: [69, 1, "conv"], 49: [71], 50: [72, 1], 51: [72], 52: [72], 53: [75], 54: [76, 1],
      55: [76], 56: [76], 57: [80, 1], 58: [80], 59: [80], 60: [84, 1], 61: [84], 62: [84], 63: [87], 64: [87, 2],
      65: [88], 66: [88], 67: [91], 68: [92, 1], 69: [92], 70: [92], 71: [96, 1], 72: [96], 73: [96],
    },
    turnPatches: [
      // answer key p129: the OCR loses the "weekend?" that ends this turn
      { track: "T01", index: 3, expect: "Great, thanks. I played golf",
        turns: [{ speaker: "Roberta", text: "Great, thanks. I played golf on Sunday. How was your weekend?" }] },
    ],
    groups: {
      // unit 18: the A/B labels of the pairs are lost in the OCR, so the parser reads no items
      50: [
        {
          heading: "Requests and responses",
          items: [
            "A: I wonder if I can ask you for a favour? B: Of course. How can I help?",
            "A: Please could I change my reservation? B: No problem. I'll do that now.",
            "A: I wanted to ask if you could send me a brochure. B: No worries. I'll do that today.",
            "A: Would you mind sending me an email? B: Of course not.",
          ],
        },
      ],
    },
  },
};

const HEADINGS = /^(Conversation|Telephone calls?|Telephone conference call|Video conference|Email|Emails|Speaking|Listening|Key phrases|Language spotlight|Language tip|Practice|Understanding|Writing|Business tip|Did you know\?|Meeting|Presentation)$/;
const BOXES = /^(Key phrases|Language spotlight|Language tip|Business tip|Did you know\?)$/;

const INSTRUCTION = {
  conv: "Nghe hội thoại mở đầu unit, rồi đọc to từng lượt theo bản ghi.",
  video: "Hội thoại mở đầu unit (âm thanh lấy từ video DVD). Nghe, rồi đọc to từng lượt.",
  prompt: "Đến lượt bạn: phát track, nói sau tiếng bíp theo gợi ý trong ngoặc. Bạn là \"You\".",
  model: "Hội thoại mẫu để so sánh với lượt nói của bạn ở track trước.",
  check: "Nghe để kiểm tra bài sắp xếp / điền câu, rồi đọc to cả hội thoại.",
  listen: "Bài nghe.",
  repeat: "Nghe và nhắc lại từng câu.",
  reference: "Cụm câu hay dùng khi gọi điện thoại (phần cuối sách). Nghe và nhắc lại.",
};

// ---------- text fixes ----------
/** OCR slips, fixed by exact text in every cell. An unused entry is reported. */
const FIXES = [
  [/^[\d.|lI]{1,4}\s*Workplace English( 2)?(\s+[\d.]{1,4})?$|^Workplace English( 2)?(\s+[\d.|lI]{1,4})?$/g, ""],
  [/\b0K\b/g, "OK"],
  [/(^|\s)1'(?=(m|ll|d|ve)\b)/g, "$1I'"],
  [/\bIVs\b/g, "It's"],
  [/\s?•\s?(?=(t|s|m|ll|re|ve|d)\b)/g, "'"],
  [/\bUnit[l|I](?=\s|$)/g, "Unit 1"],
  [/(^|[\s(])[\/|](?=\s+(?:have|help|am|was|think|know|see|speak|call|need|would|will|can|could|do|don't|did|hope|look|want|like|go|just|make|deal|also|love|play|live|travel|arrive|leave|check|checked|sent|called|visited|had|went|wrote|made|booked|ordered|organized|spoke|talked|finished|started|prepared|'m|really|work|met|haven't|didn't|wasn't|agree|understand|guess|mean|organize|send|attach|look|enjoyed|hope|'m|'ll|'d|'ve)\b)/g, "$1I"],
  [/(^|[\s(])[\/|l](?='(?:m|ll|d|ve)\b)/g, "$1I"],
  [/(^|\s)l(?=\s|$)/g, "$1I"],
  [/\bIO(?= o'clock|:| am| pm|\.\d)/g, "10"],
  [/\b0'clock\b/g, "o'clock"],
  [/\blnc\b/g, "Inc"],
  [/\btvl(?=[rs]s?\b)/g, "M"],
];
FIXES.push([/(^|[.!?]\s+)[\/|](?=\s+[a-z])/g, "$1I"]);
const fixUse = new Map(FIXES.map((f) => [String(f[0]), 0]));
function fix(text) {
  let t = text;
  for (const [re, to] of FIXES) {
    t = t.replace(re, (...m) => { fixUse.set(String(re), fixUse.get(String(re)) + 1); return typeof to === "function" ? to(...m) : to.replace(/\$1/g, m[1] ?? ""); });
  }
  return t;
}

// ---------- unit pages ----------
const ICON_RE = /^(CD|DVD|co|:o|OJ|;o|[\dIOlio;:]{1,2}\s*[-—–]\s*[\dIOlio;:]{1,2}|\d{1,2}\s*[-—–]\s*\d{1,2}|[\dIOl;:]{2}(\s*[-—–]\s*[\dIOl;:]{1,2})?|[IlO]{1,2}[-—–]\d{2})$/;
const isFooter = (r) => /^(\d{1,3}\s+)?Workplace English( 2)?(\s+\d{1,3})?$/.test(r.text) || /^\d{1,3}$/.test(r.text) && (r.y0 > 2700 || r.y0 < 120);

function unitPageRows(dir, pdf, book) {
  const cells = cellsOf(loadWords(dir, pdf));
  const icons = cells.filter((c) => c.x1 < 165 && /^(CD|co|:o|OJ)$/i.test(c.t)).sort((a, b) => a.y0 - b.y0);
  const dvd = cells.filter((c) => c.x1 < 165 && /^DVD$/.test(c.t));
  // margin icons and their track numbers sit left of the text (x < 165)
  const body = cells.filter((c) => !(c.x1 < 165 && ICON_RE.test(c.t)));
  let rows = rowsOf(body, book.bookPage(pdf), fix);
  rows = rows.filter((r) => !isFooter(r));
  if (rows[0] && /\bUnit\s*\d{1,2}$/.test(rows[0].text)) rows.shift(); // running head "At reception | Unit 1"
  // exercise numbers stand left of the numbered items of an exercise
  const digitX = rows.filter((r) => /^[1-9](\s|$)/.test(r.text)).map((r) => r.x0);
  const minDigitX = digitX.length ? Math.min(...digitX) : 0;
  for (const r of rows) { r.pdf = pdf; r.minDigitX = minDigitX; }
  return { rows, icons, dvd };
}

/** A row that starts exercise n: "6 A visitor asks…" or "6" alone, left of the item column. */
function exerciseNo(r) {
  const m = /^([1-9])(?:\s+|$)(?=[A-Z(]|$)/.exec(r.cells[0].t.replace(/^[Il](?=\s+[A-Z]|$)/, "1"));
  return m && r.x0 < 300 && r.x0 < (r.minDigitX ?? 0) + 40 ? +m[1] : null;
}

export function loadUnit(book, dir, u) {
  const first = book.firstPdf + (u - 1) * 4;
  const pages = [0, 1, 2, 3].map((k) => ({ pdf: first + k, ...unitPageRows(dir, first + k, book) }));
  const rows = pages.flatMap((p) => p.rows);
  // title: "1 At reception" on the first page; the subtitle is the next row
  const ti = rows.findIndex((r, k) => k < 4 && new RegExp(`^${u}\\s+[A-Z]`).test(r.text));
  let topic = null, subtitle = null;
  if (ti >= 0) {
    topic = rows[ti].text.replace(/^\d+\s+/, "");
    if (rows[ti + 1] && !HEADINGS.test(rows[ti + 1].text) && rows[ti + 1].y0 - rows[ti].y1 < 260) subtitle = rows[ti + 1].text.replace(/\s+I\s+/g, " · ");
    rows.splice(ti, subtitle ? 2 : 1);
  }
  // marks: headings, exercise starts (numbers in order) and the "Now you can" box (dropped)
  let next = 1;
  let section = null;
  const out = [];
  let skip = false;
  for (const r of rows) {
    if (/^Now (you|ou) can\b/i.test(r.text)) { skip = r.pdf; continue; }
    if (skip === r.pdf) continue;
    skip = false;
    if (HEADINGS.test(r.text)) { section = r.text; out.push({ ...r, heading: r.text }); continue; }
    const n = exerciseNo(r);
    if (n && n >= next && n <= next + 2) { next = n + 1; r.ex = n; }
    r.section = section;
    out.push(r);
  }
  return { u, topic, subtitle, rows: out, pages };
}

/** Rows of the block that holds row k: back to its instruction start, on to the next exercise or heading. */
function blockAt(rows, k) {
  const [a, b] = blockRange(rows, k);
  return rows.slice(a, b);
}
function blockRange(rows, k) {
  let a = k;
  // a numbered item above is the end of another exercise
  while (a > 0 && rows[a].ex == null && !rows[a - 1].heading && !labelText(rows[a - 1].cells[0].t) && !(/^\d\s/.test(rows[a - 1].text) && rows[a - 1].ex == null) && sameParagraph(rows[a - 1], rows[a])) a--;
  let b = k + 1;
  while (b < rows.length && rows[b].ex == null && !rows[b].heading && !BOXES.test(rows[b].text)) b++;
  return [a, b];
}
const sameParagraph = (p, r) => p.pdf === r.pdf && r.y0 - p.y1 < 45 && Math.abs(p.x0 - r.x0) < 120;

// ---------- turns ----------
const NAME_RE = /^(Recorded voice|[A-Z][a-z]+(?:'s)?(?:\s(?:[A-Z][a-z]+|\d))?(?:\s?\+\s?[A-Z][a-z]+)?\s?\+?|[a-z]{3,}|[A-Z]{1,2}|[A-Z]\d):?,?$/;
const NOT_NAMES = /^(I|Thanks|Hello|Hi|Yes|No|Sure|Right|Good|Great|Fine|Oh|Well|OK|Okay|Sorry|Morning|Bye|Goodbye|Really|Please|Excellent|Wonderful|Perfect|Certainly|Thank|Hmm|Er|Um|Ah|See|Of|Not|Me|And|So|Then|But|Here|Pardon|Interesting|Absolutely|Lovely|Nice|Super|Fantastic|Brilliant|Cheers|Welcome|Agreed|Definitely|Exactly|Speaking|True|False|Watch|Listen|Play|Read|Use|Look|Complete|Match|Put|Write|Practise|Practice|Answer|Hold|Sounds|Wow|Great|Tomorrow|Today|Monday|Tuesday|Wednesday|Thursday|Friday|Yesterday|Bad|Lunch|Coffee|Not|Maybe|Excuse|Ok|Hey|Uh|Ahh|Mm)$/;
const cap = (s) => s.charAt(0).toUpperCase() + s.slice(1);
const labelText = (t) => (NAME_RE.test(t) && !NOT_NAMES.test(t.replace(/[:,]$/, "")) ? cap(t.replace(/[:,]$/, "")) : null);

/**
 * Dialogue turns from rows with a speaker column. A label may stand alone, centred on a turn of two or
 * three lines (the answer key): it takes the run of text lines around it. A label the OCR joined to
 * its text ("Visitor Yes, that's right.") is split off when the name is a label elsewhere.
 */
function parseTurns(rowsIn) {
  // gap numbers of the answer key ("[2] Receptionist …") stand before the label
  const rows0 = rowsIn.filter((r) => !r.heading && r.ex == null).map((r) => {
    let cells = r.cells;
    for (let k = 0; k < 3 && cells.length; k++) {
      const t = cells[0].t.replace(/^[[(]\d{1,2}[\])]\s*/, "").replace(/^I\s+(?=[A-Z][a-z]+\s)/, "");
      if (t === cells[0].t) break;
      cells = t ? [{ ...cells[0], t }, ...cells.slice(1)] : cells.slice(1);
    }
    return cells === r.cells ? r : cells.length ? { ...r, cells, x0: cells[0].x0 } : null;
  }).filter(Boolean);
  const labels = new Set(["You"]);
  const pure = (r) => {
    const l = labelText(r.cells[0].t);
    return l && /^[A-Z]/.test(r.cells[0].t) && (r.cells.length > 1 || rows0.some((x) => x !== r && x.pdf === r.pdf && Math.abs((x.y0 + x.y1) / 2 - (r.y0 + r.y1) / 2) < 45 && x.x0 > r.x1)) ? l : null;
  };
  for (const r of rows0) { const l = pure(r); if (l) labels.add(l); }
  const firstPure = rows0.findIndex((r) => pure(r));
  const lx0 = new Map();
  for (const r of rows0) if (pure(r)) { const g = `${r.pdf}/${r.col ?? 0}`; lx0.set(g, Math.min(lx0.get(g) ?? 1e9, r.x0)); }
  const names = [...labels].sort((a, b) => b.length - a.length);
  const GENERIC = /^((?:Mr|Ms|Mrs|Dr)\.? [A-Z][a-z]+|[A-Z][a-z]+(?:'s)?(?: \d)?)\s+(?=[A-Z(["'0-9.])/;
  const rows = rows0.map((r, k) => {
    const c = r.cells[0];
    if (labelText(c.t) && labels.has(labelText(c.t))) return r;
    let n = names.find((n) => c.t.toLowerCase().startsWith(n.toLowerCase() + " ") && /^[A-Z(]/.test(c.t.slice(n.length + 1)));
    // after the first label, a row that starts in the label column starts a turn
    const lx = lx0.get(`${r.pdf}/${r.col ?? 0}`);
    if (!n && firstPure >= 0 && k > firstPure && lx != null && r.x0 - lx < 50) {
      const m = GENERIC.exec(c.t);
      if (m && !NOT_NAMES.test(m[1])) { n = m[1]; labels.add(cap(n)); }
    }
    if (!n) return r;
    const split = Math.round(c.x0 + (c.x1 - c.x0) * (n.length / c.t.length));
    return { ...r, cells: [{ ...c, t: c.t.slice(0, n.length), x1: split }, { ...c, t: c.t.slice(n.length + 1), x0: split + 20 }, ...r.cells.slice(1)] };
  });
  const isLabelCell = (r) => { const l = labelText(r.cells[0].t); return l && labels.has(l) ? l : null; };
  // label column per page column
  const labelX = new Map();
  for (const r of rows) if (isLabelCell(r)) { const g = `${r.pdf}/${r.col ?? 0}`; labelX.set(g, Math.min(labelX.get(g) ?? 1e9, r.x0)); }
  const labelX1 = new Map();
  for (const r of rows) if (isLabelCell(r) && r.cells.length > 1) { const g = `${r.pdf}/${r.col ?? 0}`; labelX1.set(g, Math.max(labelX1.get(g) ?? 0, r.cells[0].x1)); }
  // text column per page column: where the text beside a label starts
  const textX = new Map();
  for (const r of rows) {
    if (!isLabelCell(r) || r.cells.length < 2) continue;
    const g = `${r.pdf}/${r.col ?? 0}`;
    textX.set(g, Math.min(textX.get(g) ?? 1e9, r.cells[1].x0));
  }
  // labels may be right-aligned ("Customer" over "You"): a label ends before the text column
  const spOf = (r) => {
    const l = isLabelCell(r);
    const g = `${r.pdf}/${r.col ?? 0}`;
    const lx = labelX.get(g), tx = textX.get(g) ?? 1e9;
    return l && (r.x0 - lx < 160 || Math.abs(r.cells[0].x1 - (labelX1.get(g) ?? 0)) < 45) && r.cells[0].x1 < tx - 8 ? l : null;
  };
  let first = rows.findIndex((r) => spOf(r));
  // a first label centred on a turn of several lines: its first lines come before it
  if (first > 0) {
    const lab = rows[first];
    const ly = (lab.y0 + lab.y1) / 2;
    let below = lab;
    while (first > 0 && !spOf(rows[first - 1]) && rows[first - 1].pdf === lab.pdf && rows[first - 1].x0 > lab.cells[0].x1 + 60
      && ly - (rows[first - 1].y0 + rows[first - 1].y1) / 2 < 120 && below.y0 - rows[first - 1].y0 < 71) { first--; below = rows[first]; }
  }
  if (first < 0) return { pre: rowsIn, turns: [] };
  const entries = rows.slice(first).flatMap((r) => {
    const sp = spOf(r);
    const g = `${r.pdf}/${r.col ?? 0}`;
    const textCells = sp ? r.cells.slice(1) : r.cells;
    const text = textCells.map((c) => c.t).join(" ").trim();
    const y = (r.y0 + r.y1) / 2;
    if (sp && textCells.length) {
      // a label centred between two lines of its turn shares a row with one of them: set it apart
      const lc = r.cells[0];
      const ly = (lc.y0 + lc.y1) / 2;
      const ty = textCells.reduce((a, c) => a + (c.y0 + c.y1) / 2, 0) / textCells.length;
      if (Math.abs(ly - ty) > 16) {
        return [
          { r, sp, text: "", y: ly, y0: lc.y0, g },
          { r: { ...r, y0: Math.min(...textCells.map((c) => c.y0)), y1: Math.max(...textCells.map((c) => c.y1)) }, sp: null, text, y: ty, y0: Math.min(...textCells.map((c) => c.y0)), g },
        ].sort((a, b) => a.y - b.y);
      }
    }
    return [{ r, sp, text, y, y0: r.y0, g }];
  });
  // Two layouts: labels on the first line of their turn (unit pages), or labels centred on the turn
  // (answer key, some telephone pages): a column with a label standing alone uses the second, and
  // there each text line belongs to the nearest label.
  const turns = [];
  const order = [...new Set(entries.map((e) => e.g))];
  let stop = false;
  for (const g of order) {
    if (stop) break;
    const es = entries.filter((e) => e.g === g);
    // evidence: a label alone between two lines, or a label line with a line of its turn just above it
    const centred = es.some((e) => e.sp && !e.text && es.some((x) => !x.sp && x.text && x.y < e.y && e.y - x.y < 50) && es.some((x) => !x.sp && x.text && x.y > e.y && x.y - e.y < 50))
      || es.some((e, i) => e.sp && e.text && i > 0 && !es[i - 1].sp && es[i - 1].text && e.y0 - es[i - 1].y0 < 62);
    if (centred) {
      const items = es.filter((e) => e.sp).map((l) => ({ speaker: l.sp, y: l.y, lines: l.text ? [{ y: l.y, y0: l.y0, t: l.text }] : [] }));
      const top = items[0].y, bottom = items.at(-1).y;
      // runs of text lines: lines of one turn are closer together than the turns
      const lines = es.filter((e) => !e.sp && e.text).map((e) => ({ y: e.y, y0: e.y0, t: e.text }));
      const all = [...lines, ...items.flatMap((it) => it.lines.map((l) => ({ ...l, own: it })))].sort((a, b) => a.y - b.y);
      const runs = [];
      for (const l of all) {
        const r = runs.at(-1);
        if (r && l.y0 - r.at(-1).y0 < 66) r.push(l); else runs.push([l]);
      }
      for (const run of runs) {
        const a = run[0].y - 32, b = run.at(-1).y + 32;
        if (run[0].y < top - 90) {
          const lead = run.filter((l) => !l.own).map((l) => ({ y: -1, t: l.t }));
          if (turns.length && run[0].y < top - 150) turns.at(-1).lines.push(...lead); else items[0].lines.push(...lead.map((l, i) => ({ ...l, y: -100 + i })));
          continue;
        }
        if (run[0].y > bottom + 140) { stop = true; break; }
        const inRun = items.filter((it) => it.y >= a && it.y <= b);
        for (const l of run) {
          if (l.own) continue;
          const pool = inRun.length ? inRun : items;
          const near = inRun.length === 1 ? inRun[0] : pool.reduce((p, q) => (Math.abs(q.y - l.y) < Math.abs(p.y - l.y) ? q : p));
          near.lines.push(l);
        }
      }
      // stacked labels ("Jenny," "Alex," "Tom") over one turn: the names join the turn below
      for (let i = items.length - 1; i > 0; i--) {
        const a = items[i - 1], b = items[i];
        if (!a.lines.length && b.y - a.y < 70) { b.speaker = `${a.speaker.replace(/,$/, "")}, ${b.speaker}`; items.splice(i - 1, 1); }
        else if (!b.lines.length && b.y - a.y < 70 && a.lines.length) { a.speaker = `${a.speaker.replace(/,$/, "")}, ${b.speaker}`; items.splice(i, 1); }
      }
      for (const it of items) turns.push({ speaker: it.speaker, lines: it.lines.sort((p, q) => p.y - q.y) });
    } else {
      let last = null;
      for (const e of es) {
        if (last && e.y0 - last.r.y1 > 170) { stop = true; break; }
        if (e.sp) turns.push({ speaker: e.sp, lines: [{ t: e.text }] });
        else if (turns.length) turns.at(-1).lines.push({ t: e.text });
        last = e;
      }
    }
  }
  for (const t of turns) {
    t.text = tidyTurn(t.lines.reduce((acc, l) => (/[a-z]-$/.test(acc) ? acc.slice(0, -1) + l.t : `${acc} ${l.t}`), "").trim());
    t.speaker = t.speaker.replace(/,$/, "");
    delete t.lines;
  }
  return { pre: rows.slice(0, first), turns: turns.filter((t) => t.text) };
}

const tidyTurn = (s) => fix(s).replace(/\(\d{1,2}\)\s*/g, "").replace(/\[\d{1,2}\]\s*/g, "").replace(/\s{2,}/g, " ").replace(/\s+([,.!?])/g, "$1").trim();

const words = (s) => s.toLowerCase().match(/[a-z]{3,}/g) ?? [];

const paraText = (rows) => {
  const out = [];
  rows.forEach((r, i) => {
    const p = rows[i - 1];
    const t = r.cells.map((c) => c.t).join("  ");
    if (p && sameParagraph(p, r) && !/^\d\s/.test(r.text) && r.x0 >= p.x0 - 10) out[out.length - 1] = /[a-z]-$/.test(out.at(-1)) ? out.at(-1).slice(0, -1) + t : `${out.at(-1)} ${t}`;
    else out.push(t);
  });
  return out.join("\n");
};

/**
 * A Key phrases box: one or two columns of phrase lists, each under a heading ("Greeting colleagues").
 * A phrase that wraps goes on in lower case or after a "/".
 */
function keyPhrases(boxRows) {
  const cells = boxRows.flatMap((r) => r.cells.map((c) => ({ ...c, page: r.page })));
  const right = cells.filter((c) => c.x0 > 900);
  const cols = right.length >= 2 && cells.length - right.length >= 2 ? (() => {
    const split = columnSplit(cells);
    return [cells.filter((c) => c.x0 < split), cells.filter((c) => c.x0 >= split)];
  })() : [cells];
  const out = [];
  for (const col of cols) {
    const rows = rowsOf(col, 0);
    let items = [];
    const flush = () => { if (items.length) out.push(...items.map((s) => `• ${s}`)); items = []; };
    rows.forEach((r) => {
      const t = r.text;
      const last = items.at(-1);
      const isHead = !/[.?!…,/]$/.test(t) && /^[A-Z][a-z]+(ing|ions?|ers?)?\b/.test(t) && t.split(" ").length <= 6 && !/^(Good|Hello|Hi|Can|Could|Would|Please|I|I'm|I'll|What|How|Is|Are|Do|Does|Thank|Thanks|See|Nice|Fine|Very|Yes|No|Let|It's|My|This|That|We|You)\b/.test(t);
      if (isHead) { flush(); if (out.length) out.push(""); out.push(t); return; }
      if (last && (/^[a-z(]/.test(t) || /[/,]$/.test(last) || /\s(of|to|for|the|a|an|and|your|this|these)$/.test(last))) items[items.length - 1] = `${last} ${t}`;
      else items.push(t);
    });
    flush();
    out.push("");
  }
  return out.join("\n").replace(/\n{3,}/g, "\n\n").trim();
}

// ---------- answer key ----------
function loadAnswers(book, dir) {
  const rows = [];
  for (let p = book.answers[0]; p <= book.answers[1]; p++) {
    for (const r of columnRows(dir, p, book.bookPage(p), fix)) {
      if (isFooter(r) || /^Answer key \/ Audio script$/.test(r.text) || /^Units? \d{1,2}\s*[-–]\s*\d{1,2}$/.test(r.text)) continue;
      rows.push({ ...r, pdf: p });
    }
  }
  const units = new Map();
  let cur = null, ex = null, section = null;
  for (const r of rows) {
    const m = /^Unit\s*(\d{1,2})\s+(.+)$/.exec(r.text);
    if (m && +m[1] === (cur?.u ?? 0) + 1) {
      cur = { u: +m[1], title: m[2], ex: new Map(), models: [], seen: new Set() }; units.set(cur.u, cur); ex = null; section = null; continue;
    }
    if (!cur) continue;
    if (HEADINGS.test(r.text)) {
      // a unit whose "Unit N" line the OCR lost starts with the first section again
      if (/^(Conversation|Telephone calls?|Email)$/.test(r.text) && cur.seen.has("first")) {
        cur = { u: cur.u + 1, title: null, ex: new Map(), models: [], seen: new Set() }; units.set(cur.u, cur); ex = null;
        warn(`answers U${cur.u}`, "unit heading not read, started at its first section");
      }
      if (/^(Conversation|Telephone calls?|Email)$/.test(r.text)) cur.seen.add("first");
      section = r.text; continue;
    }
    if (/^Model (conversation|presentation|email)$/i.test(r.text)) // "email": an OCR slip in book 2 unit 18
      { if (ex) cur.models.push(ex); continue; }
    if (r.cells.length === 1 && /^[1-9Il]$/.test(r.text)) {
      const n = /^[Il]$/.test(r.text) ? 1 : +r.text;
      ex = { n, section, rows: [] };
      if (!cur.ex.has(n)) cur.ex.set(n, ex);
      continue;
    }
    if (ex) ex.rows.push(r);
  }
  return units;
}

// ---------- reference pages (resource bank) ----------
function referencePhrases(book, dir, pdfFrom, pdfTo) {
  const groups = [];
  let g = null;
  for (let p = pdfFrom; p <= pdfTo; p++) {
    const cells = cellsOf(loadWords(dir, p)).filter((c) => !(c.x1 < 165 && ICON_RE.test(c.t)));
    for (const r of rowsOf(cells, book.bookPage(p), fix)) {
      if (isFooter(r) || /^On the phone/.test(r.text) || /photocopy|telephone for easy|^a$/.test(r.text)) continue;
      const heading = r.cells.length === 1 && /^[A-Z][a-z]+(\s[a-z/()]+|\s[A-Z][a-z]+){1,9}$/.test(r.text) && !/[.?!]$/.test(r.text) && r.text.split(" ").length >= 3 && /^(Asking|Giving|Answering|Leaving|Taking|Offering|Making|Saying|Ending|Checking|Spelling|Confirming|Dealing|Apolog|Explaining|Starting|Closing|Telephone|Phone|Thanking|Responding|Introducing)/.test(r.text);
      if (heading) { g = { heading: r.text, items: [] }; groups.push(g); continue; }
      if (!g) continue;
      for (const c of r.cells) {
        const last = g.items.at(-1);
        if (last && (/^(please\?|for me\?|[a-z])/.test(c.t)) && !/[.?!]$/.test(last)) g.items[g.items.length - 1] = `${last} ${c.t}`;
        else g.items.push(c.t);
      }
    }
  }
  return groups;
}

// ---------- durations ----------
const warnings = [];
const warn = (where, msg) => warnings.push({ where, msg });
function durationMs(file) {
  if (!process.env.FFPROBE || !existsSync(file)) return null;
  try {
    const s = execFileSync(process.env.FFPROBE, ["-v", "error", "-show_entries", "format=duration", "-of", "csv=p=0", file],
      { encoding: "utf8", stdio: ["ignore", "pipe", "pipe"] });
    return Math.round(parseFloat(s) * 1000);
  } catch {
    warn(file, "ffprobe could not read the file");
    return null;
  }
}

// ---------- build one book ----------
function trackNoText(n) {
  const nn = String(n).padStart(2, "0");
  return (t) => t.replace(/(?<=Track\s+)[IOl0-9 ]{1,4}/g, (m) => m.replace(/[Il]/g, "1").replace(/O/g, "0").replace(/\s+/g, "")).includes(`Track ${nn}`);
}

function build(no) {
  const book = BOOKS[no];
  const dir = join(root, "tools", "workplace", `ocr${no}`);
  const OUT = join(root, "app", "src", "main", "assets", `workplace${no}`);
  const answers = loadAnswers(book, dir);
  const units24 = [];
  for (let u = 1; u <= 24; u++) units24.push(loadUnit(book, dir, u));
  // unit of each track: the unit whose pages hold it
  const unitOfPdf = (pdf) => Math.floor((pdf - book.firstPdf) / 4) + 1;
  const allTracks = [];
  const timing = [];
  const modelUse = new Map();
  let prevPrompt = null;
  // anchor row of each CD track: the row with "Track NN", else the instruction beside the CD icon
  function anchorOf(n, spec) {
    const [pdf, iconNo = 1, kindHint] = spec;
    const id = `T${String(n).padStart(2, "0")}`;
    const u = unitOfPdf(pdf);
    const unit = units24[u - 1];
    const rows = unit.rows;
    // anchor: the row with "Track NN", else the CD icon
    let k = rows.findIndex((r) => r.pdf === pdf && trackNoText(n)(r.text));
    if (kindHint === "conv") k = rows.findIndex((r) => r.ex === 1);
    if (k < 0) {
      const icon = unit.pages.find((p) => p.pdf === pdf).icons[iconNo - 1];
      if (!icon) { warn(id, `no "Track ${n}" text and no CD icon ${iconNo} on pdf p${pdf}`); return null; }
      const iy = (icon.y0 + icon.y1) / 2;
      // the instruction beside the icon (not a numbered item under it)
      const near = rows.map((r, i) => ({ r, i })).filter(({ r }) => r.pdf === pdf && Math.abs((r.y0 + r.y1) / 2 - iy) < 110);
      const instr = near.filter(({ r }) => /\b(Listen|listen|Play|repeat|Track)\b/.test(r.text));
      const pick = (instr.length ? instr : near.filter(({ r }) => !/^\d\s/.test(r.text) || r.ex != null)).sort((a, b) => Math.abs((a.r.y0 + a.r.y1) / 2 - iy) - Math.abs((b.r.y0 + b.r.y1) / 2 - iy))[0] ?? near[0];
      k = pick ? pick.i : rows.findIndex((r) => r.pdf === pdf && r.y1 > iy - 70);
      if (k < 0) { warn(id, "icon below the last row"); return null; }
      warn(id, `found by icon on pdf p${pdf} (row "${rows[k].text.slice(0, 50)}")`);
    }
    return { u, k };
  }
  const anchors = new Map();
  for (const [nStr, spec] of Object.entries(book.tracks)) if (spec[2] !== "reference") anchors.set(+nStr, anchorOf(+nStr, spec));
  // paragraph starts of all anchors of a unit: a block ends before another track's instruction
  // (not the "Then listen to Track NN to compare" line of a prompt's model)
  const starts = (u) => [...anchors.values()].filter((a) => a && a.u === u && !(/to compare/.test(units24[u - 1].rows[a.k].text) && !/Play/.test(units24[u - 1].rows[a.k].text)))
    .map((a) => blockRange(units24[u - 1].rows, a.k)[0]);
  for (const [nStr, spec] of Object.entries(book.tracks)) {
    const n = +nStr;
    const [pdf, iconNo = 1, kindHint, unitOverride] = spec;
    const id = `T${String(n).padStart(2, "0")}`;
    const audio = `audio/${id}.ogg`;
    const base = { id, cd: 1, track: n, page: book.bookPage(pdf), audio, durationMs: null };
    if (kindHint === "reference") {
      const groups = referencePhrases(book, dir, pdf, pdf + 1);
      allTracks.push({ ...base, unit: unitOverride, lesson: unitOverride, activity: "phrases", part: "On the phone – useful phrases", instruction: INSTRUCTION.reference, groups });
      timing.push({ id, words: groups.reduce((a, g) => a + g.items.join(" ").split(/\s+/).length, 0) });
      continue;
    }
    const a = anchors.get(n);
    if (!a) continue;
    const { u } = a;
    let { k } = a;
    const unit = units24[u - 1];
    const rows = unit.rows;
    // the model after a prompt ("Play Track 50 … Then listen to Track 51") shares the prompt's block
    if (prevPrompt && prevPrompt.n === n - 1 && trackNoText(n)(prevPrompt.text)) k = prevPrompt.k;
    const [ba, bb] = blockRange(rows, k);
    let pe = ba;
    while (pe + 1 < bb && sameParagraph(rows[pe], rows[pe + 1]) && !/^\d\s/.test(rows[pe + 1].text)) pe++;
    const stop = starts(u).filter((x) => x > Math.max(k, pe) && x < bb).sort((p, q) => p - q)[0] ?? bb;
    const block = rows.slice(ba, stop);
    const exStart = block.find((r) => r.ex != null)?.ex ?? null;
    const exRow = rows.slice(0, k + 1).findLast((r) => r.ex != null);
    const ex = exStart ?? exRow?.ex ?? null;
    const blockText = block.map((r) => r.text).join(" ");
    // the instruction: the first paragraph of the block
    let ie = 1;
    while (ie < block.length && sameParagraph(block[ie - 1], block[ie]) && !labelText(block[ie].cells[0].t) && !/^\d\s/.test(block[ie].text)) ie++;
    const own = block.slice(0, ie).map((r) => r.text).join(" ");
    const playSentence = own.match(/Play Track[^.]*/)?.[0] ?? "";
    let kind = book.groups?.[n] ? "repeat"
      : prevPrompt && prevPrompt.n === n - 1 && prevPrompt.k === k ? "model"
      : kindHint
      ?? (/speak[^.]{0,12}after the beep/.test(own) && trackNoText(n)(playSentence) ? "prompt"
        : /repeat/.test(own) ? "repeat"
        : /Play Track/.test(own) && /compare/.test(own) && !trackNoText(n)(playSentence) ? "model"
        : /compare your/.test(own) ? "model"
        : /check/.test(own) ? "check" : "listen");
    if (book.video.includes(u) && kind === "conv") warn(id, "a CD conversation in a video unit");
    const { pre, turns: pageTurns } = parseTurns(block);
    const instructionEn = paraText(pre).replace(/^\d\s+/, "").replace(/\s+/g, " ").trim() || null;
    let turns = [], groups = [];
    const key = answers.get(u);
    if (kind === "model" || kind === "check" || kind === "listen") {
      let exA = null;
      if (kind === "model") {
        const used = modelUse.get(u) ?? 0;
        exA = key?.models[used] ?? (ex != null ? key?.ex.get(ex) : null);
        modelUse.set(u, used + 1);
      } else {
        // the answer-key exercise that shares the most words with the page (the sentences to put in
        // order, or the form to complete); a model conversation is never it
        const pageWords = new Set(words(blockText));
        let best = null;
        for (const e of key?.ex.values() ?? []) {
          if (key.models.includes(e)) continue;
          const ws = words(e.rows.map((r) => r.text).join(" "));
          const hit = ws.filter((w) => pageWords.has(w)).length / Math.max(8, ws.length);
          const script = /^Audio script$/.test(e.rows[0]?.text ?? "");
          const hasTurns = parseTurns(e.rows).turns.length >= 3;
          const score = hit + (e.n === ex ? 0.15 : 0) + (kind === "listen" && script ? 0.3 : 0) + (kind === "check" && hasTurns ? 0.3 : 0);
          if (!best || score > best.score) best = { e, score };
        }
        exA = best && best.score > 0.25 ? best.e : null;
        if (exA && exA.n !== ex) warn(id, `${kind}: answer-key exercise ${exA.n} chosen by its words (page exercise ${ex})`);
      }
      if (!exA) warn(id, `no answer-key exercise for ${kind} (exercise ${ex})`);
      else {
        const akRows = exA.rows.filter((r) => !/^Audio script$/.test(r.text));
        turns = parseTurns(akRows).turns;
        // a voicemail or a model presentation: one speaker, no labels
        if (!turns.length && akRows.length && !/^See page/.test(akRows[0].text)) turns = [{ text: tidyTurn(paraText(akRows).replace(/\n/g, " ").replace(/\s*Suggested answer\b.*$/s, "")) }];
      }
      if (!turns.length) {
        warn(id, `${kind}: answer key exercise ${exA?.n ?? "?"} has no turns; page text used`);
        turns = pageTurns;
      }
    } else if (kind === "prompt" || kind === "conv") {
      turns = pageTurns;
    } else if (kind === "repeat" && book.groups?.[n]) {
      groups = book.groups[n];
    } else if (kind === "repeat") {
      const items = [];
      for (const r of block.slice(1)) {
        const m = /^(\d)\s+(.+)$/.exec(r.text);
        if (m) items.push(m[2]);
        else if (items.length && r.x0 > 230 && !/^[A-Z]/.test(r.text)) items[items.length - 1] += " " + r.text;
      }
      const inline = /repeat the [a-z ]+:\s*(.+)$/.exec(blockText);
      if (!items.length && inline) items.push(...inline[1].split(/\s+\d\s+/).map((s) => s.replace(/^\d\s+/, "")));
      groups = [{ heading: "Nghe và nhắc lại", items: items.map(tidyTurn) }];
      if (!items.length) warn(id, "repeat: no items");
    }
    if ((kind !== "repeat") && !turns.length) {
      warn(id, `${kind}: no turns, the instruction is shown instead`);
      turns = [{ text: instructionEn ?? "(xem sách)" }];
    }
    const part = { conv: "Hội thoại", prompt: "Đến lượt bạn (nói sau tiếng bíp)", model: "Hội thoại mẫu", check: "Nghe và kiểm tra", listen: "Bài nghe", repeat: "Nghe và nhắc lại" }[kind];
    const monologue = turns.length > 0 && new Set(turns.map((x) => x.speaker ?? "-")).size < 2;
    const activity = kind === "repeat" ? "phrases" : kind === "listen" || kind === "check" || monologue ? "listening" : "conversation";
    const t = {
      ...base, unit: u, lesson: u, activity, part: ex ? `${part} – bài ${ex}` : part,
      instruction: [INSTRUCTION[kind], instructionEn].filter(Boolean).join("\n"),
    };
    if (groups.length) t.groups = groups;
    else { t.turns = turns.map((x) => (x.speaker ? { speaker: x.speaker, text: x.text } : { text: x.text })); t.speakers = [...new Set(turns.map((x) => x.speaker).filter(Boolean))]; }
    t._kind = kind;
    prevPrompt = kind === "prompt" ? { n, k, text: blockText } : null;
    allTracks.push(t);
    timing.push({ id, kind, words: (t.turns ?? []).reduce((a, x) => a + x.text.split(/\s+/).length, 0) + (t.groups ?? []).reduce((a, g) => a + g.items.join(" ").split(/\s+/).length, 0) });
  }
  // ---- conversations of the video units: page exercise 1, audio cut from the DVD ----
  const cuts = readFileSync(join(root, "tools", "workplace", "video-cuts.tsv"), "utf8").split("\n")
    .filter((l) => l && !l.startsWith("#")).map((l) => l.split("\t")).filter((c) => +c[0] === no);
  for (const [, uStr] of cuts) {
    const u = +uStr;
    const unit = units24[u - 1];
    let k = unit.rows.findIndex((r) => r.ex === 1);
    if (k < 0) {
      // the exercise number was not read: the instruction beside the DVD icon
      const icon = unit.pages[0].dvd[0];
      if (icon) k = unit.rows.findIndex((r) => r.pdf === unit.pages[0].pdf && r.y1 > (icon.y0 + icon.y1) / 2 - 100);
      if (k < 0) { warn(`U${u}`, "video unit: exercise 1 not found"); continue; }
    }
    const block = blockAt(unit.rows, k);
    const { pre, turns } = parseTurns(block);
    if (turns.length < 4) warn(`U${u}`, `video conversation has ${turns.length} turns`);
    const id = `V${String(u).padStart(2, "0")}`;
    allTracks.push({
      id, cd: 0, track: u, unit: u, lesson: u, page: block[0].page, activity: "conversation", part: "Hội thoại (video)",
      instruction: [INSTRUCTION.video, paraText(pre).replace(/^\d\s+/, "").replace(/\s+/g, " ").trim()].filter(Boolean).join("\n"),
      audio: `audio/${id}.ogg`, durationMs: null,
      turns: turns.map((x) => ({ speaker: x.speaker, text: x.text })), speakers: [...new Set(turns.map((x) => x.speaker))], _kind: "video",
    });
    timing.push({ id, kind: "video", words: turns.reduce((a, x) => a + x.text.split(/\s+/).length, 0) });
  }

  // ---- patches checked against the page images ----
  for (const p of book.turnPatches ?? []) {
    const t = allTracks.find((x) => x.id === p.track);
    if (!t) { warn(p.track, "turn patch: no such track"); continue; }
    if (p.insert != null) t.turns.splice(p.insert, 0, ...p.turns);
    else if (p.index != null) {
      if (p.expect && !t.turns[p.index]?.text.startsWith(p.expect)) { warn(p.track, `turn patch ${p.index} does not fit ("${t.turns[p.index]?.text}")`); continue; }
      t.turns.splice(p.index, p.remove ?? 1, ...(p.turns ?? []));
    }
    t.speakers = [...new Set(t.turns.map((x) => x.speaker).filter(Boolean))];
  }

  // ---- reading texts of each unit ----
  const units = [];
  for (const unit of units24) {
    const u = unit.u;
    const docs = [];
    if (unit.subtitle) docs.push({ id: `W${no}_U${u}_goals`, title: "Mục tiêu bài", text: unit.subtitle.split(" · ").map((s) => `• ${s}`).join("\n") });
    const rows = unit.rows;
    let n = 0;
    rows.forEach((r, k) => {
      if (!r.heading || !BOXES.test(r.heading)) return;
      let b = k + 1;
      while (b < rows.length && !rows[b].heading && rows[b].ex == null) b++;
      const box = rows.slice(k + 1, b).filter((x) => !/^Go to page \d+/.test(x.text));
      if (!box.length) return;
      const text = r.heading === "Key phrases" ? keyPhrases(box) : paraText(box);
      if (!text.trim()) return;
      docs.push({ id: `W${no}_U${u}_${++n}`, title: r.heading, text });
    });
    // email units: the email(s) of exercise 1 are the reading text
    const e1 = rows.findIndex((r) => r.ex === 1);
    if (e1 >= 0 && rows.slice(Math.max(0, e1 - 2), e1).some((r) => r.heading === "Email" || r.heading === "Emails")) {
      const block = blockAt(rows, e1);
      docs.splice(unit.subtitle ? 1 : 0, 0, { id: `W${no}_U${u}_email`, title: "Email mẫu", text: paraText(block).replace(/^\d\s+/, "") });
    }
    const lessonTracks = allTracks.filter((t) => t.unit === u).sort((a, b) => (a.cd === 0 ? -1 : b.cd === 0 ? 1 : a.track - b.track));
    if (!unit.topic) warn(`U${u}`, "no unit title");
    units.push({
      unit: u, topic: unit.topic, video: null, grammar: docs,
      lessons: [{ lesson: u, title: unit.topic, tracks: lessonTracks, vocabulary: null, readingWriting: null }],
    });
  }
  return { book, answers, units24, allTracks, timing, OUT, units };
}

// ---------- main ----------
for (const no of only) {
  warnings.length = 0;
  for (const k of fixUse.keys()) fixUse.set(k, 0);
  const r = build(no);
  const { OUT, units, allTracks, timing } = r;
  if (process.env.AK) {
    for (const u of process.env.AK.split(",").map(Number)) {
      const a = r.answers.get(u);
      console.log(`=== U${u} ${a?.title} models=${a?.models.map((m) => m.n)}`);
      for (const [n, e] of a?.ex ?? []) console.log(`  [${n}] ${e.section}: ${e.rows.map((x) => x.text).join(" / ").slice(0, 400)}`);
    }
  }
  // every audio file has its track, every track its audio
  const files = new Set(existsSync(join(OUT, "audio")) ? readdirSync(join(OUT, "audio")).filter((f) => f.endsWith(".ogg") && !f.includes(".part")) : []);
  for (const t of allTracks) {
    if (!files.delete(t.audio.replace("audio/", ""))) warn(t.id, `no encoded audio ${t.audio}`);
    t.durationMs = durationMs(join(OUT, t.audio));
    for (const x of t.turns ?? []) if (!x.text) warn(t.id, `empty turn of ${x.speaker}`);
    if (t.activity === "conversation" && (t.speakers?.length ?? 0) < 2) warn(t.id, `conversation with speakers ${JSON.stringify(t.speakers)}`);
  }
  for (const f of files) warn(f, "audio file without a track");
  for (const [re, n] of fixUse) if (!n) warn("FIXES", `fix ${re} was not used`);
  const rates = timing.map((x) => {
    const t = allTracks.find((y) => y.id === x.id);
    return { ...x, sec: t.durationMs ? t.durationMs / 1000 : null, wps: t.durationMs ? +(x.words / (t.durationMs / 1000)).toFixed(2) : null };
  });
  for (const x of rates) {
    // a prompt track has pauses for the learner; a reference list is read slowly
    const lo = x.kind === "prompt" ? 0.5 : x.kind === "repeat" || x.kind === "reference" ? 0.3 : 1.2;
    if (x.wps != null && (x.wps < lo || x.wps > 3.6)) warn(x.id, `speaking rate ${x.wps} words/s (${x.kind}, ${x.words} words, ${x.sec} s): check the text`);
  }
  for (const t of allTracks) delete t._kind;
  const tracks = units.flatMap((u) => u.lessons[0].tracks);
  const stats = {
    units: units.length,
    lessons: units.length,
    tracks: tracks.length,
    byActivity: tracks.reduce((a, t) => ({ ...a, [t.activity]: (a[t.activity] ?? 0) + 1 }), {}),
    videoConversations: tracks.filter((t) => t.cd === 0).length,
    turns: tracks.reduce((a, t) => a + (t.turns?.length ?? 0), 0),
    phraseItems: tracks.reduce((a, t) => a + (t.groups ?? []).reduce((b, g) => b + g.items.length, 0), 0),
    textDocs: units.reduce((a, u) => a + u.grammar.length, 0),
    audioMinutes: +(tracks.reduce((a, t) => a + (t.durationMs ?? 0), 0) / 60000).toFixed(1),
    warnings: warnings.length,
  };
  if (process.env.DEBUG) {
    for (const t of tracks) {
      console.log(`\n## ${t.id} U${t.unit} p${t.page} ${t.part}\n   ${t.instruction.split("\n").slice(1).join(" ").slice(0, 160)}`);
      for (const x of t.turns ?? []) console.log(`   ${x.speaker ?? "-"}: ${x.text}`);
      for (const g of t.groups ?? []) console.log(`   [${g.heading}] ${g.items.join(" | ")}`);
    }
    if (process.env.DEBUG === "docs") for (const u of units) for (const d of u.grammar) console.log(`\n### U${u.unit} ${d.title}\n${d.text}`);
  }
  const title = r.book.title;
  mkdirSync(OUT, { recursive: true });
  writeFileSync(join(OUT, `workplace${no}.json`), JSON.stringify({ schema: 1, title, stats, units }, null, 1));
  writeFileSync(join(root, "tools", "workplace", `review${no}.md`),
    `# ${title} content review\n\n\`\`\`json\n${JSON.stringify(stats, null, 2)}\n\`\`\`\n\n` +
    `## Speaking rate per recording (words in the book / seconds)\n\n| track | kind | words | s | words/s |\n|---|---|---|---|---|\n` +
    rates.map((x) => `| ${x.id} | ${x.kind} | ${x.words} | ${x.sec ?? "?"} | ${x.wps ?? "?"} |`).join("\n") +
    `\n\n## Warnings (${warnings.length})\n\n` + warnings.map((w) => `- **${w.where}**: ${w.msg}`).join("\n") + "\n");
  console.log(JSON.stringify({ book: no, ...stats }));
  if (warnings.length) console.log(warnings.map((w) => `${w.where}: ${w.msg}`).join("\n"));
}
