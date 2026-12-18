import { readFileSync, readdirSync } from 'node:fs';
const book = process.argv[2];
let n = 0;
for (const f of readdirSync(`ocr${book}`).filter(f => f.endsWith('.txt')).sort()) {
  const t = readFileSync(`ocr${book}/${f}`, 'utf8');
  const m = t.split('\n').map(s => s.trim()).filter(s => /^[1-3][,.]\s?\d{1,2}$/.test(s));
  if (m.length) { n += m.length; console.log(f.slice(1, 4), m.join(' ')); }
}
console.error('icon hits', n);
