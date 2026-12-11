#!/usr/bin/env bash
# Encodes the Speak Now 3 audio (Opus 24 kbps mono, loudness -18 LUFS) and video
# (HEVC 540p CRF 28 + AAC 64k mono) into app/src/main/assets/speaknow3/.
# Same settings as Speak Now 2 (see docs/SPEAKNOW2_PLAN.md §2, §2b).
# Usage: FFMPEG=<path to ffmpeg> bash tools/speaknow3/encode-media.sh [projectRoot]
set -u
ROOT="${1:-.}"
FFMPEG="${FFMPEG:-ffmpeg}"
SRC="$ROOT/Speak Now 3/Speak Now 3 - Video & Audio"
OUT="$ROOT/app/src/main/assets/speaknow3"
mkdir -p "$OUT/audio" "$OUT/video"
fail=0
for f in "$SRC"/*/*.mp3; do
  o="$OUT/audio/$(basename "${f%.mp3}").ogg"
  [ -s "$o" ] && continue
  "$FFMPEG" -nostdin -hide_banner -loglevel error -y -i "$f" -ac 1 -af "loudnorm=I=-18:TP=-1.5:LRA=11" -ar 48000 \
    -c:a libopus -b:a 24k -application audio -vbr on -compression_level 10 "$o.part.ogg" \
    && mv "$o.part.ogg" "$o" || { echo "FAIL $f"; fail=1; }
done
echo "audio done"
for f in "$SRC"/*/*.mp4; do
  o="$OUT/video/$(basename "$f")"
  [ -s "$o" ] && continue
  "$FFMPEG" -nostdin -hide_banner -loglevel error -y -i "$f" -map 0:v:0 -map 0:a:0 -c:v libx265 -preset medium -crf 28 \
    -tag:v hvc1 -pix_fmt yuv420p -x265-params log-level=error -c:a aac -b:a 64k -ac 1 -movflags +faststart "$o.part.mp4" \
    && mv "$o.part.mp4" "$o" || { echo "FAIL $f"; fail=1; }
done
echo "video done, fail=$fail"
exit $fail
