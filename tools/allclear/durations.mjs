// Lists every WMA track of the All Clear CDs with its duration -> durations.tsv
import { execFileSync } from 'node:child_process';
import { readdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';
const root = process.argv[2] || 'C:/Dev/ALL CLEAR (listening and speaking)';
const rows = [];
for (const book of ['1', '2', '3']) {
  const ad = readdirSync(join(root, book)).find(d => /Audio/.test(d));
  for (const cd of readdirSync(join(root, book, ad)).sort()) {
    const m = cd.match(/CD(\d)/); if (!m) continue;
    for (const f of readdirSync(join(root, book, ad, cd))) {
      const t = f.match(/^Track (\d+)\.wma$/i); if (!t) continue;
      const out = execFileSync('ffprobe', ['-v', 'error', '-show_entries', 'format=duration', '-of', 'csv=p=0', join(root, book, ad, cd, f)]).toString().trim();
      rows.push([book, +m[1], +t[1], (+out).toFixed(1)].join('\t'));
    }
  }
}
writeFileSync(new URL('./durations.tsv', import.meta.url), 'book\tcd\ttrack\tsec\n' + rows.join('\n') + '\n');
console.log(rows.length, 'tracks');
