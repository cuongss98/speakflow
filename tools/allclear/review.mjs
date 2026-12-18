import { readFileSync } from 'node:fs';
import { known } from '../face2face/fix.mjs';
for (const b of [1, 2, 3]) {
  const S = JSON.parse(readFileSync(`scripts-${b}.json`, 'utf8'));
  const items = [...S.fl.map((x, i) => ['FL', i + 1, x]), ...S.lc.map(x => ['LC', x.lesson, x]), ...S.dict.map(x => ['DI', x.lesson, x])];
  for (const [k, l, x] of items) {
    const bad = new Set();
    for (const t of x.turns) for (const w of t.text.split(/[^A-Za-z']+/).filter(w => w.length > 1)) { const bare = w.replace(/^'+|'+$/g, ''); if (!known(bare) && !/^[A-Z][a-z]+$/.test(bare) && !/^(I'm|I've|I'll|I'd|OK|Mr|Mrs|Ms|Dr)$/.test(bare)) bad.add(bare); }
    const sp = new Set(x.turns.map(t => t.speaker).filter(Boolean));
    console.log(`b${b} ${k}${l} ${x.turns.length}t spk=${[...sp].join('/')} unknown: ${[...bad].join(' ')}`);
  }
}
