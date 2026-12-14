# Dung lượng APK – phân tích và tối ưu (2026-12-14)

APK debug đang phát hành (`app/build/outputs/apk/debug/app-debug.apk`, Git LFS) nặng **338,5 MB**.
Máy dev không có Android SDK nên các con số dưới đây đo từ file nguồn (assets, AAR) và ước lượng phần còn lại; cần build lại để có số thật.

## 1. APK cũ gồm những gì

| Thành phần | Dung lượng trong APK | Ghi chú |
|---|---|---|
| Video `assets/*/video/*.mp4` (16 file) | **115 MB** | HEVC 540p – **app không phát video** (chỉ hiện lời thoại / bài điền từ trong JSON) |
| Audio `assets/*/audio/*.ogg` (368 file) | 67 MB | Opus 24 kbps mono – cần cho mọi bài Speak Now |
| sherpa-onnx `.so` arm64 + armeabi-v7a | 63 MB | Lưu **không nén** (minSdk 28 mặc định), gồm cả `c-api`/`cxx-api` không dùng |
| MediaPipe GenAI `.so` + dex debug (Compose, icons-extended… không R8) | ~90 MB còn lại | Không đo được khi chưa build |
| JSON, res, icon | ~1–2 MB | Đã nén trong APK |

## 2. Thay đổi (`app/build.gradle.kts`, `app/proguard-rules.pro`)

| Thay đổi | Tiết kiệm | Ảnh hưởng |
|---|---|---|
| Không đóng gói `*.mp4` (`androidResources.ignoreAssetsPattern`) | **~115 MB** | Không mất tính năng: video chưa có trình phát. File vẫn nằm trong repo; `-Pspeakflow.bundleVideo=true` để đóng gói lại khi làm trình phát video |
| Chỉ ABI `arm64-v8a` | ~26 MB sherpa + phần MediaPipe 32-bit | Máy chỉ chạy Android 32-bit (một số máy Android Go) không cài được. `-Pspeakflow.abis=arm64-v8a,armeabi-v7a` để thêm lại |
| Bỏ `libsherpa-onnx-c-api.so`, `libsherpa-onnx-cxx-api.so` | ~8 MB / ABI | Đã kiểm tra: Java chỉ `loadLibrary("sherpa-onnx-jni")`, và `libsherpa-onnx-jni.so` chỉ phụ thuộc `libonnxruntime.so` (đọc DT_NEEDED của ELF) |
| `jniLibs.useLegacyPackaging = true` (nén `.so`) | ~60% phần `.so` (sherpa arm64: 29 → 11 MB) | Android giải nén `.so` một lần khi cài (tốn thêm ~30 MB bộ nhớ máy, đổi lại tải nhẹ hơn) |
| Build type mới `dist` (R8 + shrinkResources, không debuggable, ký debug, cùng package `.debug`) | Dex giảm mạnh (icons-extended, Compose chỉ giữ phần dùng) | Cài đè được lên bản debug hiện có, tự cập nhật vẫn chạy. Compose chạy nhanh hơn khi không debuggable. **Chưa build thử** – xem mục 4 |

Ước lượng: bản `debug` còn **~150 MB**, bản `dist` **~100 MB** (từ 338,5 MB). Audio 67 MB là phần nặng nhất còn lại và là nội dung thật.

## 3. Build

```
gradlew :app:assembleDebug     # như cũ, đã áp dụng ABI / video / .so
gradlew :app:assembleDist      # bản phát hành nhỏ nhất → app/build/outputs/apk/dist/app-dist.apk
```

Khi phát hành bản `dist`: đổi `apkUrl` trong `version.json` sang `.../app/build/outputs/apk/dist/app-dist.apk` (app cũ đọc URL từ file này, nên cập nhật vẫn chạy). `.gitignore` đã cho phép commit `apk/dist/*.apk`.

## 4. Cần kiểm tra sau khi build `dist` lần đầu

- R8 không báo lỗi thiếu class (đã thêm `-dontwarn` cho codec tuỳ chọn của commons-compress).
- Tải và nhận diện Whisper (sherpa-onnx JNI tra field Java theo tên – đã `-keep com.k2fsa.sherpa.onnx.**`).
- Nạp model LLM (MediaPipe – đã `-keep com.google.mediapipe.**`).
- Sao lưu / khôi phục JSON và đọc giáo trình (kotlinx.serialization – các model đã được keep).
- Phát audio bài Speak Now, cập nhật app.

## 5. Bộ nhớ máy, edge case và hiệu năng đã sửa trong code

| File | Vấn đề | Sửa |
|---|---|---|
| `AppUpdateManager.kt` | APK cập nhật (~300 MB) nằm mãi trong `cache/updates/` sau khi cài; app bị tắt giữa chừng thì phải tải lại từ đầu | Xóa khi khởi động nếu đã cài xong (hoặc là `.part` dở); lưu `speakflow-update.version` để dùng lại APK đã tải xong |
| `AppUpdateManager.kt` | Bản trên server **cũ hơn** vẫn được đề nghị cập nhật → tải 300 MB rồi cài lỗi (hạ cấp) | `isUpdateAvailable` chặn `remote.versionCode < local` (giữ hành vi cùng code khác tên) |
| `AppUpdateManager.kt` | Bấm 2 lần cùng khung hình → 2 luồng ghi chung một `.part`; lần đọc đầu 1 byte làm APK hợp lệ bị từ chối; cập nhật state mỗi 32 KB | `AtomicBoolean`; gom 4 byte đầu qua nhiều lần đọc; cập nhật mỗi MB |
| `ModelManagerRepository.kt` | App bị tắt khi đang tải / giải nén: `*.part` (tới 1,5 GB) và `.extract_*` ở lại mãi, engine có thể nạp file `.onnx` dở | Dọn khi khởi động; engine bỏ qua thư mục bắt đầu bằng `.` |
| `ModelManagerRepository.kt` | Không kiểm tra chỗ trống (`.tar.bz2` cần cả file nén lẫn file giải nén); tải song song cùng gói; tiến độ sai khi thiếu Content-Length; ~100k lần cập nhật state; link trong tar thành file rỗng | Kiểm tra `usableSpace` trước khi tải; khóa theo gói; dùng kích thước catalog; cập nhật theo %; bỏ qua link |
| `LocalLlmRoleplayEngine.kt` | Hết 45 s nhưng lượt sinh vẫn chạy và giữ khóa → các lượt sau xếp hàng, đều hết giờ, tốn pin | Lượt mới trả lời dự phòng ngay khi lượt cũ còn chạy; hủy job còn chờ khóa |
| `OfflineTtsEngine.kt`, `OfflineSpeechEngine.kt` | `onTrimMemory` / xóa model trên main thread chờ khóa native (nguy cơ ANR); mỗi lần đọc Piper lại duyệt cả cây `espeak-ng-data` | Giải phóng ở luồng nền; lưu kết quả tìm file Piper |
| `AudioRecorderPlayer.kt` | Quên tắt mic 10 phút → 19 MB mẫu + 38 MB khi gộp, ~22 đoạn Whisper | Chỉ giữ tối đa 120 s |

Chưa sửa (nhỏ): `MediaPlayer.prepare()` đồng bộ (file trong assets nên nhanh), chưa xin audio focus, xoay màn hình làm dừng audio bài Speak Now.

## 6. Có thể làm thêm (chưa làm)

- Khi có trình phát video: đưa video thành gói tải thêm (như gói model) thay vì đóng gói trong APK.
- Android App Bundle / Play Asset Delivery nếu phát hành qua Google Play.
- Đổi icon launcher PNG (~0,5 MB) sang WebP.

## 7. Thêm face2face (2026-12-14)

Ba cấp face2face (Elementary, Intermediate, Upper-Intermediate; chỉ hội thoại và phát âm) thêm **~30 MB** audio Opus vào `assets/f2felem|f2fint|f2fupper`. Bản debug khoảng 155 MB sẽ lên khoảng 185 MB. Chi tiết ở `docs/SPEAKNOW2_PLAN.md` §12. Nếu cần giảm dung lượng, nên chuyển các sách này thành gói tải thêm (mục 6).
