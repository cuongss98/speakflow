#!/usr/bin/env bash
# Cuts the conversation of each video unit out of the DVD video ("Collins Workplace English/<N>/video.flv",
# FLV 240p with mono-like AAC) into app/src/main/assets/workplace<N>/audio/V<UU>.ogg, with the same
# settings as encode-audio.sh (Opus 24 kbps mono, -18 LUFS, 48 kHz). Cut points: tools/workplace/video-cuts.tsv.
# The video itself is not shipped (the app has no video player yet and the picture is 240p).
# Usage: FFMPEG=<path to ffmpeg> bash tools/workplace/cut-video-audio.sh [projectRoot]
set -u
ROOT="${1:-.}"
FFMPEG="${FFMPEG:-ffmpeg}"
fail=0
while IFS=$'\t' read -r book unit start end; do
  case "$book" in ''|'#'*) continue ;; esac
  OUT="$ROOT/app/src/main/assets/workplace$book/audio"
  mkdir -p "$OUT"
  o="$OUT/V$(printf %02d "$unit").ogg"
  [ -s "$o" ] && continue
  "$FFMPEG" -nostdin -hide_banner -loglevel error -y -ss "$start" -to "$end" -i "$ROOT/Collins Workplace English/$book/video.flv" \
    -vn -ac 1 -af "loudnorm=I=-18:TP=-1.5:LRA=11" -ar 48000 -c:a libopus -b:a 24k -application audio -vbr on -compression_level 10 "$o.part.ogg" \
    && mv "$o.part.ogg" "$o" || { echo "FAIL $book $unit"; fail=1; }
done < "$ROOT/tools/workplace/video-cuts.tsv"
echo "video audio done, fail=$fail"
exit $fail
