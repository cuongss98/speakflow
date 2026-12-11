#!/usr/bin/env bash
# Encodes the Speaking Naturally mp3s (cassette transfer, 128k stereo, about -12 LUFS with clipped peaks)
# into app/src/main/assets/speakingnaturally/audio/<id>.ogg with the Speak Now 2 settings:
# Opus 24 kbps mono, loudness -18 LUFS, 48 kHz (docs/SPEAKNOW2_PLAN.md §2). Names come from audio-map.tsv.
# Usage: FFMPEG=<path to ffmpeg> bash tools/speakingnaturally/encode-audio.sh [projectRoot]
set -u
ROOT="${1:-.}"
FFMPEG="${FFMPEG:-ffmpeg}"
SRC="$ROOT/Speaking Naturally/audio"
OUT="$ROOT/app/src/main/assets/speakingnaturally/audio"
MAP="$ROOT/tools/speakingnaturally/audio-map.tsv"
mkdir -p "$OUT"
fail=0
while IFS=$'\t' read -r src id; do
  case "$src" in ''|'#'*) continue ;; esac
  o="$OUT/$id.ogg"
  [ -s "$o" ] && continue
  "$FFMPEG" -nostdin -hide_banner -loglevel error -y -i "$SRC/$src" -ac 1 -af "loudnorm=I=-18:TP=-1.5:LRA=11" -ar 48000 \
    -c:a libopus -b:a 24k -application audio -vbr on -compression_level 10 "$o.part.ogg" \
    && mv "$o.part.ogg" "$o" || { echo "FAIL $src"; fail=1; }
done < "$MAP"
echo "audio done, fail=$fail"
exit $fail
