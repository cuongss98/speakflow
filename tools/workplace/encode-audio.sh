#!/usr/bin/env bash
# Encodes the Collins Workplace English mp3s (studio, 128k "stereo" with equal channels, about -15 LUFS)
# into app/src/main/assets/workplace<N>/audio/T<NN>.ogg with the Speak Now 2 settings:
# Opus 24 kbps mono, loudness -18 LUFS, 48 kHz (docs/SPEAKNOW2_PLAN.md §2).
# The source files are "Collins Workplace English/<N>/audio/<NN>.mp3", NN = the book's "Track NN".
# Usage: FFMPEG=<path to ffmpeg> bash tools/workplace/encode-audio.sh [projectRoot]
set -u
ROOT="${1:-.}"
FFMPEG="${FFMPEG:-ffmpeg}"
fail=0
for n in 1 2; do
  SRC="$ROOT/Collins Workplace English/$n/audio"
  OUT="$ROOT/app/src/main/assets/workplace$n/audio"
  mkdir -p "$OUT"
  for f in "$SRC"/*.mp3; do
    o="$OUT/T$(basename "$f" .mp3).ogg"
    [ -s "$o" ] && continue
    "$FFMPEG" -nostdin -hide_banner -loglevel error -y -i "$f" -ac 1 -af "loudnorm=I=-18:TP=-1.5:LRA=11" -ar 48000 \
      -c:a libopus -b:a 24k -application audio -vbr on -compression_level 10 "$o.part.ogg" \
      && mv "$o.part.ogg" "$o" || { echo "FAIL $f"; fail=1; }
  done
done
echo "audio done, fail=$fail"
exit $fail
