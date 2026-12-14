#!/usr/bin/env node
// Checks that each cut track starts with its script: Windows dictation (dictate.ps1) on the first
// 8 seconds, compared with the first 30 words of the script. Writes tools/face2face/verify-<level>.tsv
// (id, share of heard words found in the script start, heard text). A low share means the cut is off.
// Usage: FFMPEG=<ffmpeg> node tools/face2face/verify-audio.mjs [projectRoot] elem|int|upper
import { readFileSync, writeFileSync, mkdtempSync, rmSync } from "node:fs";
import { join } from "node:path";
import { tmpdir } from "node:os";
import { execFileSync } from "node:child_process";

const [root = ".", level] = process.argv.slice(2);
const asset = { elem: "f2felem", int: "f2fint", upper: "f2fupper" }[level];
const dir = join(root, "app/src/main/assets", asset);
const course = JSON.parse(readFileSync(join(dir, `${asset}.json`), "utf8"));
const tmp = mkdtempSync(join(tmpdir(), "f2f-"));
const norm = (s) => s.toLowerCase().replace(/[^a-z' ]+/g, " ").split(/\s+/).filter((w) => w.length > 1);
const rows = [];
for (const t of course.units.flatMap((u) => u.lessons.flatMap((l) => l.tracks))) {
  const wav = join(tmp, "t.wav");
  execFileSync(process.env.FFMPEG ?? "ffmpeg", ["-nostdin", "-loglevel", "error", "-y", "-i", join(dir, t.audio), "-t", "8", "-ac", "1", "-ar", "16000", wav]);
  const heard = execFileSync("powershell", ["-NoProfile", "-ExecutionPolicy", "Bypass", "-File", join(root, "tools/face2face/dictate.ps1"), "-Wav", wav], { encoding: "utf8" })
    .split("\n").map((l) => l.split("\t")[2] ?? "").join(" ").trim();
  const script = new Set(norm(t.turns.map((x) => x.text).join(" ")).slice(0, 30));
  const h = norm(heard);
  const share = h.length ? h.filter((w) => script.has(w)).length / h.length : 0;
  rows.push([t.id, share.toFixed(2), heard.replace(/\s+/g, " ")].join("\t"));
  process.stdout.write(".");
}
rmSync(tmp, { recursive: true, force: true });
writeFileSync(join(root, "tools/face2face", `verify-${level}.tsv`), rows.join("\n") + "\n");
console.log(`\n${level}: ${rows.filter((r) => +r.split("\t")[1] < 0.25).length} of ${rows.length} tracks below 0.25`);
