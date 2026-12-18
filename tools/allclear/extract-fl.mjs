import { lines, text } from './lib.mjs';
const book = process.argv[2];
const N = +process.argv[3] || 240;
// pages with a "Focused Listening" heading in the lesson body
const fl = [];
for (let n = 12; n <= N; n++) {
  const L = lines(book, n);
  const h = L.find(l => /^Focused\s+Listening/i.test(l.t) && l.y0 < 700);
  if (h && !fl.length || (h && n - fl[fl.length - 1] > 5)) fl.push(n);
}
console.log(book, 'FL pages', fl.join(' '));
for (const start of fl.slice(0, 9)) {
  let labels = [], textLines = [], pages = [];
  for (let n = start; n < start + 3; n++) {
    const L = lines(book, n); pages.push(n);
    const endY = (L.find(l => /^After\s+You\s+Listen/i.test(l.t)) || {}).y0;
    const startY = n === start ? (L.find(l => /Listen again|read the conversation|as you listen/i.test(l.t) && l.y0 > 700) || {y0: 0}).y0 : 0;
    const L2 = L.filter(l => l.y0 > startY + 30 && (endY === undefined || l.y0 < endY - 10) && l.y0 < 3300);
    L2.filter(l => /^[A-Z][A-Za-z.' -]{0,18}:$/.test(l.t.trim()) && l.t.trim().replace(/:$/, '') === l.t.trim().replace(/:$/, '').toUpperCase()).forEach(l => labels.push({ n, ...l }));
    L2.filter(l => !/^[A-Z][A-Za-z.' -]{0,18}:$/.test(l.t.trim())).forEach(l => textLines.push({ n, ...l }));
    if (endY !== undefined) break;
  }
  const lx = labels.length ? Math.min(...labels.map(l => l.x0)) : 0;
  const body = textLines.filter(l => labels.length && l.x0 > lx + 100);
  const turns = [];
  for (const ln of body) {
    const prev = labels.filter(l => l.n < ln.n || (l.n === ln.n && l.y0 <= ln.y0 + 25)).pop();
    if (!prev) continue;
    const sp = prev.t.trim().replace(/:$/, '');
    if (turns.length && turns[turns.length - 1].src === prev) turns[turns.length - 1].text += ' ' + ln.t;
    else turns.push({ speaker: sp, text: ln.t, src: prev });
  }
  console.log('--- p' + start, labels.length, 'labels', turns.length, 'turns');
  turns.forEach(t => console.log('  ', t.speaker + ':', t.text));
}
