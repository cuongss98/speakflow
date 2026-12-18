import { readFileSync } from 'node:fs';
const norm = (s) => s.toLowerCase().replace(/[^a-z' ]+/g, ' ').split(/\s+/).filter(w => w.length > 2);
for (const b of [1, 2, 3]) {
  const S = JSON.parse(readFileSync(`scripts-${b}.json`, 'utf8')), M = JSON.parse(readFileSync(`map-${b}.json`, 'utf8'));
  const asr = new Map(readFileSync(`asr-${b}.tsv`, 'utf8').split('\n').filter(Boolean).map(l => { const [cd, t, ...h] = l.split('\t'); return [`${cd}/${t}`, h.join(' ')]; }));
  for (const m of M.lessons) {
    const res = [];
    for (const [k, key, src] of [['FL', 'fl', S.fl[m.lesson - 1]], ['LC', 'lc', S.lc.find(x => x.lesson === m.lesson)], ['DI', 'dict', S.dict.find(x => x.lesson === m.lesson)]]) {
      const tr = m[key]; if (!src) { res.push(`${k}:noscript${tr ? '(audio ' + tr.cd + '/' + tr.track + ')' : ''}`); continue; }
      if (!tr) { res.push(`${k}:noaudio`); continue; }
      const heard = norm(asr.get(`${tr.cd}/${tr.track}`) || '');
      const set = new Set(norm(src.turns.map(t => t.text).join(' ')));
      const sh = heard.length ? heard.filter(w => set.has(w)).length / heard.length : 0;
      res.push(`${k}:${sh.toFixed(2)}(${src.turns.length}t)`);
    }
    console.log(`book ${b} L${m.lesson}`, res.join('  '));
  }
}
