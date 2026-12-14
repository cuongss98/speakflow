// Reads the "Recording Scripts" pages at the back of a face2face Student's Book from the Windows OCR
// word boxes (tools/workplace/ocr-pdf.ps1 TSV) and splits them into recordings R<unit>.<n>.
// Each page has three columns; a recording starts at its label row ("R2.3"), a turn starts with a
// speaker name or initial at the left edge of the column, and indented rows continue the turn.
import { readdirSync, readFileSync } from "node:fs";
import { join } from "node:path";
import { loadWords, cellsOf, rowsOf } from "../workplace/layout.mjs";

/** Shop watermark and page furniture printed on every page of these scans. */
const NOISE = /IELTS|PHOTO GI|TOEICBOOK|toeicbookstore|BOOKSTORE|Mua s|0164|^1275$|^283$|Recording Scripts|^RecordingScripts$|^\d{3}$/i;

export function scriptPages(dir) {
  const pages = readdirSync(dir).filter((f) => /^p\d{3}\.txt$/.test(f)).map((f) => +f.slice(1, 4)).sort((a, b) => a - b);
  // The scripts start at the first page in the back half headed "Recording Scripts"; from there on,
  // every page with a few recording labels is a script page.
  const text = (p) => readFileSync(join(dir, `p${String(p).padStart(3, "0")}.txt`), "utf8");
  const start = pages.find((p) => p > pages.length / 2 && /recording\s*sc/i.test(text(p)));
  return pages.filter((p) => p >= start && (text(p).match(LABEL_G) ?? []).length >= 3);
}

const LABEL_G = /\bR\s?[0-9IlO]{1,2}\s?[.,]\s?[0-9IlO]{1,2}\b/g;
const digits = (s) => +s.replace(/[Il]/g, "1").replace(/O/g, "0");

/** "R2.3", "RI.22", "R2.I2" → { unit, n }. */
export function parseLabel(t) {
  const m = /^R\s?([0-9IlO]{1,2})\s?[.,]\s?([0-9IlO]{1,2})$/.exec(t.trim());
  return m ? { unit: digits(m[1]), n: digits(m[2]) } : null;
}

/** x positions that split a page into its three columns (fewest cells crossing near W/3 and 2W/3). */
function splits(cells) {
  const w = Math.max(...cells.map((c) => c.x1));
  return [w / 3, (2 * w) / 3].map((g) => {
    let best = null;
    for (let x = g - 200; x <= g + 200; x += 5) {
      const cross = cells.filter((c) => c.x0 < x && c.x1 > x).length;
      if (!best || cross < best.cross) best = { x, cross };
    }
    return best.x;
  });
}

/** Rows of all script pages, column by column, with each column's left edge. */
export function scriptRows(dir, pages = scriptPages(dir)) {
  const out = [];
  for (const p of pages) {
    const cells = cellsOf(loadWords(dir, p), 25).filter((c) => !NOISE.test(c.t));
    if (!cells.length) continue;
    const [a, b] = splits(cells);
    const cols = [cells.filter((c) => c.x0 < a), cells.filter((c) => c.x0 >= a && c.x0 < b), cells.filter((c) => c.x0 >= b)];
    cols.forEach((cc, col) => {
      if (!cc.length) return;
      const rows = rowsOf(cc, p);
      // Left edge: the most common start among the leftmost starts (rows drift a little on a scan).
      const left = rows.map((r) => r.x0).sort((x, y) => x - y)[Math.floor(rows.length * 0.1)] ?? rows[0].x0;
      for (const r of rows) out.push({ ...r, col, left });
    });
  }
  return out;
}

const NAME = /^[A-Z][A-Z'-]+(?:\s[A-Z][A-Z'-]+)?(?=\s|$)/;

/**
 * Recordings in book order: { unit, n, page, rows } where rows keep their x offset from the column
 * edge, so speaker starts and continuations can be told apart.
 */
export function recordings(dir) {
  const recs = [];
  let cur = null;
  for (const r of scriptRows(dir)) {
    // "RI.7 RI.8": one script printed for two recordings (the second is a repeat or a drill of it).
    const many = r.text.split(/\s+(?=R)/).map(parseLabel);
    if (many.length > 1 && many.every(Boolean)) {
      // Labels of several units on one row are a list (a review page), not a script.
      if (new Set(many.map((l) => l.unit)).size > 1) { cur = null; continue; }
      cur = { ...many[0], id: `R${many[0].unit}.${many[0].n}`, page: r.page, rows: [], also: many.slice(1).map((l) => `R${l.unit}.${l.n}`) };
      recs.push(cur);
      continue;
    }
    const lab = parseLabel(r.text) ?? (r.cells.length > 1 ? parseLabel(r.cells[0].t) : null);
    if (lab) {
      cur = { ...lab, id: `R${lab.unit}.${lab.n}`, page: r.page, rows: [] };
      recs.push(cur);
      const rest = parseLabel(r.text) ? [] : r.cells.slice(1);
      if (rest.length) cur.rows.push({ indent: rest[0].x0 - r.left, cells: rest, text: rest.map((c) => c.t).join(" ") });
      continue;
    }
    if (cur) cur.rows.push({ indent: r.x0 - r.left, cells: r.cells, text: r.text });
  }
  // A label can be OCR'd twice (column break) – keep the first copy, add rows of the second.
  const byId = new Map();
  for (const r of recs) {
    const old = byId.get(r.id);
    if (old) old.rows.push(...r.rows); else byId.set(r.id, r);
  }
  return [...byId.values()];
}

/**
 * Splits a recording's rows into turns. A row starts a turn when its first cell is a speaker
 * (an all-caps name, or a lone initial set apart from the text) at the column edge.
 */
export function toTurns(rec) {
  const turns = [];
  const names = new Map();
  for (const row of rec.rows) {
    let speaker = null;
    let text = row.text;
    const first = row.cells[0];
    const atEdge = row.indent < 30;
    if (atEdge && row.cells.length > 1 && /^[A-Za-z]{1,2}$/.test(first.t) && row.cells[1].x0 - first.x1 > 20) {
      speaker = first.t.toUpperCase();
      // An initial stands for the latest name given with that letter.
      if (names.has(speaker[0])) speaker = names.get(speaker[0]);
      text = row.cells.slice(1).map((c) => c.t).join(" ");
    } else if (atEdge) {
      const m = NAME.exec(text);
      if (m && m[0].length >= 2 && !/^(I|OK|CD|DVD|TV|UK|USA|ANSWERS?)$/.test(m[0])) {
        speaker = m[0];
        text = text.slice(m[0].length).trim();
        names.set(speaker[0], speaker);
      }
    }
    const item = /^(\d{1,2})\s+(?=\S)/.exec(text);
    if (speaker) turns.push({ speaker, text });
    else if (atEdge && item && !turns.some((t) => t.speaker)) turns.push({ item: +item[1], text: text.slice(item[0].length) });
    else if (turns.length && (!atEdge || !/[.?!]$/.test(turns.at(-1).text) || turns.at(-1).speaker)) turns.at(-1).text += " " + text;
    else turns.push({ text });
  }
  return turns.filter((t) => t.text.trim());
}
