import { readFileSync, readdirSync } from 'node:fs';
const book = process.argv[2];
const re = /Focused Listening|Listening Challenge|Listen and (Write|Check|Repeat)[A-Za-z ]*|Dictation|You will hear|Listen to the|Listen again|Listen and [A-Za-z]+/gi;
for (const f of readdirSync(`ocr${book}`).filter(f => f.endsWith('.txt')).sort()) {
  const t = readFileSync(`ocr${book}/${f}`, 'utf8');
  const m = [...new Set((t.match(re) || []).map(s => s.trim()))];
  if (m.length) console.log(f.slice(1, 4), m.join(' | '));
}
