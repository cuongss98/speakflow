#!/usr/bin/env node
// Builds assets/allclear<N>/allclear<N>.json and audio/*.ogg from scripts-<N>.json + map-<N>.json.
// Audio: Opus 24 kbps mono, -18 LUFS, 48 kHz (same settings as the other courses, docs/SPEAKNOW2_PLAN.md §2).
// Usage: FFMPEG=ffmpeg node tools/allclear/build-content.mjs [projectRoot] [book ...]
import { readFileSync, writeFileSync, mkdirSync, existsSync, statSync, readdirSync } from 'node:fs';
import { join } from 'node:path';
import { execFileSync } from 'node:child_process';

const root = process.argv[2] || '.';
const books = process.argv.slice(3).map(Number).filter(Boolean);
const SRC = process.env.ALLCLEAR_SRC || 'C:/Dev/ALL CLEAR (listening and speaking)';
const FFMPEG = process.env.FFMPEG || 'ffmpeg';
const TITLES = {
  1: ["What's Wrong?", "Who's This?", "Let's Go Away for the Weekend!", "Wake Up!", "Are You Ready to Order?", "My Leg Is Killing Me!", "Shopping for Jeans", "Who's Cooking Tonight?"],
  2: ["Getting Cold Feet", "Pulling an All-Nighter", "Are We Couch Potatoes?", "A Really Big Blackout", "Workaholic Mom", "Guess Who?", "Don't Throw It Away—Recycle!", "Time to Say Good-Bye"],
  3: ["At a Party—Taking the Initiative", "Kids' Behavior in Public—The Bottom Line", "In Class—Bored to Death or on the Edge of Your Seat?", "On the Streets—Living from Hand to Mouth",
    "Winning the Lottery—He's Got It Made", "Stuck in an Elevator—Cooped Up and Sitting Tight", "Violence in the Media—A Bone of Contention", "Changing Time Zones—A Bad Case of Jet Lag"]
};
const KIND = {
  fl: { id: 'FL', part: 'Focused Listening', activity: 'conversation', hint: 'Đóng sách và nghe hội thoại; nghe lại lần nữa và đọc theo lời thoại.' },
  lc: { id: 'LC', part: 'Listening Challenge', activity: 'conversation', hint: 'Nghe đoạn hội thoại ngắn rồi đối chiếu với lời thoại.' },
  dict: { id: 'DI', part: 'Dictation', activity: 'listening', hint: 'Bài chính tả: nghe ba lần (nghe, viết, kiểm tra) rồi đối chiếu văn bản.' }
};
const pretty = (s) => s ? s.toLowerCase().replace(/(^|[ .])([a-z])/g, (m, a, b) => a + b.toUpperCase()).replace(/^([AB])$/i, (m) => m.toUpperCase()) : undefined;
const wma = (book, cd, track) => {
  const ad = readdirSync(join(SRC, String(book))).find((d) => /Audio/.test(d));
  const cdDir = readdirSync(join(SRC, String(book), ad)).find((d) => new RegExp(`CD\\s?${cd}$`).test(d));
  return join(SRC, String(book), ad, cdDir, `Track ${track}.wma`);
};
const here = new URL('.', import.meta.url).pathname.replace(/^\/([A-Za-z]:)/, '$1');
const report = [];
for (const book of books.length ? books : [1, 2, 3]) {
  const S = JSON.parse(readFileSync(join(here, `scripts-${book}.json`), 'utf8'));
  const M = JSON.parse(readFileSync(join(here, `map-${book}.json`), 'utf8'));
  const dir = join(root, 'app/src/main/assets', `allclear${book}`);
  mkdirSync(join(dir, 'audio'), { recursive: true });
  const units = [];
  for (let i = 0; i < 8; i++) {
    const lesson = i + 1, m = M.lessons[i];
    const items = [['fl', S.fl[i]], ['lc', S.lc.find((x) => x.lesson === lesson)], ['dict', S.dict.find((x) => x.lesson === lesson)]];
    const tracks = [];
    for (const [k, src] of items) {
      const tr = m[k];
      if (!src || !tr || src.turns.length < (k === 'dict' ? 3 : 3)) { report.push(`b${book} L${lesson} ${k}: skipped (${!src ? 'no script' : !tr ? 'no audio' : 'short'})`); continue; }
      const id = `L${lesson}.${KIND[k].id}`;
      const rel = `audio/L${lesson}_${KIND[k].id}.ogg`, out = join(dir, rel);
      if (!existsSync(out) || statSync(out).size < 1000) {
        execFileSync(FFMPEG, ['-nostdin', '-hide_banner', '-loglevel', 'error', '-y', '-i', wma(book, tr.cd, tr.track), '-ac', '1', '-af', 'loudnorm=I=-18:TP=-1.5:LRA=11', '-ar', '48000',
          '-c:a', 'libopus', '-b:a', '24k', '-application', 'audio', '-vbr', 'on', '-compression_level', '10', out + '.part.ogg']);
        execFileSync('node', ['-e', `require('fs').renameSync(${JSON.stringify(out + '.part.ogg')}, ${JSON.stringify(out)})`]);
      }
      const dur = Math.round(parseFloat(execFileSync('ffprobe', ['-v', 'error', '-show_entries', 'format=duration', '-of', 'csv=p=0', out]).toString()) * 1000);
      const turns = src.turns.map((t) => ({ ...(t.speaker ? { speaker: pretty(t.speaker) } : {}), text: t.text }));
      const speakers = [...new Set(turns.map((t) => t.speaker).filter(Boolean))];
      if (KIND[k].activity === 'conversation' && speakers.length < 2) { report.push(`b${book} L${lesson} ${k}: only ${speakers.length} speaker`); }
      const page = k === 'dict' ? src.page : tr.page ?? (k === 'fl' ? S.flPages[i] - M.offset : undefined);
      tracks.push({
        id, cd: tr.cd, track: tr.track, unit: lesson, lesson, page: page ?? 0, activity: KIND[k].activity, part: KIND[k].part,
        instruction: KIND[k].hint, audio: rel, durationMs: dur, turns, speakers
      });
    }
    units.push({ unit: lesson, topic: TITLES[book][i], lessons: [{ lesson, title: `Lesson ${lesson}: ${TITLES[book][i]}`, tracks }] });
  }
  writeFileSync(join(dir, `allclear${book}.json`), JSON.stringify({ schema: 1, title: `All Clear ${book}`, units }, null, 1));
  const n = units.reduce((a, u) => a + u.lessons[0].tracks.length, 0);
  report.push(`book ${book}: ${n} tracks, ${(units.flatMap((u) => u.lessons[0].tracks).reduce((a, t) => a + t.durationMs, 0) / 60000).toFixed(1)} min`);
}
console.log(report.join('\n'));
