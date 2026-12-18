# Speak Now 2 → SpeakFlow: nén audio & lộ trình module

Nguồn: thư mục `Speak Now 2/` (đã xóa vào Thùng rác ngày 2026-12-11 sau khi dựng xong dữ liệu; app không dùng thư mục này). Muốn chạy lại script dựng nội dung thì phải khôi phục hoặc chép lại thư mục này vào gốc project.

## 1. Hiện trạng dữ liệu nguồn

| Nguồn | Số liệu đo được | Dùng được cho app? |
|---|---|---|
| `Video & Audio/*.mp3` | 84 file, MP3 128 kbps, tổng **98,3 phút / 90,6 MB** | Có – lõi của module |
| `Video & Audio/*.mp4` | 8 video (mỗi video 4 bài), tổng **221 MB** | Tùy chọn, không đưa vào APK |
| `Class Audio Script.docx` | 1.082 dòng, **84 mục `[CD n Track m]`** khớp 1-1 với 84 mp3 | **Rất tốt**: chữ sạch, có tên người nói, số trang, loại hoạt động |
| `iTools/.../document/SN2_Vocab_L*.pdf` (32) | PDF có lớp chữ thật, từ vựng + bài tập | Có |
| `iTools/.../SN2_RW_L*.pdf` (32), `SN2_Grammar_W*.pdf` (8), `SN2_VIDEO_*.pdf` (8) | PDF chữ thật | Có (Reading & Writing, ngữ pháp) |
| `Student_s book/*.pdf`, `Workbook.pdf`, `Teacher_s book.pdf` | **Ảnh quét**, lớp OCR có sẵn rất lỗi ("Hes I nan") | Không dùng trực tiếp (xem 5) |
| `iTools` còn lại (`.swf`, `.exe`, `.dll`, ~4.000 xml) | Bài tương tác Flash, trình chạy Windows | Không dùng |

Cấu trúc nội dung rút ra từ audio script:
- 32 bài (Lesson 1 “Where are you from?” … Lesson 32 “Then what happened?”), 8 unit × 4 bài.
- Loại track: Conversation 46, Pronunciation 18, Listening 15.
- Quy ước tên: `SN2_SB_CD1_T02.mp3` = `[CD1 Track 2]` trong script → ghép tự động được, không cần gán tay.
- Đoạn hội thoại có tên người nói (`Nicole:`, `Brian:`) → tách lượt (turn) được bằng script.

## 2. Nén audio (đã đo thật bằng ffmpeg 9.0.2)

Nguồn: MP3 44,1 kHz **stereo nhưng thực chất là mono** (chênh lệch L−R −49 dB so với tín hiệu −25 dB), nên chuyển mono không mất gì.

Nén thử Unit 1 (10 track, 10,1 MB gốc):

| Phương án | Unit 1 | Toàn bộ 84 track | So với gốc |
|---|---|---|---|
| Gốc MP3 128 kbps stereo | 10,10 MB | 90,6 MB | 100% |
| Opus mono 16 kbps | 1,25 MB | ~11 MB (ước) | ~12% |
| **Opus mono 24 kbps (đã chọn)** | **1,83 MB** | **17,3 MB (đo thật)** | **~19%** |
| Opus mono 32 kbps | 2,43 MB | ~22 MB (ước) | ~24% |

Kiểm tra băng tần cao (vùng âm gió s, f, th, sh – quan trọng khi học phát âm): ở 16/24/32 kbps vẫn còn năng lượng tới 16 kHz, không bị cắt dải. Chế độ `-application voip` và `audio` cho dung lượng gần như nhau; chọn `audio` để giữ âm sắc tự nhiên. Đây là phép đo gián tiếp, **vẫn cần nghe thử** (file mẫu 16/24/32 kbps trong scratchpad).

Lệnh đã dùng:
```
ffmpeg -i in.mp3 -ac 1 -af "loudnorm=I=-18:TP=-1.5:LRA=11" -ar 48000 \
       -c:a libopus -b:a 24k -application audio -vbr on -compression_level 10 out.ogg
```
- Android phát Opus trong Ogg từ API 21 (`MediaPlayer`/Media3); app `minSdk 28` nên an toàn. Dùng đuôi `.ogg`.
- Loudnorm −18 LUFS để các track to đều nhau.
- Giữ **1 file/track** + mốc thời gian từng lượt trong JSON.
- Phát chậm 0,75× bằng `PlaybackParams` (không đổi cao độ), không cần bản chậm riêng.

## 2b. Nén video

Nguồn: 8 video phim hội thoại người thật (cảnh tĩnh, ít chuyển động), H.264 960×540 23,976 fps ~1,3 Mbps + AAC stereo 112 kbps, tổng ~21,8 phút / 221 MB.

Nén thử Unit 1 (157 s, 27,9 MB gốc), SSIM so với gốc (1,0 = giống hệt):

| Phương án | Dung lượng | % gốc | SSIM |
|---|---|---|---|
| H.264 540p CRF 26 | 10,0 MB | 36% | 0,985 |
| H.264 360p CRF 26 | 5,6 MB | 20% | 0,966 |
| **HEVC 540p CRF 28 (đã chọn)** | **6,6 MB** | **24%** | **0,982** |
| HEVC 360p CRF 28 | 4,2 MB | 15% | 0,963 |

Audio trong video: AAC mono 64 kbps (giữ AAC vì Opus trong MP4 trên Android cũ kém chắc chắn hơn). HEVC giải mã được trên Android 5.0+ (có bộ giải mã phần mềm), máy thật hầu hết có giải mã phần cứng. Nếu gặp máy không phát được HEVC thì dùng H.264 360p (~44 MB tổng).

Kết quả nén toàn bộ: xem mục 7.

## 2c. Phân phối

- Audio ~17 MB: đặt trong `assets/` được.
- Video ~50 MB: nên là **gói tải thêm tùy chọn** (giống gói model hiện có trong `ModelManagerRepository`) hoặc Play Asset Delivery, không nhét vào APK (APK đã nặng thêm ~60 MB do Sherpa).

## 3. Pipeline xử lý nội dung (đã có script, chạy trên máy dev)

Script: `tools/speaknow2/build-content.mjs` (Node, không cần thư viện ngoài; cần `pdftotext`, tùy chọn `FFPROBE`).

```
node tools/speaknow2/build-content.mjs .
```

Đầu ra nằm thẳng trong app, `app/src/main/assets/speaknow2/` (được theo dõi trong git; chỉ `Speak Now 2/` bị `.gitignore`):
- `audio/*.ogg` – 84 track Opus 24 kbps.
- `video/*.mp4` – 8 video HEVC 540p.
- `speaknow2.json` – nội dung bài học: unit → lesson → track.

Báo cáo kiểm tay: `tools/speaknow2/review.md` (thống kê + cảnh báo).

Script làm gì:
1. Đọc thẳng `Class Audio Script.docx` (tự giải zip), tách theo `[CD n Track m]` → bài, trang, loại hoạt động, phần (A/C/A and B), câu lệnh, lượt thoại (người nói + câu; bài nghe được đánh số `item`).
2. Track phát âm → nhóm theo tiêu đề (“of + vowel sound”, “First syllable”…) và danh sách cụm từ.
3. Track Conversation C (“Write the two extra sentences”) → tự so với Conversation A để tìm **2 câu thêm** làm đáp án.
4. `SN2_Vocab_L*.pdf` → toàn văn + **126 câu thoại ngắn** (A:/B:/Mother:...) dùng làm bài luyện nói câu ngắn (hợp với chấm điểm hơn hội thoại dài).
5. `SN2_RW_L*.pdf`, `SN2_Grammar_W*.pdf`, `SN2_VIDEO_L*.pdf` → toàn văn.
6. `SN2_WKS_AK.pdf` (đáp án) → chủ đề unit (Friends & Family, Restaurants, Health, Jobs, Free Time, Travel, Style & Fashion, Opinions), đáp án từ vựng, đọc-viết và **đáp án video cloze** (điền từ khi xem video).
7. Kiểm tra khớp script ↔ file mp3, đọc thời lượng, ghi cảnh báo.

Việc còn lại của pipeline: mốc thời gian từng lượt (chạy Whisper/Sherpa hoặc `silencedetect` rồi căn với script).

## 4. Module trong app (tận dụng cái đã có)

Mô hình dữ liệu mới: `SnLesson(id, unit, title)`, `SnTrack(id, lessonId, page, type, instruction, audioFile)`, `SnTurn(speaker, text, startMs, endMs)`.

| Tính năng | Dựa trên | Tái dùng |
|---|---|---|
| **Nghe & bắt chước (shadowing)**: phát từng lượt, lặp A–B, tốc độ 0,75/1,0, ẩn/hiện chữ | Track Conversation (46) | Trình phát âm thanh của `AudioRecorderPlayer` |
| **Đóng vai hội thoại**: người học đóng một nhân vật, app phát đúng lượt của nhân vật kia bằng audio gốc, chấm lượt của người học | Track Conversation | `OfflineSpeechEngine` + `PronunciationAnalyzer` |
| **Luyện phát âm theo bài**: nghe mẫu, đọc lại, chấm từng từ | Track Pronunciation (18) | `PhonemeDictionary` (IPA, mẹo lỗi tiếng Việt) |
| **Nghe hiểu**: nghe rồi trả lời câu hỏi | Track Listening (15) | Câu hỏi lấy từ phần instruction; đáp án cần kiểm tay (script không có đáp án) |
| **Câu thoại ngắn (luyện nói nhanh)** | 126 câu từ `SN2_Vocab_L*.pdf` | Chấm bằng `PronunciationAnalyzer`; câu ngắn nên STT ổn định hơn |
| **Từ vựng bài học** | `SN2_Vocab_L*.pdf` + đáp án | Ngân hàng từ phát âm hiện có |
| **Xem video & điền từ** | 8 video + `SN2_VIDEO_L*` + đáp án cloze | Trình phát video (Media3/`VideoView`), sau đó luyện nói lại các câu trong video |
| **Đọc – viết / ngữ pháp** | `SN2_RW_L*`, `SN2_Grammar_*` + đáp án T/F | Giai đoạn sau |
| **Ôn tập, tiến độ** | – | `ProgressRepository` (streak, mastery), gắn theo bài |

Với AI roleplay offline hiện có: dùng nội dung hội thoại gốc làm “kịch bản” để model đóng vai người còn lại, bài nào chưa hợp thì quay về audio gốc.

## 5. Lộ trình đề xuất

| Giai đoạn | Việc | Kết quả kiểm chứng |
|---|---|---|
| 0 – Chuẩn bị ✅ | Cài ffmpeg, `.gitignore`, nén thử Unit 1 | Chọn Opus 24 kbps (chờ nghe thử xác nhận) |
| 1 – Pipeline ✅ (trừ mốc thời gian) | Script docx/PDF → JSON, nén toàn bộ audio + video | 84/84 track khớp audio; còn mốc thời gian từng lượt |
| 2 – Dữ liệu & màn hình bài học ✅ (chưa build) | Repository, danh sách Unit/Lesson/Track, nghe audio gốc | Duyệt được 32 bài |
| 3 – Nghe & bắt chước | Phát theo lượt, lặp, đổi tốc độ | Dùng được với Unit 1 |
| 4 – Đóng vai & chấm | Nối STT + chấm điểm, tiến độ theo bài | Hoàn thành 1 bài end-to-end |
| 5 – Phát âm, từ vựng, nghe hiểu | 3 module còn lại | Đủ 8 unit |
| 6 – Hoàn thiện | Gói asset, test, tối ưu bộ nhớ | Build release, thử trên máy thật |

Làm Unit 1 end-to-end trước (giai đoạn 0–4) để kiểm chứng chất lượng nén và chất lượng chấm, rồi mới nhân ra 7 unit còn lại.

## 6. Rủi ro và lưu ý

- **Bản quyền**: nội dung thuộc Oxford University Press. Dùng cá nhân/local thì ổn; không đưa lên git công khai, không phát hành app kèm nội dung này. Thư mục hiện đang là *chưa theo dõi* trong git và nặng ~800 MB – dễ bị `git add .` nhầm.
- **PDF quét**: sách học viên, workbook, teacher's book chỉ là ảnh. Muốn dùng phải OCR lại bằng công cụ tốt; đáp án bài nghe nằm trong teacher's book nên hiện chưa có nguồn sạch.
- **Mốc thời gian lượt nói** cần căn tự động rồi kiểm tay; nếu lệch thì phải chỉnh JSON.
- **Chưa xác minh**: chưa nghe thử chất lượng nén, chưa thử phát Opus/HEVC trên máy Android thật, chưa build app.

## 7. Kết quả build (2026-12-11)

| Hạng mục | Kết quả |
|---|---|
| Audio | 84 file `.ogg`, **17,3 MB** (gốc 90,6 MB → 19%), tổng 99,2 phút |
| Video | 8 file HEVC 540p, **61,8 MB** (gốc 221 MB → 28%) |
| `speaknow2.json` | 360 KB: 8 unit, 32 bài, 84 track (48 hội thoại, 20 phát âm, 16 nghe), 673 lượt thoại, 124 câu thoại ngắn, 8 video với đáp án cloze (U1–U7: 15 chỗ trống, U8: 13) |
| Cảnh báo cần kiểm tay | 5 – lỗi trong chính file script gốc: CD1_T09 thiếu câu đầu của Luke/Ellen, CD2_T10 Lisa nói 2 lượt liền, CD1_T40 một đoạn không đánh số, CD1_T10/T15 tìm ra 3 câu thêm thay vì 2 |

Tổng nội dung offline: **~79 MB** (audio 17 MB bắt buộc + video 62 MB tùy chọn).

## 8. Giai đoạn 2 – đã làm (2026-12-11, chưa build/chạy thử)

| File | Nội dung |
|---|---|
| `data/model/SpeakNowModels.kt` | Model `SnCourse/SnUnit/SnLesson/SnTrack/SnLine/...` khớp `speaknow2.json` (kotlinx.serialization, bỏ qua trường lạ) |
| `data/repository/SpeakNowRepository.kt` | Đọc JSON từ assets một lần (IO thread, có cache, kiểm tra `schema`), mở audio/video bằng `openFd` |
| `engine/AssetAudioPlayer.kt` | `MediaPlayer` phát 1 track, đổi tốc độ 0,75×/1,0× giữ cao độ |
| `ui/viewmodel/SpeakNowViewModel.kt` | Trạng thái tải dữ liệu + phát audio |
| `ui/screens/SpeakNowScreens.kt` | Danh sách 8 unit × 4 bài; màn hình bài: từng track (loại, trang, thời lượng, câu lệnh, nút nghe), ẩn/hiện lời thoại, nhóm phát âm, đáp án “2 câu thêm”, câu thoại ngắn, worksheet đọc-viết + đáp án |
| `MainActivity.kt` | Tab mới “Speak Now”, route `speaknow/lesson/{lesson}` |
| `test/SpeakNowContentTest.kt` | Kiểm tra dữ liệu thật: 8 unit, 32 bài, 84 track có file audio + thời lượng, 8 video có đáp án cloze, chặn schema lạ |

Chưa có trong giai đoạn 2: phát video (giai đoạn 5), phát theo từng lượt và lặp A–B (cần mốc thời gian, giai đoạn 3), chấm điểm (giai đoạn 4).

## 9. Speak Now 3 (2026-12-11, chưa build/chạy thử)

Khóa thứ hai, cùng định dạng JSON (`schema: 1`) và cùng màn hình với Speak Now 2. Nguồn: thư mục `Speak Now 3/` (380 MB, bị `.gitignore`) – đã chuyển vào Thùng rác (2026-12-11); app không dùng nó, chỉ cần khôi phục khi muốn chạy lại các script dưới đây.

**Nguồn khác SN2 thế nào**

| Nguồn | Dùng? | Ghi chú |
|---|---|---|
| `Class Audio Script.doc` (Word 97) | Có | Chuyển sang .docx bằng Word (COM) rồi đọc như SN2 |
| 88 mp3 + 8 mp4 | Có | Giống SN2: stereo thực chất mono (L−R −91 dB), video 960×540 ~1,3 Mbps |
| `Video Scripts.docx` | Có | Lời thoại 8 video, 259 dòng – SN2 không có |
| `Grammar Presentations/*.ppt` (13 file) | Có | Trích chữ bằng PowerPoint (COM), bỏ dòng lặp do hiệu ứng slide; "Unit 1 to 4" trong tên file = bài 1–4 = Unit 1 |
| Workbook, Teacher's book, Student's book (PDF) | Không | Bản scan, lớp OCR hỏng nặng; chỉ đọc tay mục lục để lấy 8 chủ đề unit. Không có worksheet từ vựng/đọc-viết/cloze như SN2 |

**Các bước dựng lại** (từ thư mục `speakflow-master`):

```powershell
powershell -ExecutionPolicy Bypass -File tools/speaknow3/extract-office.ps1 .
```
```bash
FFMPEG=<ffmpeg.exe> bash tools/speaknow3/encode-media.sh .
FFPROBE=<ffprobe.exe> node tools/speaknow3/build-content.mjs .
```

`encode-media.sh` dùng đúng thông số SN2 (Opus 24 kbps mono −18 LUFS; HEVC 540p CRF 28 + AAC 64k mono), ghi ra file `.part` rồi mới đổi tên nên không để lại file dở. Lưu ý: lần chạy thứ hai của `extract-office.ps1` trên máy này bị Word treo im lặng (không thấy hộp thoại); lần đầu chạy bình thường. Nếu treo: tắt WINWORD rồi chạy lại.

**Kết quả**

| Hạng mục | Kết quả |
|---|---|
| Audio | 88 file `.ogg`, **19,1 MB** (gốc 103,6 MB → 18%), độ lớn −18,4 LUFS, thời lượng khớp gốc |
| Video | 8 file HEVC 540p, **56,2 MB** (gốc 220 MB → 26%), SSIM U1 = 0,985 |
| `speaknow3.json` | 209 KB: 8 unit (People, Vacation, Errands, Stories, Friends, Business, Culture, Future), 32 bài, 88 track (48 hội thoại, 22 phát âm, 18 nghe), 722 lượt thoại, 16 hội thoại C với đáp án 3 câu thêm, 8 lời thoại video, 13 bài ngữ pháp |
| Lỗi trong script gốc đã sửa tự động (ghi ở `tools/speaknow3/review.md`) | `[CD1 Track 38]` ghi 2 lần → lần 2 là Track 40 (đã đối chiếu thời lượng: 73 s, khớp hội thoại C); CD2_T34 thiếu "Page N"; 3 dòng "Brandon …" thiếu dấu hai chấm; số bài dính cuối dòng ("dog food23"); tên bài 27 thiếu "What" |

Script tìm "câu thêm" theo từng lượt thoại (không theo cả bài), vì một câu như "I'm not sure." có thể mới ở lượt này nhưng đã có ở lượt khác.

**App**

| File | Thay đổi |
|---|---|
| `SpeakNowModels.kt` | `enum SnBook` (SN2, SN3: thư mục assets + tên JSON); `SnVideo.script` (lời thoại video) |
| `SpeakNowRepository.kt` | Cache theo từng khóa; `course(book)`, `openMedia(book, path)` |
| `SpeakNowViewModel.kt` | Chọn khóa (`selectBook`), id phát audio có tiền tố khóa (CD1_T02 có ở cả hai khóa) |
| `SpeakNowScreens.kt` | Chip chọn Speak Now 2 / 3; số "câu thêm" lấy theo dữ liệu (SN2: 2, SN3: 3); mục "Tài liệu Unit" dưới mỗi bài: lời thoại video, worksheet cloze (SN2), ngữ pháp |
| `MainActivity.kt` | Route `speaknow/{book}/lesson/{lesson}` |
| `SpeakNowContentTest.kt` | Kiểm tra cả hai khóa; SN3 thêm lời thoại video + ngữ pháp |

APK thêm ~75 MB nữa (tổng nội dung Speak Now ~151 MB, chưa kể ~60 MB Sherpa) – càng nên tách video thành gói tải thêm (mục 2c).

## 10. Speaking Naturally (2026-12-11, chưa build/chạy thử)

**Nguồn**: `C:\Dev\Speaking naturally Cambridge.zip` (Tillitt & Bruder, Cambridge University Press 1985 – có bản quyền, chỉ dùng cá nhân, repo riêng tư). Đã chép vào `Speaking Naturally/` (git-ignore): `book.pdf` (128 trang scan, **không có lớp text**) và `audio/` (47 mp3 từ băng cassette, 128 kbps stereo, ~−12 LUFS, đỉnh bị méo, tên file bị cắt cụt).

Sau khi build xong, thư mục `Speaking Naturally/` đã được chuyển vào Thùng rác (app chỉ dùng assets). Muốn chạy lại bước 2 thì giải nén zip gốc và đặt lại: PDF thành `Speaking Naturally/book.pdf`, 47 mp3 vào `Speaking Naturally/audio/` (giữ tên gốc, khớp `audio-map.tsv`). Bước 3 chỉ cần `ocr/` và assets, không cần nguồn.

**Các bước** (chạy lại được từ đầu):

1. `powershell -ExecutionPolicy Bypass -File tools/speakingnaturally/ocr-pdf.ps1 -Pdf "Speaking Naturally/book.pdf" -OutDir tools/speakingnaturally/ocr` – render trang bằng `Windows.Data.Pdf` và OCR bằng `Windows.Media.Ocr` (có sẵn trên Windows 10/11, không cài thêm). Kết quả `ocr/pNNN.txt` + `ocr/pNNN.tsv` (tọa độ từng từ, 1,6 MB) **được commit**, nên build không cần OCR lại.
2. `FFMPEG=<ffmpeg> bash tools/speakingnaturally/encode-audio.sh .` – thông số SN2 (Opus 24 kbps mono, loudnorm −18, 48 kHz); tên file theo `audio-map.tsv`.
3. `FFPROBE=<ffprobe> node tools/speakingnaturally/build-content.mjs .` → `app/src/main/assets/speakingnaturally/speakingnaturally.json` + `tools/speakingnaturally/review.md`.

**Cách tách nội dung**: OCR trả cột tên người nói và cột lời thoại thành các dòng riêng, nên script dựng lại trang từ tọa độ từ: cắt ô ở khoảng trống > 50 px (khoảng cách từ thường 16–24 px, căn đều ≤ 44 px), gom ô thành hàng theo chiều cao. Bảng "Phrases" (2–3 cột) lấy vị trí cột từ dòng tiêu đề viết hoa; dòng nối tiếp trong ô nhận ra nhờ thụt lề treo hoặc chữ thường. Chữ trong tranh minh họa (toàn chữ hoa) bị bỏ và liệt kê trong `review.md`.

**Đã soát với ảnh trang** (Unit 1–11 Phrases, các hội thoại nghi lỗi): OCR rất chính xác, lỗi chính là dấu "…" in thưa (". . .") hay bị mất. Đã sửa: `FIXES` (0K→OK, GETr1NG, uretchen, "well, OK."…), `TURN_PATCHES` (Unit 10 A "Mel: No…" bị mất), `PHRASE_PATCHES` (Unit 9 "No way!*", "Uh-uh!*" đọc sai/mất), câu bắt đầu giữa chừng ("… you know") được thêm "…", cụm câu kết thúc bằng giới từ ("I apologize for…") được trả lại "…". Mỗi bản sửa không còn dùng tới sẽ bị báo trong `review.md`.

**Ghép audio**: file "(1)", "(2)" là hội thoại thứ 2, 3 của unit. Đã kiểm tra bằng tốc độ nói (29 hội thoại đều 2,3–3,3 từ/giây, bảng trong `review.md`) và, với Unit 4 và Unit 6 (độ dài gần bằng nhau), bằng nhận dạng giọng nói của Windows trên 12 giây đầu.

**Kết quả**

| Hạng mục | Kết quả |
|---|---|
| Audio | 47 file `.ogg`, **6,9 MB** (gốc 38 MB), 40,7 phút, ~−19,3 LUFS (gốc méo đỉnh nên loudnorm 1 lượt thấp hơn đích ~1 LU) |
| `speakingnaturally.json` | 199 KB: 11 unit × 1 bài, 47 track (29 hội thoại, 353 lượt; 18 track cụm câu, 207 cụm câu kèm câu đáp), 44 tài liệu (giới thiệu, từ vựng + câu hỏi thảo luận, bài đọc, luyện tập nhóm) |
| Còn lại | Phần "Luyện tập nhóm" có chữ viết tay của người dùng sách cũ: phần lớn bị lọc, vài ví dụ còn sót ký tự rác |

**App**

| File | Thay đổi |
|---|---|
| `SpeakNowModels.kt` | `SnBook.SPEAKING_NATURALLY` ("snat"); `SnActivity.PHRASES` ("Cụm câu"); `SnTextDoc.title` |
| `SpeakNowScreens.kt` | Chip chọn sách cuộn ngang (3 sách); track cụm câu hiện bảng như phát âm; tài liệu dùng `title` nếu có |
| `SpeakNowContentTest.kt` | Kiểm tra 8×4/video/biến thể chỉ cho Speak Now; Speaking Naturally: 11 unit × 1 bài, ≥ 2 hội thoại + cụm câu mỗi unit, người nói, tài liệu có tiêu đề |

## 11. Collins Workplace English 1 và 2 (2026-12-14, chưa build/chạy thử app)

**Nguồn**: `C:\Dev\Collin Workplace English.zip` (HarperCollins – có bản quyền, chỉ dùng cá nhân, repo riêng tư). Đã chép vào `Collins Workplace English/` (git-ignore), mỗi quyển một thư mục `1/`, `2/`: `book.pdf` (scan 161 / 153 trang, lớp text sẵn có nhiều lỗi), `audio/NN.mp3` (52 / 73 track CD, thu studio, 2 kênh như nhau) và `video.flv` (DVD gộp một file, 240p).

> 2026-12-14: đã xóa `Collins Workplace English/` khỏi máy để tiết kiệm dung lượng (app chỉ đọc `assets/workplace1|2`). Bước 3 vẫn chạy được (dùng `ocr1/`, `ocr2/` và file .ogg trong assets); bước 1–2 cần giải nén lại từ zip nguồn ở trên.

**Các bước** (chạy lại được từ đầu):

1. `powershell -ExecutionPolicy Bypass -File tools/workplace/ocr-pdf.ps1 -Pdf "Collins Workplace English/1/book.pdf" -OutDir tools/workplace/ocr1` (quyển 2 vào `ocr2`) – OCR lại bằng Windows OCR như Speaking Naturally; `ocr1/`, `ocr2/` (3,7 MB) **được commit**.
2. `FFMPEG=<ffmpeg> bash tools/workplace/encode-audio.sh .` → `assets/workplace<N>/audio/T<NN>.ogg`; `FFMPEG=<ffmpeg> bash tools/workplace/cut-video-audio.sh .` cắt **âm thanh** hội thoại mở đầu của 12 unit có video mỗi quyển → `V<UU>.ogg`, theo điểm cắt trong `video-cuts.tsv` (dò khung đen bằng blackdetect). Thông số SN2: Opus 24 kbps mono, −18 LUFS, 48 kHz.
3. `FFPROBE=<ffprobe> node tools/workplace/build-content.mjs . [1|2]` → `assets/workplace<N>/workplace<N>.json` + `tools/workplace/review<N>.md`. Thiếu `FFPROBE` thì `durationMs` bị null và test hỏng.

**Cách tách nội dung** (`build-content.mjs` + `layout.mjs` dựng trang từ tọa độ từ):
- Mỗi track CD được tìm trên trang theo chữ "Track NN" hoặc theo biểu tượng CD ở lề (bảng `BOOKS[n].tracks`: trang PDF, thứ tự biểu tượng, loại).
- Lời lấy từ bài tập trên trang (hội thoại, gợi ý "Đến lượt bạn", câu nhắc lại) hoặc từ cùng bài trong Answer key / Audio script cuối sách (hội thoại mẫu, bài sắp xếp câu).
- Hộp Did you know? / Business tip / Key phrases / Language tip / mục tiêu unit → tài liệu đọc (`grammar`, có `title`).
- Bài viết email/điền form bị bỏ, nên 5 unit email mỗi quyển chỉ có tài liệu, không có track.
- Lớp sửa: `FIXES` (lỗi OCR: 0K, 1'm, IVs, "don •t"…), `groups` (danh sách nhắc lại đọc theo ảnh trang: Q1 T24, Q2 T50), `turnPatches` (Q2 T01 mất "weekend?"). Bản sửa không còn dùng tới bị báo trong `review<N>.md`.

**Khôi phục script (2026-12-14)**: `build-content.mjs` và `layout.mjs` bị mất khi quay lại hội thoại. Đã dựng lại bằng cách phát lại các lệnh sửa trong log phiên cũ, rồi kiểm tra: build lại cho ra JSON trùng từng byte với bản dựng lại, và khớp nội dung với JSON cũ (khác ở các lỗi OCR đã sửa và thời lượng quyển 2, vốn bị null).

**Kết quả**

| Hạng mục | Quyển 1 | Quyển 2 |
|---|---|---|
| Track | 64 (52 CD + 12 hội thoại video), 69,6 phút | 85 (73 CD + 12 hội thoại video), 83,1 phút |
| Audio | 11 MB | 13 MB |
| JSON | 166 KB: 692 lượt thoại, 76 cụm câu, 100 tài liệu | 196 KB: 722 lượt thoại, 92 cụm câu, 100 tài liệu |
| Cảnh báo còn lại | 9 (chủ yếu bản sửa không dùng; T19 chỉ có một phía cuộc gọi nên tốc độ nói thấp là đúng) | 29 (track tìm theo biểu tượng, đáp án chọn theo từ; T71 là bài nhắc lại có quãng nghỉ) |

**App**

| File | Thay đổi |
|---|---|
| `SpeakNowModels.kt` | `SnBook.WORKPLACE_1` ("cwe1"), `SnBook.WORKPLACE_2` ("cwe2") |
| `SpeakNowScreens.kt` | Chỉ sửa chú thích (chip chọn sách cuộn ngang, 5 sách) |
| `SpeakNowContentTest.kt` | Số track 64 / 85; 24 unit × 1 bài, tài liệu có tiêu đề, 12 hội thoại video (`V..`) mỗi quyển |

Video DVD **không** đưa vào app (240p, app chưa cần); chỉ dùng phần âm thanh.

## 12. face2face Elementary, Intermediate, Upper-Intermediate (2026-12-14, chưa build/chạy thử app)

**Nguồn**: `C:\Dev\FacetoFace` (Cambridge University Press, 1st edition; có bản quyền, chỉ dùng cá nhân, repo riêng tư), nằm ngoài project. Mỗi cấp có Student's Book PDF dạng ảnh quét (lớp chữ sẵn có lỗi, lộn thứ tự) và 3 CD; mỗi CD là **một file mp3 dài 60–78 phút**. Bỏ cấp Starter, chỉ lấy **hội thoại và phát âm** theo lựa chọn của người dùng.

**Các bước** (chạy lại được):

1. OCR: `powershell -ExecutionPolicy Bypass -File tools/workplace/ocr-pdf.ps1 -Pdf "C:/Dev/FacetoFace/<cấp>/<Student's Book>.pdf" -OutDir tools/face2face/ocr-<elem|int|upper>`. Phải dùng đường dẫn dạng `C:/...`; dạng `/c/...` của Git Bash làm script không tìm thấy file.
2. Mốc track: mỗi CD đọc câu "Recording 2 point 3" trước mỗi track; nhãn đánh số **theo unit**, không theo CD. Chuyển CD sang wav 16 kHz mono rồi chạy `tools/face2face/find-marks.ps1`, dùng bộ nhận dạng Windows có sẵn với ngữ pháp chỉ gồm các câu mốc, ghi ra `marks/<cấp><cd>.tsv`. `build-content.mjs` chỉ giữ mốc ngắn (≤2,6 s), chọn chuỗi n tăng liên tiếp bằng quy hoạch động và suy số unit từ chỗ n quay về 1. Kết quả: Elementary 182 mốc, Intermediate 131 (thiếu R1.7), Upper 100.
3. `FFMPEG=ffmpeg node tools/face2face/build-content.mjs . [elem|int|upper]` → `assets/f2f<cấp>/f2f<cấp>.json`, `audio/R<unit>_<n>.ogg` (Opus 24 kbps mono, −18 LUFS, cắt từ cuối câu mốc tới mốc kế tiếp) và báo cáo `tools/face2face/review-<cấp>.md`.
4. Tùy chọn: `node tools/face2face/verify-audio.mjs . <cấp>`. Script nhận dạng 8 giây đầu mỗi track để so với kịch bản. Kết quả chỉ để tham khảo, vì bộ nhận dạng Windows rất yếu.

**Cách tách nội dung** (`scripts.mjs`, `fix.mjs`):
- Trang Recording Scripts cuối sách có 3 cột. Một recording bắt đầu ở nhãn `R2.3`; lượt thoại bắt đầu bằng tên viết hoa hoặc chữ cái đầu tên ở mép cột. Chữ cái đầu được quy về tên đầy đủ gần nhất phía trước, kể cả tên ở recording trước của cùng unit. `[end of R1.7]` tách đôi hai recording dùng chung một kịch bản.
- Sửa OCR: sách in dấu trọng âm và dấu nối âm, nên OCR đọc ra `18t` (lot), `c6me` (come), `UjC`, `[w`, `rft` (n't). Mỗi từ lạ được thử thay ký tự rồi chọn bản có trong `vocab.txt`; đây là danh sách từ lấy từ JSON của các sách khác, lớp chữ PDF Starter/Upper và các từ đọc được ≥3 lần trong OCR.
- Phân loại: từ 2 người nói trở lên, trung bình ≤30 từ/lượt → hội thoại; danh sách câu ngắn không có người nói → bài phát âm. Còn lại là bài nghe dài nên bị bỏ.
- Track bị bỏ khi: kịch bản dài hơn audio (>260 từ/phút, tức hai kịch bản dính nhau do mất nhãn), hội thoại có >8% từ lạ, hoặc dòng phát âm có >15% từ lạ.
- Mỗi unit là **một bài**: `lesson` = số unit, tiêu đề lấy từ bảng `topics`, chép tay từ trang mở đầu unit vì OCR mục lục quá lỗi. Mã bài 1A–12D chỉ biết được ở những track có nhãn in trên trang bài học, nên được ghi vào `part`/`instruction` thay vì chia unit thành 4 bài có thể sai. Tên unit 1 của Intermediate bị cắt trong ảnh quét; "How do you feel?" là suy đoán.

**Kết quả**

| Cấp | Track | Hội thoại | Phát âm | Audio | Bỏ (bài nghe, OCR kém) |
|---|---|---|---|---|---|
| Elementary | 54 (12 unit) | 37 | 17 | 66,9 phút, 11 MB | 30 |
| Intermediate | 29 (12 unit) | 23 | 6 | 59,0 phút, 11 MB | 48 |
| Upper-Intermediate | 27 (10 unit) | 19 | 8 | 53,5 phút, 9,0 MB | 14 |

APK tăng thêm khoảng **30 MB**.

**App**: `SnBook.FACE2FACE_ELEMENTARY` ("f2fe"), `FACE2FACE_INTERMEDIATE` ("f2fi"), `FACE2FACE_UPPER` ("f2fu"); test `face2faceHasOneLessonPerUnitOfConversationsAndDrills` và số track 54/29/27. Chưa chạy được Gradle test vì môi trường Android SDK đã gỡ; các điều kiện của test đã được kiểm tra lại bằng Node.

**Còn lại / rủi ro**: chưa nghe thử. Lỗi OCR lẻ vẫn còn (ví dụ "gat", "yo party"). Một số hội thoại có người nói nói hai lượt liền nhau, do OCR mất chữ cái tên; danh sách nằm trong `review-<cấp>.md`. Bài phát âm của Intermediate/Upper phần lớn bị bỏ vì ký hiệu nối âm làm hỏng chữ.

## 13. All Clear 1–3 (Listening and Speaking) (2026-12-17, đã tích hợp vào project)

**Nguồn**: `C:\Dev\ALL CLEAR (listening and speaking)` (3 sách PDF ảnh quét, 167 file WMA). Nguồn có bản quyền, chỉ dùng cá nhân; không đưa vào project. Công cụ ở `tools/allclear` (OCR Windows, `extract.mjs`, `map-tracks.mjs`, `build-content.mjs`).

**Cách tách**: mỗi bài có 5 track liên tiếp (Focused Listening, Listening Challenge, Exercise 1, Exercise 4, Dictation). Người đọc báo "page N" ở đầu mỗi track; nhận dạng 45 giây đầu (`asr-N.tsv`) cho ra trang và tên bài tập, từ đó ghép track với bài (sách 1 khớp 100% với ảnh tracklist). Lời thoại Focused Listening in ngay trong bài, Listening Challenge ở Answer Key, Dictation ở Appendix A.

**Kết quả**: 3 sách × 8 bài (1 bài/unit), 54 track: 18 / 16 / 20 (Focused Listening 23, Listening Challenge 7, Dictation 24). Sách 3 thiếu track 6-9 của CD1 nên bài 2 chỉ có Dictation; Listening Challenge của sách 2 không dùng được. Audio Opus 24 kbps mono, loudnorm -18 LUFS, 48 kHz; tổng khoảng 33 MB (10 / 11 / 12 MB) vào `assets/allclear1|2|3`. APK tăng thêm khoảng 33 MB.

**App**: `SnBook.ALL_CLEAR_1` ("ac1"), `ALL_CLEAR_2` ("ac2"), `ALL_CLEAR_3` ("ac3"); test `allClearHasEightUnitsOfOneLessonWithListeningTracks` và số track 18/16/20.

**Còn lại / rủi ro**: chưa nghe thử, chưa người kiểm lời thoại. Có chỗ mất nhãn người nói (ví dụ sách 2 bài 2 hai người gộp làm một) và lỗi OCR lẻ. Chưa làm bài Listen and repeat, Listen and Write, mini-dialogue. Mỗi track là nguyên track gốc, có cả lời người dẫn. Bản sao công cụ và kết quả cũ ở `C:\Dev\study-core\allclear-backup`.
