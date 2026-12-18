// Matches the scripts (scripts-<book>.json) to CD tracks using the narrator, who opens each track with
// "<exercise> page N" (asr-<book>.tsv, Windows dictation of the first 45 s). -> map-<book>.json + report.
import { readFileSync, writeFileSync } from 'node:fs';
const book = process.argv[2];
const S = JSON.parse(readFileSync(new URL(`./scripts-${book}.json`, import.meta.url), 'utf8'));
const NUM = { one: 1, two: 2, three: 3, four: 4, five: 5, six: 6, seven: 7, eight: 8, nine: 9, ten: 10, eleven: 11, twelve: 12 };
const rows = readFileSync(new URL(`./asr-${book}.tsv`, import.meta.url), 'utf8').split('\n').filter(Boolean).map(l => {
  const [cd, track, ...h] = l.split('\t'); const heard = h.join(' ');
  const head = heard.slice(0, 90);
  let page = (/\bpa[gi]e?s?\s+(\d{1,3})\b/i.exec(heard) || [])[1];
  if (!page) { const w = /\bpage\s+([a-z]+)\b/i.exec(heard); if (w && NUM[w[1].toLowerCase()]) page = NUM[w[1].toLowerCase()]; }
  const kind = /dictation/i.test(head) ? 'D' : /challenge|your turn|you return|turn listening/i.test(head) ? 'LC' : /exercise|many dialog|missing|choosing|listen and write|idiom/i.test(head) ? 'EX' : /focus|listening|glisten|lesson|less than/i.test(head) ? 'FL' : '?';
  return { cd: +cd, track: +track, page: page ? +page : null, kind, heard };
});
const seq = rows.slice().sort((a, b) => a.cd - b.cd || a.track - b.track);
const idx = (r) => seq.indexOf(r);
const offset = S.flPages[0] - 2;
const out = { book: +book, offset, lessons: [] };
const report = [];
const Ds = seq.filter(r => r.kind === 'D');
for (let i = 0; i < 8; i++) {
  const lesson = i + 1;
  const lo = S.flPages[i] - offset, hi = (S.flPages[i + 1] ?? 999) - offset;
  const inWin = (r) => r && r.page != null && r.page >= lo - 1 && r.page < hi;
  // anchor: the dictation of the lesson (its page falls in the lesson); every lesson has 5 consecutive tracks FL, LC, exercise, exercise, dictation
  let d = Ds.find(r => inWin(r)) ;
  if (!d) { const lc = seq.find(r => r.kind === 'LC' && inWin(r)); if (lc) d = seq[idx(lc) + 3]; }
  let lastD = out.lessons[out.lessons.length - 1]?.dictRow;
  if (!d && lastD) d = seq[idx(lastD) + 5];
  const di = idx(d);
  const T = (j) => seq[j] && { cd: seq[j].cd, track: seq[j].track, page: seq[j].page, kind: seq[j].kind };
  // the five tracks must follow each other on the disc (book 3 CD1 has no tracks 6-9: lesson 2 keeps only its dictation)
  const next = (a, b) => (a.cd === b.cd && b.track === a.track + 1) || (b.cd === a.cd + 1 && b.track === 1);
  const contiguous = (j) => seq.slice(j, di).every((r, k) => next(r, seq[j + k + 1]));
  const fl = contiguous(di - 4) ? T(di - 4) : null, lc = contiguous(di - 3) ? T(di - 3) : null, dt = T(di);
  const ok = (!fl && !lc) || fl && lc && (lc.kind === 'LC' || !lc.page || lc.page >= lo) && (fl.kind !== 'D' && fl.kind !== 'LC');
  out.lessons.push({ lesson, ok, fl, lc, dict: dt, dictRow: d });
  report.push(`L${lesson} pages ${lo}-${hi - 1}: FL ${fl && `CD${fl.cd}/${fl.track} p${fl.page} ${fl.kind}`} | LC ${lc && `CD${lc.cd}/${lc.track} p${lc.page} ${lc.kind}`} | DI ${dt && `CD${dt.cd}/${dt.track} p${dt.page}`} | scriptDictPage ${S.dict.find(x => x.lesson === lesson)?.page} ${ok ? '' : '  <<< CHECK'}`);
}
writeFileSync(new URL(`./map-${book}.json`, import.meta.url), JSON.stringify({ ...out, lessons: out.lessons.map(({ dictRow, ...x }) => x) }, null, 1));
console.log(`book ${book} offset ${offset}\n` + report.join('\n'));
