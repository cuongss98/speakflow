# SpeakFlow — Personal Full Edition (Offline AI English Speaking Coach)

Ứng dụng Android (Kotlin + Jetpack Compose) chuyên luyện **Speaking tiếng Anh lưu loát, tự nhiên** hoàn toàn **100% offline, mở khóa đầy đủ tính năng cá nhân không giới hạn**, bao phủ 4 nhóm chủ đề chính:
- **Đời thường (Daily Life)**: Quán cà phê, hẹn lịch & đổi lịch, kể chuyện & nêu quan điểm.
- **Công sở (Workplace)**: Daily Standup, phát biểu trong cuộc họp, đàm phán deadline, phỏng vấn xin việc.
- **Công nghệ thông tin (Tech & IT)**: Code Review & Architecture Trade-offs, xử lý sự cố Production & Root Cause.
- **Thu mua / Chuỗi cung ứng (Procurement)**: Đàm phán đơn giá & Net 60, xử lý giao hàng trễ & khiếu nại chất lượng (NCR/Credit Note), RFQ & đánh giá nhà cung cấp (FOB/DDP/Lead time).

## Toàn bộ tính năng đã mở khóa (Full Personal Features)

1. **Tự tạo kịch bản cá nhân không giới hạn**: Nhập câu tiếng Anh bất kỳ theo công việc thực tế → tự động sinh phiên âm IPA, chấm lỗi phát âm từng từ và tạo bài luyện Shadowing + Roleplay + Nói 60s.
2. **Hội thoại tự do không giới hạn (Tab "Trò chuyện")**: Chọn vai đối thoại (*Staff Tech Lead*, *Global Supplier Director*, *Product Manager*, *Native Friend*) và nói chuyện đa lượt không giới hạn kèm chấm độ trôi chảy & gợi ý cách nói bản xứ.
3. **So sánh giọng của chính mình cạnh giọng mẫu**: Thu âm PCM và phát lại trực tiếp trong màn hình Shadowing cùng với nút nghe mẫu tốc độ chuẩn (`1.0x`) và chậm (`0.8x`), đổi giọng **US / UK**.
4. **Sổ tay lỗi phát âm IPA + Luyện từng từ tại chỗ (Single-Word Drill)**: Tự động lưu các từ bạn đọc sai + bộ từ khó chuyên ngành IT & Thu mua (`cache`, `schema`, `latency`, `asynchronous`, `procurement`, `quotation`, `expedite`, `incoterms`...).
5. **Quản lý AI Offline & Sao lưu JSON cá nhân**: Hỗ trợ tải thêm **Sherpa-ONNX Whisper**, **Piper Neural Voice**, **Gemma 2B Local LLM (.task)** và xuất toàn bộ tiến độ + kịch bản cá nhân ra file `speakflow_personal_backup.json`.

## Hướng dẫn build file APK

1. Cài **Android Studio** (tự động cài Android SDK 35 & Gradle).
2. Mở thư mục `D:\dev\speakflow-android`.
3. Chờ Gradle sync xong → nhấn **Run ▶** hoặc **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

## Gói tình huống mở rộng
150 tình huống "Nói nhanh" và 150 bài "Học" (50 mỗi nhóm Cơ bản / Trung cấp / Nâng cao) nằm trong `assets/scenarios/` và `assets/academy/lessons_pack_*.json`. Nguồn spec ở `tools/content-src/`, dựng lại bằng `node tools/build-scenario-packs.js`. Xem mục 16 của `docs/SPEAKING_ACADEMY_DELIVERABLES.md`.
