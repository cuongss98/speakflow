// Page model for the Windows OCR word boxes (ocr-pdf.ps1 TSV: line, x0, y0, x1, y1, text at 2000 px
// page width), shared by build-content.mjs. Same method as tools/speakingnaturally: words are cut into
// cells at wide gaps and cells are put into rows by the middle of their height.
import { readFileSync } from "node:fs";
import { join } from "node:path";

/** Words closer than this (px) are one cell. */
export const GAP = 45;

export function loadWords(dir, pdfPage) {
  const file = join(dir, `p${String(pdfPage).padStart(3, "0")}.tsv`);
  return readFileSync(file, "utf8").split("\n").filter(Boolean).map((s) => {
    const [line, x0, y0, x1, y1, ...t] = s.split("\t");
    return { line: +line, x0: +x0, y0: +y0, x1: +x1, y1: +y1, t: t.join("\t") };
  });
}

/** Runs of words of one OCR line, cut at wide gaps. */
export function cellsOf(words, gap = GAP) {
  const cells = [];
  const byLine = new Map();
  for (const w of words) (byLine.get(w.line) ?? byLine.set(w.line, []).get(w.line)).push(w);
  for (const ws of byLine.values()) {
    ws.sort((a, b) => a.x0 - b.x0);
    let cur = null;
    for (const w of ws) {
      if (cur && w.x0 - cur.x1 <= gap) {
        cur.t += " " + w.t; cur.x1 = w.x1; cur.y0 = Math.min(cur.y0, w.y0); cur.y1 = Math.max(cur.y1, w.y1);
      } else {
        cur = { ...w }; cells.push(cur);
      }
    }
  }
  return cells;
}

/** Cells whose vertical middles fall inside one band make a row; rows run top to bottom. */
export function rowsOf(cells, page, tidy = (t) => t) {
  const sorted = cells.slice().sort((a, b) => (a.y0 + a.y1) - (b.y0 + b.y1));
  const rows = [];
  for (const c of sorted) {
    const m = (c.y0 + c.y1) / 2;
    const r = rows.find((r) => m > r.y0 + 4 && m < r.y1 - 4);
    if (r) { r.cells.push(c); r.y0 = Math.min(r.y0, c.y0); r.y1 = Math.max(r.y1, c.y1); } else rows.push({ y0: c.y0, y1: c.y1, cells: [c] });
  }
  rows.sort((a, b) => a.y0 - b.y0);
  for (const r of rows) {
    r.cells.sort((a, b) => a.x0 - b.x0);
    for (const c of r.cells) c.t = tidy(c.t.replace(/\s+([,.!?;:])(?=\s|$)/g, "$1").trim());
    r.cells = r.cells.filter((c) => c.t);
    r.x0 = r.cells[0]?.x0 ?? 0;
    r.x1 = r.cells.at(-1)?.x1 ?? 0;
    r.text = r.cells.map((c) => c.t).join(" ");
    r.page = page;
  }
  return rows.filter((r) => r.cells.length);
}

/**
 * The x that splits a two-column page: the place between 800 and 1150 px that the fewest cells
 * cross (ties: the widest empty band).
 */
export function columnSplit(cells) {
  let best = null;
  for (let x = 800; x <= 1150; x += 5) {
    const cross = cells.filter((c) => c.x0 < x && c.x1 > x).length;
    if (!best || cross < best.cross) best = { x, cross, run: 1 };
    else if (cross === best.cross && best.x + best.run * 5 === x) best.run++;
  }
  return best.x + Math.floor((best.run - 1) / 2) * 5;
}

/** A two-column page read as left column, then right column. */
export function columnRows(dir, pdfPage, page, tidy) {
  const cells = cellsOf(loadWords(dir, pdfPage));
  const split = columnSplit(cells);
  const left = cells.filter((c) => c.x0 < split);
  const right = cells.filter((c) => c.x0 >= split);
  return [...rowsOf(left, page, tidy).map((r) => ({ ...r, col: 0 })), ...rowsOf(right, page, tidy).map((r) => ({ ...r, col: 1 }))];
}

export function pageRows(dir, pdfPage, page, tidy) {
  return rowsOf(cellsOf(loadWords(dir, pdfPage)), page, tidy);
}
