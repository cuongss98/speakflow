import { readFileSync, existsSync } from 'node:fs';
export const pageName = (n) => 'p' + String(n).padStart(3, '0');
/** words of a page: {line,x0,y0,x1,y1,t} from the Windows OCR tsv */
export function words(book, n) {
  const f = `ocr${book}/${pageName(n)}.tsv`;
  if (!existsSync(f)) return [];
  return readFileSync(f, 'utf8').split('\n').filter(Boolean).map(l => {
    const [line, x0, y0, x1, y1, ...t] = l.split('\t');
    return { line: +line, x0: +x0, y0: +y0, x1: +x1, y1: +y1, t: t.join('\t') };
  });
}
export function lines(book, n) {
  const m = new Map();
  for (const w of words(book, n)) { if (!m.has(w.line)) m.set(w.line, []); m.get(w.line).push(w); }
  return [...m.values()].map(ws => ({ x0: Math.min(...ws.map(w => w.x0)), y0: Math.min(...ws.map(w => w.y0)), x1: Math.max(...ws.map(w => w.x1)), y1: Math.max(...ws.map(w => w.y1)), t: ws.map(w => w.t).join(' ') }));
}
export const text = (book, n) => existsSync(`ocr${book}/${pageName(n)}.txt`) ? readFileSync(`ocr${book}/${pageName(n)}.txt`, 'utf8') : '';
