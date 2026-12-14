// Cleans the OCR of the face2face scripts. The scans print stress marks over vowels and linking
// marks between words, which Windows OCR reads as digits and accents ("18t" = lot, "c6me" = come,
// "plåyer" = player). A word that is not in vocab.txt (words of the clean texts: the app's other
// courses and the text layers of the Starter and Upper-Intermediate PDFs) is tried with those
// characters swapped back; the first variant found in the list wins.
import { readFileSync, readdirSync } from "node:fs";

const OCR = new Map();
const NAMES = new Map();
const COUNT = new Map(readFileSync(new URL("./vocab.txt", import.meta.url), "utf8").split("\n").filter(Boolean).map((l) => { const [w, n] = l.split("\t"); return [w, +n]; }));
// Plain lowercase words that the OCR of the three books reads the same way three times or more are
// real words too (the clean texts miss many: lawyer, owe, shattered).
for (const d of readdirSync(new URL(".", import.meta.url)).filter((d) => d.startsWith("ocr-"))) {
  const dir = new URL(`./${d}/`, import.meta.url);
  for (const f of readdirSync(dir).filter((f) => f.endsWith(".txt"))) {
    for (const w of readFileSync(new URL(f, dir), "utf8").split(/[^A-Za-z']+/)) {
      if (/^[a-z]{3,}$/.test(w)) OCR.set(w, (OCR.get(w) ?? 0) + 1);
      else if (/^[A-Z][a-z]{2,}$/.test(w)) NAMES.set(w, (NAMES.get(w) ?? 0) + 1);
    }
  }
}
for (const [w, n] of OCR) if (n >= 3 && !COUNT.has(w)) COUNT.set(w, 1);
const STEM = [[/ies$/, "y"], [/ied$/, "y"], [/ing$/, ""], [/ing$/, "e"], [/ed$/, ""], [/ed$/, "e"], [/d$/, ""], [/es$/, ""], [/s$/, ""], [/ly$/, ""], [/er$/, ""], [/est$/, ""]];
const VOCAB = { has: (w) => COUNT.has(w) || STEM.some(([re, to]) => re.test(w) && COUNT.has(w.replace(re, to))) };
const SWAP = { "6": ["o"], "8": ["o"], "0": ["o"], "1": ["l", "i"], "5": ["s"], "å": ["a"], "ä": ["a"], "à": ["a"], "á": ["a"],
  "é": ["e", "o"], "è": ["e"], "ë": ["e"], "ö": ["o"], "ó": ["o"], "ò": ["o"], "ô": ["o"], "ü": ["u"], "ú": ["u"], "ù": ["u"],
  "í": ["i"], "ì": ["i"], "ï": ["i"], "î": ["i"], "ç": ["c"], "t": ["t", "o"], "c": ["c", "e"], "rn": ["m"] };
const ODD = /[0-9åäàáéèëöóòôüúùíìïîç]/;

export const known = (w) => VOCAB.has(w.toLowerCase().replace(/'s$/, ""));

function variants(w) {
  let out = [""];
  for (let i = 0; i < w.length; i++) {
    const ch = w[i];
    const lower = ch.toLowerCase();
    const opts = SWAP[lower] && (ODD.test(lower) || /[tc]/.test(lower)) ? SWAP[lower] : [lower];
    const next = [];
    for (const o of out) for (const s of (ODD.test(lower) ? opts : [lower, ...(SWAP[lower] ?? []).filter((x) => x !== lower)])) next.push(o + s);
    out = next.slice(0, 256);
  }
  return out;
}

/** The most frequent known word one letter away (only for longer words, where that is safe). */
function oneLetter(w) {
  const low = w.toLowerCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "");
  if (low.length < 5 || !/^[a-z0-9']+$/.test(low)) return undefined;
  let best;
  for (let i = 0; i < low.length; i++) for (const ch of "abcdefghijklmnopqrstuvwxyz") {
    const v = low.slice(0, i) + ch + low.slice(i + 1);
    const n = COUNT.get(v) ?? 0;
    if (v !== low && n >= 5 && (!best || n > best.n)) best = { v, n };
  }
  return best?.v;
}

function fixWord(w) {
  if (!/[A-Za-z]/.test(w) || known(w)) return w;
  if (/^\d+(st|nd|rd|th|s)?$/.test(w)) return w;
  const cand = variants(w).find((v) => VOCAB.has(v)) ?? oneLetter(w);
  if (!cand) return w.normalize("NFD").replace(/[̀-ͯ]/g, "");
  if (w[0] === w[0].toUpperCase() && /[A-Z]/.test(w[0]) || /^[0-9]/.test(w) && /^[A-Z]/.test(w.slice(1))) return cand[0].toUpperCase() + cand.slice(1);
  return cand;
}

/**
 * Linking marks (the curve the book prints between "an‿apple") come out of the OCR as "Uw", "UjC",
 * "[w", "Jj", "%", "_" or "w" glued to the next word, and "n't" with its apostrophe as "rft"/"tft".
 */
function unlink(text) {
  return text
    // Only inside a word that is not a word as it stands ("todayUj", "professorUr"), and only when
    // the pieces left are words: "your", "course" and "turn" must keep their "ur".
    .replace(/[A-Za-z]+(?:\s[UJjr][wjrL][LCcl]?)?/g, (w) => {
      if (known(w) || !/[A-Z]|uw|uj|jj|ur|rL/.test(w.slice(1))) return w;
      const parts = w.replace(/(?<=[a-z,.])\s?(?:U[wjr]|uw|uj|Jj|jj|rL|Ur|ur|JrL|Jr)[LCcl]?(?=[A-Za-z]|$)/g, " ").trim().split(/\s+/);
      return parts.length > 1 || parts[0] !== w ? (parts.every((p) => !p || known(p)) ? parts.join(" ") : w) : w;
    })
    .replace(/(?<=[a-z,.])\s(?:U[wjr]|uw|uj|Jj|jj|rL|Ur|JrL|Jr)[LCcl]?(?=\s|$)/g, "")
    .replace(/\s\[[wjrl]?\s?/g, " ")
    .replace(/(?<=[a-z])[_%‿~](?=[a-z])/g, " ")
    .replace(/(?<=[a-z])[_%‿~]/g, "")
    .replace(/\b([A-Za-z]+?)(?:rft|tft|nft|nh)\b/g, (m, w) => (known(w + "n't") ? w + "n't" : m))
    .replace(/\b([A-Za-z]+)wof\b/g, "$1 of")
    .replace(/ {2,}/g, " ");
}

export function fix(text) {
  return unlink(text)
    .replace(/[•·‧]/g, "")
    .replace(/\b0K\b/g, "OK")
    .replace(/(^|\s)\/([a-z]+)\/(?=\s)/g, "$1") // linking marks read as "/on/"
    .replace(/([A-Za-z])\/(?=\s|$)/g, "$1")
    .replace(/[A-Za-z0-9åäàáéèëöóòôüúùíìïîç']+/g, (w) => {
      const m = /^(.*?)('s|'re|'ve|'ll|'m|'d|n't)?$/i.exec(w);
      if (m[2] && known(w)) return w;
      return m[2] ? fixWord(m[1]) + m[2] : fixWord(w);
    })
    .replace(/\s+/g, " ").trim();
}

/** Sentences of a drill, which the book separates with a bar (OCR "I" or "|"). */
export function splitDrill(text) {
  return text.split(/(?<=[.?!])\s+[I|l]\s+(?=[A-Z])/).map((s) => s.trim()).filter(Boolean);
}

/** True when every word of the line is a known word or a name the books print often (strict check). */
export function clean(line) {
  return line.split(/[^A-Za-z']+/).filter((w) => w.replace(/'/g, "").length > 1).every((w) => {
    const bare = w.replace(/^'+|'+$/g, "");
    return known(bare) || /^(I'm|I've|I'll|I'd|OK)$/.test(bare) || (/^[A-Z][a-z]+$/.test(bare) && (NAMES.get(bare) ?? 0) >= 5);
  });
}
