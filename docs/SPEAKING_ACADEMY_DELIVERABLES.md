# SpeakFlow Academy — English Speaking & Daily Communication (TOEIC 350–990)

Báo cáo tổng hợp đầy đủ **14 hạng mục bàn giao (Deliverables)** theo đúng chuẩn nghiệp vụ đào tạo Speaking cho người Việt đi làm, kiến trúc Local-First hoàn toàn không Backend, và bảo toàn nguyên vẹn toàn bộ tính năng cũ của ứng dụng SpeakFlow Android (`version2`).

> **Trạng thái chú thích (Status Legend):**
> - **Existing**: Đã có sẵn trong ứng dụng gốc và được giữ nguyên/tái sử dụng.
> - **Enhanced**: Module gốc đã có, được nâng cấp để tích hợp hệ thống Speaking Academy hoặc mở rộng schema/UI.
> - **New**: Đã thiết kế, lập trình và tích hợp mới hoàn toàn kèm kiểm thử thực tế.
> - **Planned**: Đã thiết kế sẵn trong curriculum/schema để mở rộng nội dung giai đoạn tiếp theo mà không cần sửa code logic.

---

## 1. Existing Project Analysis (Phân tích Codebase Hiện tại)

- **Kiến trúc tổng thể (`Existing`):** Jetpack Compose + Kotlin Coroutines/StateFlow + Material 3 + Navigation Compose (`MainActivity.kt`), `Application` singleton (`SpeakFlowApp.kt`) tự quản lý DI cho engine và repository.
- **5 module giao diện gốc (`Existing`):**
  1. `HomeScreen.kt` (tab `Học` + `Nói nhanh`; xem §10b): Hero banner tiến độ, thanh tìm kiếm, bộ lọc danh mục (Đời thường, Công sở, Công nghệ thông tin, Thu mua, Giao tiếp nâng cao, Tình huống cá nhân), tạo tình huống tùy chỉnh (`CustomScenarioRepository`), sao lưu/khôi phục JSON qua SAF (`PersonalBackupBundle`), danh sách 22+ kịch bản nhanh.
  2. `SpeakNowScreens.kt` + `SpeakNowViewModel.kt` (trong tab `Nói nhanh`): Kho giáo trình audio + video đóng gói local (`speaknow2`, `speaknow3`, `speakingnaturally`, `workplace1`, `workplace2`).
  3. `FreeChatScreen.kt` (tab `Trò chuyện`): Hội thoại tự do AI Offline (hỗ trợ model LLM local nếu người dùng đã import, kèm rule fallback khi chưa cài LLM).
  4. `PronunciationBankScreen.kt` (trang con của tab `Tôi`): Ngân hàng từ vựng hay phát âm sai kèm tra cứu IPA và thống kê điểm yếu.
  5. `ModelManagerScreen.kt` (trang con của tab `Tôi`): Tải/quản lý gói STT (`Sherpa-ONNX Whisper`), TTS (`Piper`), và import thủ công GGUF/MediaPipe (`Gemma 2B`).
- **Engines có thể tái sử dụng (`Existing`):**
  - `OfflineSpeechEngine.kt`: Android SpeechRecognizer + Sherpa-ONNX Whisper offline, trả về `Transcript + Duration + Hesitation%`.
  - `OfflineTtsEngine.kt`: Android TTS + Sherpa-ONNX Piper TTS (có điều chỉnh tốc độ `speechRate` theo level).
  - `AssetAudioPlayer.kt`: Phát audio/video đóng gói trong `assets/`.
  - `PhonemeDictionary.kt` & `PronunciationAnalyzer.kt`: Từ điển phiên âm + căn chỉnh từ/IPA mức từ vựng + nhận diện một số lỗi diễn đạt phổ biến của người Việt (`detectNaturalnessTip`).
- **Local persistence (`Existing`):** DataStore Preferences tên `speakflow_progress` trong `ProgressRepository.kt` với JSON serialization (`kotlinx.serialization.json`), không cần Room migration phức tạp và không cần server.
- **Ràng buộc kỹ thuật được phát hiện khi audit:**
  - `OfflineSpeechEngine` trả transcript + tốc độ + độ ngập ngừng; `PronunciationAnalyzer` đối chiếu word/IPA ở mức độ chính xác tương đối — **không** có engine chấm âm vị acoustic từng âm tiết kiểu forced-alignment chuyên sâu (như ELSA), nên app phải phân biệt rạch ròi 4 phương pháp chấm (`OBJECTIVE_KEY`, `ASR_IPA_ALIGNMENT`, `HEURISTIC_RUBRIC`, `SELF_ASSESSMENT`).
  - Các bài học mới chưa ghi âm sẵn diễn viên từng câu → tái sử dụng `OfflineTtsEngine` (chọn tốc độ phù hợp level) và giữ sẵn `audioAssetPath: String?` trong schema để cắm file thu âm thật sau này qua `AssetAudioPlayer` mà không cần sửa UI hay logic.

---

## 2. Business Requirement Document (BRD)

### 2.1. Đối tượng mục tiêu & Vấn đề cần giải quyết
- **Người học:** Người Việt Nam đi làm (từ TOEIC 350 đến 990), đã có vốn từ/ngữ pháp cơ bản nhưng đứng hình khi nghe hỏi thật, hay dịch word-by-word từ tiếng Việt (*Vietlish*), nói câu cụt thiếu nối âm/từ nối, hoặc thiếu ngôn ngữ ngoại giao công sở.
- **Nguyên tắc cốt lõi (Practice First):** Mở bài là vào thẳng tình huống khởi động + nghe/nói, không bắt đọc hàng trang ngữ pháp trước khi nói.

### 2.2. Giải pháp nghiệp vụ đã triển khai
1. **Phân tầng TOEIC tham chiếu → Năng lực Speaking độc lập:** TOEIC Listening & Reading chỉ làm ngưỡng tham chiếu ban đầu; ứng dụng quản lý 7 tầng Speaking độc lập (`FOUNDATION` → `PROFICIENT`) và theo dõi hồ sơ năng lực 7 chiều (`SevenDimensionScore`).
2. **Luồng học 9 bước chuẩn hóa cho mọi bài (`LessonSectionType`):**
   `1. Warm-up` → `2. Mẫu câu thực tế` → `3. Từ vựng ngữ cảnh` → `4. Hội thoại mẫu` → `5. Luyện nghe` → `6. Thực hành nói A–F` → `7. Lỗi người Việt` → `8. Ôn nhanh phản xạ` → `9. Thử thách giao tiếp (Final Challenge)`.
3. **Cá nhân hóa & Ôn tập 100% Local:** Hàng đợi ôn tập gián đoạn (Spaced Review Queue 1 → 3 → 7 → 14 ngày), tự động đánh dấu lỗi yếu/câu sai để đẩy vào `ReviewCenterScreen`, và engine gợi ý bước tiếp theo (`AcademyRecommendationEngine`).

---

## 3. Learning Curriculum (Chương trình đào tạo 5 Trụ cột)

Toàn bộ chương trình gồm **5 trụ cột (Pillars)**, **25 chủ đề (Topics)** bao phủ đầy đủ 5 nhóm nội dung nghiệp vụ (`Daily Communication`, `Workplace English`, `Professional Communication`, `Career Development`, `Advanced Communication`):

| Trụ cột (`AcademyPillarId`) | Số Topic | Danh sách Topic (`curriculum_index.json`) |
|---|---|---|
| **Daily Communication** (`DAILY_COMMUNICATION`) | 6 | `T_GREETINGS`, `T_ROUTINES`, `T_FOOD_PLANS`, `T_OPINIONS_STORIES`, `T_TRAVEL_HOTELS`, `T_HEALTH_LIFESTYLE` |
| **Workplace English** (`WORKPLACE_ENGLISH`) | 9 | `T_WORK_SMALLTALK`, `T_RESPONSIBILITIES`, `T_HELP_UPDATES`, `T_PROBLEMS_SOLUTIONS`, `T_MEETINGS`, `T_DEADLINES`, `T_FEEDBACK`, `T_PRESENTING_IDEAS`, `T_TECH_EXPLANATION` |
| **Professional Communication** (`PROFESSIONAL_COMMUNICATION`) | 4 | `T_NEGOTIATION`, `T_NETWORKING`, `T_DECISION_CONFLICT`, `T_BUSINESS_PROCESS` |
| **Career Development** (`CAREER_DEVELOPMENT`) | 3 | `T_INTERVIEW_STAR`, `T_SALARY_CAREER`, `T_STRENGTHS_SKILLS` |
| **Advanced Communication** (`ADVANCED_COMMUNICATION`) | 3 | `T_DEBATE`, `T_STORYTELLING`, `T_SPONTANEOUS_NATIVE` |

---

## 4. Learning Level Specification (7 Tầng trình độ TOEIC 350–990)

| Level (`SpeakingLevelId`) | TOEIC tham chiếu | CEFR | Tốc độ phản xạ | Tốc độ nói (WPM) | Thời lượng Free Speak | Độ dài hội thoại & Độ phức tạp diễn đạt |
|---|---:|---:|---:|---:|---:|---|
| **1. Foundation** | 350–450 | A1–A2 | ≤ 6s | 85–105 WPM | 30s | 2–3 lượt ngắn (20–30s); câu đơn S-V-O & ghép `and/but/because`; 600–900 từ |
| **2. Elementary** | 451–550 | A2 | ≤ 5s | 95–115 WPM | 40s | 3–5 lượt (35–45s); `Could I / Would you mind`, small talk & hẹn lịch; 900–1.500 từ |
| **3. Pre-Intermediate** | 551–650 | A2–B1 | ≤ 4s | 105–125 WPM | 45s | 4–6 lượt (45–60s); Present Perfect Continuous, câu phức & daily updates; 1.500–2.200 từ |
| **4. Intermediate** | 651–750 | B1 | ≤ 3s | 115–135 WPM | 60s | 5–8 lượt (60s+); báo cáo sự cố, đề xuất giải pháp, signposting họp; 2.200–3.200 từ |
| **5. Upper-Intermediate** | 751–850 | B2 | ≤ 2s | 125–145 WPM | 60s | 6–10 lượt (60–90s); đàm phán deadline, hedging, trả lời phỏng vấn STAR; 3.200–4.500 từ |
| **6. Advanced** | 851–920 | B2–C1 | ≤ 2s | 130–155 WPM | 75s | 8+ lượt / pitch 90s; xử lý phàn nàn, softening ngoại giao, networking; 4.500–6.000+ từ |
| **7. Proficient** | 921–990 | C1–C2 | ≤ 1s | 135–160 WPM | 90s | Thảo luận mở không giới hạn; phản biện concession, storytelling đa văn hóa; 6.000+ từ |

---

## 5. Topic & Lesson Catalog (Danh mục 14 Bài học hoàn chỉnh đã đóng gói)

Mỗi tầng trình độ hiện có **2 bài học hoàn chỉnh** trải dài từ giới thiệu bản thân cơ bản đến phản biện cấp điều hành:

| ID | Level | Pillar | Tiêu đề bài học | Thời lượng | Gói JSON | Trạng thái |
|---|---|---|---|---:|---|---|
| `L1_U1_INTRO` | Foundation | Daily | Introducing Yourself & Your Job Simply | 8 phút | `lessons_foundation_elementary.json` | **New** |
| `L1_U2_ROUTINE` | Foundation | Daily | Daily Work & After-Work Routines | 8 phút | `lessons_foundation_elementary.json` | **New** |
| `L2_U1_COLLEAGUES` | Elementary | Workplace | Meeting New Colleagues & Office Small Talk | 9 phút | `lessons_foundation_elementary.json` | **New** |
| `L2_U2_PLANS_FOOD` | Elementary | Daily | Ordering Lunch, Making Plans & Directions | 9 phút | `lessons_foundation_elementary.json` | **New** |
| `L3_U1_EXPERIENCE` | Pre-Intermediate | Workplace | Work Experience & Key Responsibilities | 10 phút | `lessons_preint_intermediate.json` | **New** |
| `L3_U2_HELP_UPDATES` | Pre-Intermediate | Workplace | Asking for Help & Giving Clear Daily Updates | 10 phút | `lessons_preint_intermediate.json` | **New** |
| `L4_U1_PROBLEMS_SOLUTIONS` | Intermediate | Workplace | Explaining Work Problems & Proposing Solutions | 11 phút | `lessons_preint_intermediate.json` | **New** |
| `L4_U2_MEETINGS_OPINIONS` | Intermediate | Workplace | Participating in Meetings: Opinions & Disagreement | 11 phút | `lessons_preint_intermediate.json` | **New** |
| `L5_U1_DEADLINES_PRIORITIES` | Upper-Int | Workplace | Negotiating Deadlines, Priorities & Pushback | 12 phút | `lessons_upper_advanced_proficient.json` | **New** |
| `L5_U2_INTERVIEW_STAR` | Upper-Int | Career | Job Interview: Achievements & STAR Stories | 12 phút | `lessons_upper_advanced_proficient.json` | **New** |
| `L6_U1_CLIENT_NEGOTIATION` | Advanced | Professional | Client Complaints, Negotiation & Persuasion | 12 phút | `lessons_upper_advanced_proficient.json` | **New** |
| `L6_U2_NETWORKING_FEEDBACK` | Advanced | Professional | Executive Networking & Difficult 1-on-1 Feedback | 12 phút | `lessons_upper_advanced_proficient.json` | **New** |
| `L7_U1_CRITICAL_DEBATE` | Proficient | Advanced | Defending Opinions & Spontaneous Tough Q&A | 13 phút | `lessons_upper_advanced_proficient.json` | **New** |
| `L7_U2_EXECUTIVE_STORYTELLING` | Proficient | Advanced | Persuasive Storytelling & Cross-Cultural Pitch | 13 phút | `lessons_upper_advanced_proficient.json` | **New** |

*(11 Topic còn lại trong `curriculum_index.json` đã có đầy đủ metadata và được xếp trong roadmap `Planned` để mở rộng thêm nội dung JSON mà không cần cập nhật code Android.)*

---

## 6. Detailed Lesson Content (Cấu trúc 9 chặng & Dữ liệu thực tế)

Mỗi bài học (`AcademyLesson`) gồm đầy đủ **9 bước**, tổng cộng **56 Essential Expressions**, **56 Vocabulary in Context**, **14 Model Dialogues**, **18 Common Mistakes của người Việt**, **186 Exercises**, và **14 Final Speaking Challenges**:

1. **Overview & Warm-up (`WARM_UP`):** Ngữ cảnh thật, câu hỏi mở, gợi ý kích hoạt phản xạ và mini-dialogue ngắn cho phép nghe & nói thử ngay từ giây đầu tiên.
2. **Essential Expressions (`EXPRESSIONS`):** 4 mẫu câu/bài có IPA, nghĩa tiếng Việt, ngữ cảnh dùng, câu ví dụ, 2–3 phương án thay thế (`alternatives`), phân loại sắc thái (`FORMAL` / `NEUTRAL` / `INFORMAL`) và mẹo phát âm/nối âm.
   - *Ví dụ (`L3_U1_EXPERIENCE`):* `"I've been working as a software developer for three years."` (`I've` rút gọn `/aɪv/`) + thay thế `"I've worked in software development for three years."` / `"I have around three years of experience in this field."`.
3. **Vocabulary in Context (`VOCABULARY`):** 4 cụm/bài ưu tiên collocations, phrasal verbs, IPA, ví dụ thực tế và cảnh báo lỗi người Việt (*ví dụ `follow up on` — tránh lặp `"follow up about"` hay quên `"on"`*).
4. **Model Conversation (`MODEL_DIALOGUE`):** Hội thoại tự nhiên >= 4 lượt giữa 2 nhân vật, song ngữ Anh–Việt, trích xuất cụm đắt giá (`importantExpressions`), cách nói thay thế (`naturalAlternatives`) và ghi chú độ tự nhiên (`naturalnessNotesVi`). Phát âm tuần tự toàn bộ hội thoại hoặc từng câu bằng TTS (hỗ trợ tốc độ 0.78x / 0.95x).
5. **Listening Practice (`LISTENING`):** Nghe audio mẫu và làm bài `LISTEN_AND_CHOOSE`, `CONVERSATION_COMPLETION`, `FILL_IN_THE_BLANK`, `DIALOGUE_ORDERING`.
6. **Speaking Practice A–F (`SPEAKING_PRACTICE`):** Tích hợp Practice A (`Listen & Repeat`), B (`Read Aloud`), C (`Vietnamese to English`), D (`Question & Answer`), E (`Role-play` theo lượt rõ mục tiêu), F (`Free Speaking` có đồng hồ đếm thời gian & khung cấu trúc gợi ý), kèm `Shadowing` & `Timed Speaking Challenge`.
7. **Common Mistakes (`COMMON_MISTAKES`):** Chỉ rõ `incorrectEn` → `correctEn` → `naturalEn`, giải thích ngắn gọn lý do bằng tiếng Việt, kèm bài tập `ERROR_CORRECTION` thực hành sửa ngay.
8. **Quick Review (`QUICK_REVIEW`):** Kiểm tra nhanh từ vựng, trắc nghiệm, sắp xếp câu và phản xạ tình huống cuối bài.
9. **Final Speaking Challenge (`FINAL_CHALLENGE`):** Nhiệm vụ tổng hợp có checklist tiêu chí tự đánh giá, bộ đếm giây mục tiêu, chấm 7 chiều và mở khóa bài kế tiếp + cộng điểm thành tích.

---

## 7. Exercise Design & Speaking Assessment Engine (17 Loại Bài Tập & 7 Tiêu Chí)

### 7.1. Hỗ trợ trọn vẹn 17 loại bài tập (`AcademyExerciseType`)

Phân bổ thực tế trong 186 bài tập đã kiểm chứng qua `AcademyContentAndEngineTest`:

| # | Exercise Type | Số lượng | Cơ chế đánh giá (`AssessmentMethod`) |
|---|---|---:|---|
| 1 | `MULTIPLE_CHOICE` | 17 | `OBJECTIVE_KEY` |
| 2 | `FILL_IN_THE_BLANK` | 15 | `OBJECTIVE_KEY` (hỗ trợ nhiều đáp án chấp nhận) |
| 3 | `SENTENCE_ORDERING` | 14 | `OBJECTIVE_KEY` (tính % đúng từng vị trí + chỉ rõ vị trí lệch) |
| 4 | `LISTEN_AND_CHOOSE` | 14 | `OBJECTIVE_KEY` |
| 5 | `LISTEN_AND_REPEAT` (Practice A) | 6 | `ASR_IPA_ALIGNMENT` |
| 6 | `READ_ALOUD` (Practice B) | 14 | `ASR_IPA_ALIGNMENT` |
| 7 | `TRANSLATION_PRACTICE` (Practice C) | 11 | `ASR_IPA_ALIGNMENT` + `HEURISTIC_RUBRIC` (không ép 1 chuỗi cứng) |
| 8 | `QUESTION_AND_ANSWER` (Practice D) | 14 | `ASR_IPA_ALIGNMENT` + `HEURISTIC_RUBRIC` |
| 9 | `CONVERSATION_COMPLETION` | 4 | `OBJECTIVE_KEY` |
| 10 | `DIALOGUE_ORDERING` | 3 | `OBJECTIVE_KEY` |
| 11 | `ROLE_PLAY` (Practice E) | 14 | `ASR_IPA_ALIGNMENT` + `HEURISTIC_RUBRIC` + `SELF_ASSESSMENT` |
| 12 | `FREE_SPEAKING` (Practice F) | 10 | `ASR_IPA_ALIGNMENT` + `HEURISTIC_RUBRIC` + `SELF_ASSESSMENT` |
| 13 | `SITUATION_RESPONSE` | 9 | `ASR_IPA_ALIGNMENT` + `HEURISTIC_RUBRIC` |
| 14 | `VOCABULARY_IN_CONTEXT` | 15 | `OBJECTIVE_KEY` |
| 15 | `ERROR_CORRECTION` | 14 | `HEURISTIC_RUBRIC` (phát hiện & chặn lặp lại câu Vietlish sai) |
| 16 | `SHADOWING` | 8 | `ASR_IPA_ALIGNMENT` |
| 17 | `TIMED_SPEAKING_CHALLENGE` | 4 (+14 Final) | `ASR_IPA_ALIGNMENT` + `HEURISTIC_RUBRIC` + `SELF_ASSESSMENT` |

### 7.2. Đánh giá 7 chiều (`SevenDimensionScore`) & Phát hiện lỗi Vietlish
- Chấm 7 chiều: **Fluency, Pronunciation, Vocabulary, Grammar, Coherence, Task Achievement, Naturalness**, gắn nhãn `methodsUsed` rõ ràng để người học biết điểm nào đến từ đáp án chuẩn, ASR+IPA, rubric từ khóa/từ nối, hay tự kiểm tra.
- Chặn các mẫu *Vietlish* điển hình trong `AcademyAssessmentEngine.detectVietlishOrMechanical`: *"I very like/want"*, *"discuss about"*, *"explain me"*, *"more better"*, *"according to me"*, *"I am agree"*, *"thank you very much for listen"*, kèm câu thay thế tự nhiên (`naturalSuggestionEn`) và gợi ý ý bị thiếu (`missedConceptHintsVi`).

---

## 8. Local Data Architecture (Kiến trúc Dữ liệu Local-First)

- **Tách biệt nội dung học tập và trạng thái người học:**
  - **Nội dung tĩnh (Read-only Content Assets):** Đặt trong `app/src/main/assets/academy/`:
    - `curriculum_index.json` (7 level specs, 25 topics, 14 lesson summaries).
    - `lessons_foundation_elementary.json` (L1–L2).
    - `lessons_preint_intermediate.json` (L3–L4).
    - `lessons_upper_advanced_proficient.json` (L5–L7).
    - Quản lý bởi `AcademyRepository.kt` với double-checked locking `Mutex` + `Dispatchers.IO` + `ConcurrentHashMap`.
  - **Trạng thái người học (Persistent User State):** `AcademyProgressState` lưu trong `speakflow_progress` DataStore (`ProgressRepository.kt`, key `academy_progress_json`, kèm key phục hồi `academy_progress_json_corrupt` nếu JSON bị hỏng).
- **Tương thích ngược Sao lưu cá nhân (`PersonalBackupBundle`):**
  - Nâng `CURRENT_SCHEMA_VERSION = 2` trong `Models.kt`, thêm `val academyProgress: AcademyProgressState? = null`.
  - Bản backup v1 (kể cả thiếu `schemaVersion` và `academyProgress`) vẫn khôi phục hoàn toàn không lỗi, được kiểm chứng bằng unit test.

---

## 9. Feature Implementation (Triển khai Logic & UI)

- `AcademyModels.kt` (**New**): Toàn bộ domain model `@Serializable`.
- `AcademyAssessmentEngine.kt` (**New**): `AcademyAssessmentEngine` (17 dạng bài + Final Challenge + Vietlish detector) & `AcademyRecommendationEngine` (gợi ý học dở, ôn đến hạn, luyện chiều yếu, nâng cấp level).
- `AcademyRepository.kt` (**New**): Nạp chỉ mục & bundle theo nhu cầu, (từ 2026-12-15 không còn kiểm tra mở khóa: `isLessonUnlocked` đã bỏ, trường `unlockAllLessons` chỉ giữ để tương thích dữ liệu cũ).
- `ProgressRepository.kt` (**Enhanced**): Bổ sung `academyStateFlow`, pure reducers (`recordLessonSectionVisit`, `recordAcademyExerciseAttempt`, `completeAcademyLesson`, `markReviewItemPracticed`, `evaluateAcademyAchievements`), tracking chuỗi ngày & thời gian luyện hàng tuần.
- `AcademyViewModel.kt` (**New**): Điều phối trạng thái lộ trình 350–990, học 9 bước, phát audio hội thoại đa nhân vật bằng TTS hoặc `AssetAudioPlayer`, thu âm/STT & nghe lại giọng mình (`AudioRecorderPlayer`), đồng hồ đếm ngược cho Free Speaking / Final Challenge, và hàng đợi Review.

---

## 10. UI/UX Integration (Tích hợp Giao diện Tự nhiên)

- **4 tab điều hướng chính** trong `MainActivity.kt` (từ 2026-12-15): `Học`, `Nói nhanh`, `Trò chuyện`, `Tôi`. `Sổ lỗi phát âm` và `Mô hình AI và sao lưu` là trang con mở từ tab `Tôi` (có nút quay lại).
- **`HomeScreen.kt` (tab `Học`):** dải thống kê gọn, rồi lộ trình học (`AcademyRoadmapSection.kt`): thẻ "Tiếp tục học", bộ chọn 3 nhóm **Cơ bản / Trung cấp / Nâng cao** (`LevelGroup`, gộp 7 mức bên trong), danh sách bài của nhóm. **Mọi bài đều mở sẵn**, không còn khóa và không còn công tắc mở khóa.
- **`MainTabScreens.kt`:** `QuickSpeakScreen` (tab `Nói nhanh`: `Tình huống` + `Khóa Speak Now`, tình huống nằm ở `ScenarioLibraryScreen` trong `HomeScreen.kt`) và `MeScreen` (tab `Tôi`: Tiến độ học, Ôn tập, Sổ lỗi phát âm, Mô hình AI và sao lưu; chấm báo trên tab khi có mục ôn đến hạn).
- **3 màn hình Academy chuyên sâu mới trong `NavHost`:**
  1. `academy/lesson/{lessonId}` → `AcademyLessonScreen.kt`: Thanh bước 1→9, audio nghe chậm/chuẩn, thẻ tương tác 17 loại bài tập (`AcademyExerciseComponents.kt`), nút mic ghi âm + nghe lại giọng mình, bảng điểm 7 chiều.
  2. `academy/review` → `AcademyReviewAndProgressScreens.kt` (`ReviewCenterScreen`): Ôn tập mẫu câu, từ vựng, lỗi người Việt và câu từng dưới 70 điểm theo lịch lặp lại ngắt quãng.
  3. `academy/progress` → `AcademyReviewAndProgressScreens.kt` (`LearningProgressScreen`): Dashboard 7 chiều năng lực, tổng thời gian tuần/tổng, số lượt luyện nói, từ/mẫu câu đã nắm, và huy hiệu thành tích.

---

## 11. Testing Results (Kết quả Kiểm thử Thực tế)

Kiểm thử chạy sau lần chỉnh sửa cuối cùng bằng Gradle 8.5 (`testDebugUnitTest assembleDebug --no-daemon`):

| Test Suite | Tests | Passed | Failed / Skipped | Trạng thái & Phạm vi xác minh |
|---|---:|---:|---:|---|
| `AcademyContentAndEngineTest` (**New**) | 4 | 4 | 0 / 0 | Parse index + 3 bundle; xác minh 7 levels, 25 topics, 14 lessons, 186 exercises phủ đủ 17 `AcademyExerciseType`; chấm MCQ/Fill/Ordering partial credit/Shadowing/ErrorCorrection/FinalChallenge; reducers, spaced review, recommendations & backward-compat Backup v1→v2 |
| `PronunciationAnalyzerTest` (`Existing`) | 4 | 4 | 0 / 0 | Không regression thuật toán căn chỉnh phát âm & IPA |
| `PhonemeAndRoleplayTest` (`Existing`) | 4 | 4 | 0 / 0 | Không regression từ điển âm vị & roleplay |
| `ProgressAndLlmParsingTest` (`Existing`) | 5 | 5 | 0 / 0 | Không regression lưu tiến độ cũ & parse phản hồi LLM |
| `SpeakNowContentTest` (`Existing`) | 11 | 11 | 0 / 0 | Không regression khóa học SpeakNow / audio & video local |
| **Tổng cộng** | **28** | **28** | **0 / 0** | **`BUILD SUCCESSFUL`** |

- **Debug APK Output:** `app/build/outputs/apk/debug/app-debug.apk` — kích thước `337,591,152` bytes (~321.9 MB), đóng gói thành công không lỗi.
- **Lưu ý phạm vi:** Hiện đã verify đầy đủ trên JVM unit test + build APK Android (`compileDebugKotlin` & `assembleDebug`). Chưa chạy Instrumented UI test trên thiết bị/emulator vật lý trong phiên này (xem mục 14).

---

## 12. List of Completed Features (Danh sách Tính năng theo Trạng thái)

| Hạng mục / Tính năng | Vị trí mã nguồn / dữ liệu | Trạng thái |
|---|---|---|
| Hệ thống tình huống nhanh (Đời thường, Công sở, IT, Thu mua) + Custom Scenario | `HomeScreen.kt`, `CurriculumRepository.kt`, `CustomScenarioRepository.kt` | **Existing** |
| Giáo trình audio/video đóng gói (`Speak Now`, `Workplace`, `Speaking Naturally`) | `SpeakNowScreens.kt`, `SpeakNowRepository.kt` | **Existing** |
| Hội thoại tự do AI Offline, Sổ lỗi IPA & Quản lý tải Sherpa-ONNX / Gemma | `FreeChatScreen.kt`, `PronunciationBankScreen.kt`, `ModelManagerScreen.kt` | **Existing** |
| Sao lưu / Khôi phục JSON cá nhân qua SAF (`PersonalBackupBundle` schema v1 → v2) | `Models.kt`, `CustomScenarioRepository.kt`, `SpeakFlowViewModel.kt` | **Enhanced** |
| Kho lưu trữ DataStore local `speakflow_progress` bổ sung trạng thái Speaking Academy | `ProgressRepository.kt` | **Enhanced** |
| Màn hình `HomeScreen` tích hợp `Lộ trình 350–990` song song `Tình huống nhanh` | `HomeScreen.kt`, `AcademyRoadmapSection.kt`, `MainActivity.kt` | **Enhanced** |
| Hệ thống phân tầng 7 level TOEIC 350–990 & 25 Topic (5 Trụ cột) | `AcademyModels.kt`, `assets/academy/curriculum_index.json` | **New** |
| 14 bài học Speaking hoàn chỉnh 9 bước (56 mẫu câu, 56 từ vựng, 18 lỗi người Việt, 14 Final Challenges) | `assets/academy/lessons_*.json`, `tools/academy/*.mjs` | **New** |
| Hệ thống bài tập 17 dạng & 186 bài tập tái sử dụng + Practice A–F | `AcademyExerciseComponents.kt`, `AcademyAssessmentEngine.kt` | **New** |
| Chấm điểm 7 chiều + 4 phương pháp đánh giá minh bạch + Bắt lỗi Vietlish | `AcademyAssessmentEngine.kt` | **New** |
| Màn hình học tương tác 9 bước, audio TTS/asset, mic thu âm & nghe lại giọng | `AcademyLessonScreen.kt`, `AcademyViewModel.kt` | **New** |
| Trung tâm ôn tập (Spaced Review 1–3–7–14 ngày) & Báo cáo tiến độ 7 chiều | `AcademyReviewAndProgressScreens.kt` | **New** |
| Bộ đề xuất bài học thích ứng (`AcademyRecommendationEngine`) & Huy hiệu | `AcademyAssessmentEngine.kt`, `ProgressRepository.kt` | **New** |

---

## 13. List of Remaining Features (`Planned`)

| Hạng mục | Trạng thái | Ghi chú kỹ thuật |
|---|---|---|
| Mở rộng thêm bài học cho 11 Topic còn lại (ví dụ: `T_TRAVEL_HOTELS`, `T_HEALTH_LIFESTYLE`, `T_TECH_EXPLANATION`, `T_SALARY_CAREER`, `T_BUSINESS_PROCESS`, v.v.) | **Planned** | Chỉ cần thêm dữ liệu JSON theo `tools/academy/` và cập nhật `curriculum_index.json`, không cần sửa code Kotlin |
| Audio thu âm bản xứ chất lượng phòng thu (.ogg/.m4a) gắn vào `audioAssetPath` cho hội thoại mẫu | **Planned** | Schema `AcademyDialogueLine.audioAssetPath` và logic `AssetAudioPlayer` trong `AcademyViewModel` đã nối sẵn, tự động ưu tiên file audio nếu có và fallback về TTS nếu `null` |
| Đánh giá phát âm từng âm vị mức acoustic (forced alignment model chuyên biệt) | **Planned** | Hiện tại sử dụng đối chiếu từ/IPA qua STT + từ điển âm vị (`ASR_IPA_ALIGNMENT`); có thể thay thế tại một điểm duy nhất trong `PronunciationAnalyzer` |

---

## 14. Future Improvement Roadmap (Lộ trình phát triển tiếp theo)

1. **Ngắn hạn (1–2 tuần):** Chạy kiểm thử thủ công/UI trực tiếp trên thiết bị Android thật (`app-debug.apk`) để tinh chỉnh UX mic + Piper TTS tốc độ chậm/vừa cho từng level.
2. **Trung hạn (1 tháng):** Hoàn thiện bộ 11 topic `Planned` bằng bộ script `tools/academy/*.mjs` để nâng tổng lên 25–35 bài học đầy đủ trên cả 7 tầng TOEIC 350–990.
3. **Dài hạn:** Thu âm đóng gói cặp audio bản xứ cho các hội thoại cốt lõi ở level Foundation–Intermediate và kết nối model chấm phát âm từng âm vị offline khi thiết bị đủ cấu hình.

---

## 15. Cập nhật giao diện phẳng và điều hướng (2026-12-15, chưa build/chạy thử)

**Giao diện phẳng.** Nền trắng, thẻ nền xám nhạt `FlatSurface` (`#F1F5F9`), bỏ viền 1dp và bóng đổ. Chỉ giữ viền cho trạng thái đang chọn. `Theme.kt` thêm `Shapes` (8/12/16dp), `flatTextFieldColors()` và `FlatFieldShape`; `OutlinedButton` đổi thành `FilledTonalButton`, `OutlinedTextField` đổi thành `TextField` nền xám.

**Điều hướng.** 4 tab (`Học`, `Nói nhanh`, `Trò chuyện`, `Tôi`), xem §10. Thanh trên chỉ ghi "SpeakFlow" (bỏ dòng phiên bản; phiên bản vẫn xem được trong menu cài đặt, mục "Cập nhật ứng dụng").

**Trình độ.** 7 mức (`SpeakingLevelId`) giữ nguyên trong dữ liệu, hiển thị theo 3 nhóm `LevelGroup`: Cơ bản (Foundation, Elementary), Trung cấp (Pre-Intermediate, Intermediate), Nâng cao (Upper-Intermediate, Advanced, Proficient). `SpeakingLevelId.shortTitle` giờ là tên nhóm tiếng Việt. Giao diện không còn nhắc TOEIC, CEFR hay B1/B2/C1. Chọn một nhóm sẽ đặt `currentLevel` về mức đầu của nhóm.

**Gợi ý học.** `AcademyRecommendationEngine` tính "bài tiếp theo" trên cả nhóm; gợi ý lên cấp (`LEVEL_UP_READY`) chỉ xuất hiện khi xong cả nhóm và trỏ tới mức đầu của nhóm kế tiếp. `AcademyContentAndEngineTest` đã sửa theo hành vi này (chưa chạy).

**Trong bài học.** Hàng 9 chip được thay bằng thanh 9 đoạn mảnh (`LessonStepBar`) kèm dòng "Bước n/9 · tên bước"; chạm một đoạn để nhảy bước.

**Sửa lỗi cùng đợt (đã mô tả ở các mục trên):** kịch bản backup rỗng hoặc trùng ID bị lọc khi nhập và khi đọc (`sanitizeScenarios`, test `BackupImportTest`); `startRecording()` thất bại thì báo lỗi thay vì báo đang ghi; audio lỗi tự chuyển sang TTS.

**Chưa làm:** build và chạy thử trên máy thật (môi trường này không có Android SDK); nâng `version.json`.

---

## 16. Gói 300 tình huống mở rộng (2026-12-16, chưa build/chạy thử)

**Phạm vi.** 150 tình huống tab "Nói nhanh" và 150 bài tab "Học", mỗi tab 50 cho mỗi nhóm Cơ bản, Trung cấp, Nâng cao. Hai bộ khác nhau hoàn toàn về tên và bối cảnh (có test đối chiếu tên). Chủ đề: công sở, kinh doanh/thương mại/IT, du lịch, giao tiếp xã hội, tình yêu, gia đình hiện đại. Mỗi tình huống ghi 3 biến của ma trận (bối cảnh, thái độ đối phương, mục tiêu giao tiếp).

**Nói nhanh.** `assets/scenarios/speaknow_pack.json` (150 tình huống: `nn_b01..50`, `nn_i01..50`, `nn_a01..50`). `ScenarioPackRepository` nạp file khi app khởi động (`SpeakFlowApp`) và `CurriculumRepository.scenarios` = tình huống có sẵn + gói này. Thêm danh mục `BUSINESS`, `TRAVEL`, `SOCIAL`, `LOVE`, `FAMILY`, cấp `A2_BASIC` và thuộc tính `DifficultyLevel.group`. Thư viện tình huống có bộ chọn Tất cả/Cơ bản/Trung cấp/Nâng cao và chip cho mọi chủ đề.

**Học.** 6 file `assets/academy/lessons_pack_{basic,mid,adv}_{1,2}.json` (150 bài `PK_B01..50`, `PK_M01..50`, `PK_A01..50`) và `curriculum_index.json` có thêm 6 chủ đề `T_PK_*`. Phân bổ mức: Cơ bản 25 Foundation + 25 Elementary; Trung cấp 25 Pre-Intermediate + 25 Intermediate; Nâng cao 17 Upper-Intermediate + 17 Advanced + 16 Proficient. Bài rút gọn nhưng đủ 9 bước và 17 loại bài tập vẫn có mặt trong toàn bộ giáo trình.

**IPA.** Để trống trong file, sinh khi nạp bằng `PhonemeDictionary` (từ điển + quy tắc xấp xỉ), nên đây là phiên âm gần đúng, chưa được người rà soát.

**Cách tái tạo.** Nguồn là 25 file spec gọn trong `tools/content-src/`. Chạy `node tools/build-scenario-packs.js` để dựng lại các asset ở trên (idempotent).

**Test.** `ScenarioPackContentTest` (150 tình huống, 50 mỗi nhóm, IPA được sinh, đáp án nằm trong lựa chọn, tên Học và Nói nhanh không trùng). `AcademyContentAndEngineTest` cập nhật: 31 chủ đề, 175 bài, gợi ý lên nhóm sau khi xong toàn bộ nhóm Cơ bản.

**Chưa làm:** nội dung do AI soạn, chưa có biên tập viên bản ngữ rà soát câu tiếng Anh/Việt; chưa build, chưa chạy test (không có Android SDK); chưa nâng `version.json`.
