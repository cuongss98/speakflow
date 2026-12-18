// Windows dictation of the first 45 s of every CD track -> asr-<book>.tsv (cd, track, heard). Used to match scripts to tracks.
import { execFileSync } from 'node:child_process';
import { mkdtempSync, rmSync, readdirSync, writeFileSync, appendFileSync } from 'node:fs';
import { join } from 'node:path';
import { tmpdir } from 'node:os';
const book = process.argv[2];
const root = process.argv[3] || 'C:/Dev/ALL CLEAR (listening and speaking)';
const dictate = new URL('../face2face/dictate.ps1', import.meta.url).pathname.replace(/^\/([A-Za-z]:)/, '$1');
const tmp = mkdtempSync(join(tmpdir(), 'ac-'));
const out = new URL(`./asr-${book}.tsv`, import.meta.url);
writeFileSync(out, '');
const ad = readdirSync(join(root, book)).find(d => /Audio/.test(d));
for (const cd of readdirSync(join(root, book, ad)).sort()) {
  const cdn = +(cd.match(/CD(\d)/) || [])[1]; if (!cdn) continue;
  const files = readdirSync(join(root, book, ad, cd)).filter(f => /^Track \d+\.wma$/i.test(f)).map(f => +f.match(/\d+/)[0]).sort((a, b) => a - b);
  for (const n of files) {
    const wav = join(tmp, 't.wav');
    execFileSync('ffmpeg', ['-nostdin', '-loglevel', 'error', '-y', '-i', join(root, book, ad, cd, `Track ${n}.wma`), '-t', '45', '-ac', '1', '-ar', '16000', wav]);
    let heard = '';
    try { heard = execFileSync('powershell', ['-NoProfile', '-ExecutionPolicy', 'Bypass', '-File', dictate, '-Wav', wav], { encoding: 'utf8' }).split('\n').map(l => l.split('\t')[2] ?? '').join(' ').replace(/\s+/g, ' ').trim(); } catch (e) {}
    appendFileSync(out, [cdn, n, heard].join('\t') + '\n');
  }
}
rmSync(tmp, { recursive: true, force: true });
console.log('done', book);
