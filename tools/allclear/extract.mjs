// Pulls the three scripted listening items of every lesson out of the OCR of an All Clear book:
//   fl   Focused Listening conversation (printed in the lesson, speakers in a left column)
//   lc   "Your Turn: Listening Challenge" script (printed in the Lesson Answer Key)
//   dict Dictation text (Appendix A, "Lesson N, Page P")
// Usage: node tools/allclear/extract.mjs <book 1|2|3>   -> scripts-<book>.json
import { writeFileSync, readdirSync } from 'node:fs';
import { lines } from './lib.mjs';
import { fix } from '../face2face/fix.mjs';

const book = process.argv[2];
const NPAGES = readdirSync(new URL(`./ocr${book}/`, import.meta.url)).filter(f => f.endsWith('.txt')).length;
const LABEL = /^((?:[A-Z][A-Za-z.']*\s?){1,2}|[AB])\s?:\s*(.*)$/;
const fuzzyUpper = (n) => (n.match(/[A-Z]/g) || []).length >= Math.max(2, n.replace(/[^A-Za-z]/g, '').length - 1);
const isLabel = (t) => { const m = LABEL.exec(t.trim()); return m && (m[1].trim() === m[1].trim().toUpperCase() || fuzzyUpper(m[1].trim())) ? m : null; };
const SPECIAL = [[/\bbhe\b/g, 'the'], [/\bT was\b/g, 'I was'], [/, u (?=[A-Z])/g, ', "'], [/\s"$/g, ''], [/\bHull\?/g, 'Huh?'], [/\bnwell\b/g, 'dwell'], [/that share me/g, 'that scare me'], [/Heavy\. H-E L -Y\./g, 'Healy. H-E-A-L-Y.']];
import { known } from '../face2face/fix.mjs';
const rnFix = (t) => t.replace(/[A-Za-z']*rn[A-Za-z']*/g, (w) => { if (known(w.replace(/'/g, ''))) return w; const v = w.replace(/rn/g, 'm'); return known(v.replace(/'/g, '')) || /^I'm$/i.test(v) ? v : w; });
const clean = (s) => { let t = fix(rnFix(s.replace(/[“”]/g, '"').replace(/\s+([.,?!])/g, '$1'))); for (const [re, to] of SPECIAL) t = t.replace(re, to); return t.replace(/\b([A-Za-z]{3,})b\b/g, (m, w) => known(w + 't') && !known(m) ? w + 't' : m); };

/** Reading-order lines of a page (single column), without running heads / folios. */
function flow(n) {
  const L = lines(book, n).filter(l => l.y0 > 120 && l.y0 < 3560).sort((a, b) => a.y0 - b.y0);
  const rows = [];
  for (const l of L) { const r = rows[rows.length - 1]; if (r && l.y0 - r.y <= 28) r.items.push(l); else rows.push({ y: l.y0, items: [l] }); }
  return rows.flatMap(r => r.items.sort((a, b) => a.x0 - b.x0).map(l => l.t.trim()));
}

/** OCR damages some labels ("ANNETrE"): map each speaker to the closest name that occurs at least twice. */
function canon(turns) {
  turns = turns.map(t => ({ ...t }));
  const cnt = new Map(); turns.forEach(t => cnt.set(t.speaker, (cnt.get(t.speaker) || 0) + 1));
  const good = [...cnt].filter(([k, n]) => n >= 2 && k === k.toUpperCase()).map(([k]) => k);
  const lev = (a, b) => { const d = Array.from({ length: a.length + 1 }, (_, i) => [i, ...Array(b.length).fill(0)]); for (let j = 1; j <= b.length; j++) d[0][j] = j; for (let i = 1; i <= a.length; i++) for (let j = 1; j <= b.length; j++) d[i][j] = Math.min(d[i - 1][j] + 1, d[i][j - 1] + 1, d[i - 1][j - 1] + (a[i - 1].toLowerCase() === b[j - 1].toLowerCase() ? 0 : 1)); return d[a.length][b.length]; };
  turns = turns.map(t => { if (good.includes(t.speaker)) return t; const c = good.map(g => [g, lev(t.speaker, g)]).sort((x, y) => x[1] - y[1])[0]; return c && c[1] <= 2 ? { ...t, speaker: c[0] } : t; });
  return turns;
}

function turnsFrom(stream) {
  const turns = [];
  for (const t of stream) {
    const m = isLabel(t);
    if (m) turns.push({ speaker: m[1].trim().replace(/\s+/g, ' '), text: m[2] });
    else if (turns.length) turns[turns.length - 1].text += (turns[turns.length - 1].text ? ' ' : '') + t;
  }
  return turns.map(x => ({ speaker: x.speaker, text: clean(x.text) })).filter(x => x.text.replace(/[^A-Za-z]/g, '').length > 1);
}

// ---- Focused Listening --------------------------------------------------------------------
const flPages = [];
for (let n = 16; n <= NPAGES; n++) {
  if (lines(book, n).some(l => /^(Focused\s+Listening|Before You Listen)/i.test(l.t) && l.y0 < 3560) && (!flPages.length || n - flPages[flPages.length - 1] > 5)) flPages.push(n);
  if (flPages.length === 8) break;
}
const fl = flPages.map(start => {
  const stream = [];
  let started = false, done = false;
  for (let n = start; n < start + 3 && !done; n++) {
    const L = lines(book, n).filter(l => l.y0 > 120 && l.y0 < 3560 && !(l.x0 < 400 && l.t.length < 40 && / = /.test(l.t))).sort((a, b) => a.y0 - b.y0);
    const rows = [];
    for (const l of L) { const r = rows[rows.length - 1]; if (r && l.y0 - r.y <= 28) r.items.push(l); else rows.push({ y: l.y0, items: [l] }); }
    for (const t of rows.flatMap(r => r.items.sort((a, b) => a.x0 - b.x0).map(l => l.t.trim()))) {
      if (!started) { if (/Listen again|read the conversation|(?<!^)as you listen/i.test(t) && !/^As You Listen$/i.test(t)) started = true; continue; }
      if (/^After\s+You\s+Listen/i.test(t)) { done = true; break; }
      if (/^\(.*\)$/.test(t) || /^\d{1,3}$/.test(t)) continue; // stage directions: "(A few hours later)"
      stream.push(t);
    }
  }
  return { page: start, turns: canon(turnsFrom(stream)) };
});

// ---- Appendix A (dictations) and Answer Key (listening challenge) ------------------------------
let appA = 0, key = 0;
for (let n = 170; n <= NPAGES; n++) {
  const L = lines(book, n);
  if (!appA && L.some(l => /Appendix A/i.test(l.t)) && L.some(l => /Dictation/i.test(l.t))) appA = n;
  if (!key && L.some(l => /^Lesson Answer Key includes/i.test(l.t) || /^Lesson$/.test(l.t.trim())) && L.some(l => /Answer Key includes/i.test(l.t))) key = n;
}
const dict = {};
{
  let cur = null;
  const stream = [];
  for (let n = appA; n < appA + 8 && n <= NPAGES; n++) { for (const t of flow(n)) stream.push(t); if (n > appA && /Appendix B/i.test(flow(n).join(' '))) break; }
  for (let i = 0; i < stream.length; i++) {
    let t = stream[i];
    let m = /^Lesson\s+(\d)\s*,?\s*(?:Page\s+(\d+))?/i.exec(t);
    if (m) {
      let page = m[2];
      if (!page && /^Page\s+\d+/i.test(stream[i + 1] || '')) { page = /\d+/.exec(stream[i + 1])[0]; i++; }
      cur = { lesson: +m[1], page: +page, stream: [] };
      dict[m[1]] = cur; continue;
    }
    if (/^Appendix B/i.test(t)) break;
    if (cur && !/^(Appendices|Appendix A|\d{3})$/.test(t)) cur.stream.push(t);
  }
}
const dictOut = Object.values(dict).map(d => {
  const turns = turnsFrom(d.stream);
  if (turns.length >= 2) return { lesson: d.lesson, page: d.page, turns };
  const txt = clean(d.stream.join(' ').replace(/^.*?(Your teacher|Key Words).*?\.\s*/i, ''));
  return { lesson: d.lesson, page: d.page, turns: txt.split(/(?<=[.?!"])\s+(?=[A-Z"])/).map(s => ({ text: s.trim() })).filter(s => s.text) };
});
const lc = {};
{
  const stream = [];
  for (let n = key; n <= NPAGES - 6; n++) for (const t of flow(n)) stream.push(t);
  let lesson = 0, mode = false, cur = null, pending = false;
  for (const t of stream) {
    const lm = /^L[eo]sson\s+([1-8])$/.exec(t);
    if (lm) { lesson = +lm[1]; mode = false; pending = true; continue; }
    if (/^As You Listen$/i.test(t) && lesson) { if (pending) pending = false; else { lesson++; mode = false; } continue; }
    if (/^Review\b/i.test(t) && lesson) { lesson = 0; mode = false; }
    if (!lesson) continue;
    if (/Listening Challenge/i.test(t)) { mode = true; cur = lc[lesson] = lc[lesson] || []; continue; }
    if (mode && /^(Exercises?\b|\d+\.\s+(Mini|Error|Listen|Dictation))/i.test(t)) { mode = false; continue; }
    if (mode && !/^(PART [A-D]|Part [A-D]|Lesson Answer Key|\d{3})$/i.test(t)) cur.push(t);
  }
}
if (process.env.DBG) console.error(JSON.stringify(Object.fromEntries(Object.entries(lc).map(([k,v])=>[k,v.length]))));
const lcOut = Object.entries(lc).map(([lesson, st]) => ({ lesson: +lesson, turns: turnsFrom(st) })).filter(x => x.turns.length >= 3 && !x.turns.some(t => /\b[1-9]\.\s?[a-eA-Z]|\b[1-9]\.\s/.test(t.text) || t.text.length > 450));
writeFileSync(new URL(`./scripts-${book}.json`, import.meta.url), JSON.stringify({ book: +book, flPages, appA, key, fl, lc: lcOut, dict: dictOut }, null, 1));
console.log(`book ${book}: FL ${fl.map(f => f.turns.length).join(',')} | LC ${lcOut.map(x => x.lesson + ':' + x.turns.length).join(',')} | dict ${dictOut.map(x => x.lesson + ':' + x.turns.length).join(',')} (appA p${appA}, key p${key})`);
