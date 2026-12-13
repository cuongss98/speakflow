export const tier3Lessons = [
  // 9. UPPER-INTERMEDIATE (751-850) — L5_U1_DEADLINES_PRIORITIES
  {
    id: "L5_U1_DEADLINES_PRIORITIES",
    topicId: "T_DEADLINES",
    pillarId: "WORKPLACE_ENGLISH",
    levelId: "UPPER_INTERMEDIATE",
    difficulty: 5,
    estimatedMinutes: 12,
    title: "Negotiating Deadlines, Priorities & Pushback",
    subtitleVi: "Đàm phán deadline và từ chối việc gấp theo hướng win-win",
    learningObjectivesVi: [
      "Từ chối hoặc dời deadline gấp một cách chuyên nghiệp mà vẫn giữ thiện cảm",
      "Chuyển cuộc nói chuyện từ 'không làm được' sang 'đánh đổi ưu tiên' (trade-off)",
      "Đàm phán mốc thời gian khả thi gắn liền với bảo vệ chất lượng đầu ra"
    ],
    realLifeScenarioVi: "Quản lý hoặc khách hàng yêu cầu thêm một đầu việc gấp trong khi lịch tuần này của bạn đã kín.",
    expectedSpeakingOutcomeVi: "Thực hiện trôi chảy bài thương lượng deadline 60 giây với đề xuất ưu tiên rõ ràng.",
    warmUp: {
      situationVi: "Chiều thứ Ba, PM nhờ bạn làm gấp một bản phân tích mới cho sáng mai. Bạn đã kín lịch — làm sao từ chối khéo mà vẫn tỏ ra sẵn sàng hợp tác?",
      openQuestionEn: "Hey, the client just requested an urgent cost breakdown. Any chance you could get it to me by 9 AM tomorrow?",
      openQuestionVi: "Này, khách hàng vừa yêu cầu gấp bảng phân tích chi phí. Bạn có kịp gửi cho mình trước 9 giờ sáng mai không?",
      sampleAnswerEn: "I'd love to help, though my plate is pretty full with the Q3 audit until Thursday. If this takes priority, should I pause the audit first?",
      sampleAnswerVi: "Mình rất muốn hỗ trợ, nhưng lịch mình đang kín với phần kiểm tra Q3 tới thứ Năm. Nếu việc này ưu tiên hơn, mình tạm dừng phần Q3 lại trước nhé?",
      activationPromptsEn: [
        "My plate is pretty full until...",
        "Which of my current tasks should I deprioritize?",
        "A more realistic timeline would be..."
      ],
      miniDialogue: [
        { speaker: "PM", english: "Can you squeeze this deck in before 5 PM?", vietnamese: "Bạn nhét thêm bộ slide này làm trước 5 giờ chiều kịp không?" },
        { speaker: "An", english: "Five PM is pretty tight given the supplier call at three. Could I send a clean draft by noon tomorrow instead?", vietnamese: "5 giờ hơi căng vì 3 giờ mình có cuộc gọi nhà cung cấp. Trưa mai mình gửi bản nháp sạch sẽ được không?" }
      ]
    },
    expressions: [
      {
        id: "exp_l5_u1_1",
        english: "I'd love to help with this, though my plate is pretty full until Thursday.",
        ipa: "/aɪd lʌv tə help wɪð ðɪs ðoʊ maɪ pleɪt ɪz ˈprɪti fʊl ənˈtɪl ˈθɜːrzdeɪ/",
        vietnamese: "Mình rất muốn hỗ trợ việc này, tuy nhiên lịch mình đang khá kín cho đến thứ Năm.",
        contextVi: "Cách từ chối mềm cực chuẩn thay cho 'I am too busy' hay 'I cannot do it'.",
        exampleEn: "I'd be happy to jump on that, though my plate is pretty full until Friday morning.",
        exampleVi: "Mình rất sẵn lòng nhận việc đó, nhưng lịch mình kín tới tận sáng thứ Sáu.",
        alternatives: [
          "I'm a bit stretched thin right now with...",
          "Given my current workload, tomorrow morning is quite tight."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Phân biệt âm /ð/ (this, though) và /θ/ (Thursday)."
      },
      {
        id: "exp_l5_u1_2",
        english: "If this is top priority, which of my current tasks should I deprioritize?",
        ipa: "/ɪf ðɪs ɪz tɑːp praɪˈɔːrəti wɪtʃ əv maɪ ˈkɜːrənt tæsks ʃʊd aɪ ˌdiːpraɪˈɔːrətaɪz/",
        vietnamese: "Nếu đây là ưu tiên hàng đầu, mình nên lùi đầu việc hiện tại nào lại nhỉ?",
        contextVi: "Chuyển quyền lựa chọn ưu tiên lại cho quản lý thay vì ôm hết rồi làm ẩu.",
        exampleEn: "I can definitely take this on today—just let me know which deliverable we should push to Monday.",
        exampleVi: "Mình hoàn toàn nhận làm hôm nay được — chỉ cần báo mình nên dời hạng mục nào sang thứ Hai nhé.",
        alternatives: [
          "What would you like me to put on hold to make room for this?",
          "How should we rank this against the Q3 report?"
        ],
        register: "FORMAL",
        pronunciationTipVi: "Bật rõ cụm đuôi /sks/ ở 'tasks' và nhấn đúng 'pri-OR-ity'."
      },
      {
        id: "exp_l5_u1_3",
        english: "To keep quality high, a more realistic timeline would be Thursday afternoon.",
        ipa: "/tə kiːp ˈkwɑːləti haɪ ə mɔːr ˌriːəˈlɪstɪk ˈtaɪmlaɪn wʊd bi ˈθɜːrzdeɪ ˌæftərˈnuːn/",
        vietnamese: "Để giữ chất lượng tốt, mốc thời gian khả thi hơn sẽ là chiều thứ Năm.",
        contextVi: "Gắn lý do dời hạn vào 'chất lượng cho sếp/khách hàng' khiến đối phương khó lòng bác bỏ.",
        exampleEn: "To make sure the numbers are 100% accurate, a realistic deadline is Friday noon.",
        exampleVi: "Để đảm bảo số liệu chuẩn 100%, hạn khả thi là trưa thứ Sáu.",
        alternatives: [
          "Thursday afternoon is much more doable without rushing.",
          "If we want zero errors, I'd recommend aiming for Thursday."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nhấn âm 1 ở 'QUAL-ity' (/ˈkwɑːləti/) và âm 3 ở 'rea-LIS-tic'."
      },
      {
        id: "exp_l5_u1_4",
        english: "If we can't move the deadline, we could trim the scope to core metrics only.",
        ipa: "/ɪf wi kænt muːv ðə ˈdedlaɪn wi kʊd trɪm ðə skoʊp tə kɔːr ˈmetrɪks ˈoʊnli/",
        vietnamese: "Nếu không dời được hạn, chúng ta có thể thu gọn phạm vi chỉ giữ các chỉ số cốt lõi.",
        contextVi: "Đề xuất giải pháp dung hòa (cố định thời gian -> cắt bớt phạm vi) thay vì nói không.",
        exampleEn: "We can hit Friday if we trim the scope to phase-one items first.",
        exampleVi: "Tụi mình kịp thứ Sáu nếu thu gọn phạm vi tập trung vào giai đoạn 1 trước.",
        alternatives: [
          "What if I send an executive summary tomorrow and the full breakdown on Friday?",
          "We can meet the deadline by focusing purely on the essentials."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Bật đuôi /p/ ở 'scope' và /s/ ở 'metrics'."
      }
    ],
    vocabulary: [
      {
        id: "voc_l5_u1_1",
        phrase: "on my plate / plate is full",
        ipa: "/maɪ pleɪt ɪz fʊl/",
        meaningVi: "lịch việc đang kín, ôm nhiều việc",
        exampleEn: "I already have three client audits on my plate this week.",
        exampleVi: "Tuần này mình đã ôm sẵn 3 đợt kiểm toán khách hàng rồi.",
        collocations: ["have a lot on my plate", "take something off someone's plate"],
        vietnameseMistakeVi: "Tự nhiên hơn rất nhiều so với 'I have too many jobs'."
      },
      {
        id: "voc_l5_u1_2",
        phrase: "deprioritize",
        ipa: "/ˌdiːpraɪˈɔːrətaɪz/",
        meaningVi: "giảm mức ưu tiên / lùi lại sau",
        exampleEn: "Which feature can we deprioritize to protect Friday's launch?",
        exampleVi: "Mình có thể lùi tính năng nào lại để bảo vệ lịch ra mắt thứ Sáu?",
        collocations: ["deprioritize a task", "put on the back burner"],
        vietnameseMistakeVi: "Động từ rất đắt giá khi đàm phán khối lượng công việc."
      },
      {
        id: "voc_l5_u1_3",
        phrase: "trade-off",
        ipa: "/ˈtreɪd ɔːf/",
        meaningVi: "sự đánh đổi (được cái này thì lùi cái kia)",
        exampleEn: "Let's be clear about the trade-off between speed and thoroughness.",
        exampleVi: "Mình cần rõ ràng về sự đánh đổi giữa tốc độ và độ kỹ lưỡng.",
        collocations: ["a clear trade-off", "weigh the trade-offs"],
        vietnameseMistakeVi: "Đọc nối nhẹ /ˈtreɪdɔːf/."
      },
      {
        id: "voc_l5_u1_4",
        phrase: "bandwidth",
        ipa: "/ˈbændwɪdθ/",
        meaningVi: "quỹ thời gian & sức lực còn trống để nhận thêm việc",
        exampleEn: "I don't have the bandwidth to take on another project until May.",
        exampleVi: "Tôi không đủ quỹ thời gian để nhận thêm dự án mới cho đến tháng 5.",
        collocations: ["have the bandwidth", "limited bandwidth"],
        vietnameseMistakeVi: "Âm cuối /θ/ nhẹ trong '-width'."
      }
    ],
    modelDialogue: {
      contextVi: "PM (Mark) yêu cầu Bảo hoàn thành gấp bản đề xuất cho khách hàng trong ngày mai, dù Bảo đang xử lý báo cáo quý.",
      characters: ["Mark", "Bao"],
      lines: [
        { speaker: "Mark", english: "Hey Bao, sorry for the short notice—the client wants a revised proposal by 10 AM tomorrow. Can you turn it around?", vietnamese: "Này Bảo, xin lỗi báo gấp — khách hàng muốn bản đề xuất chỉnh sửa trước 10 giờ sáng mai. Bạn xoay kịp không?" },
        { speaker: "Bao", english: "I'd love to help with this, Mark, though my plate is pretty full wrapping up the Q3 report today.", vietnamese: "Mình rất muốn hỗ trợ việc này, Mark, nhưng hôm nay lịch mình khá kín để chốt báo cáo Q3." },
        { speaker: "Mark", english: "I hear you. The thing is, the client's VP is flying out tomorrow afternoon.", vietnamese: "Mình hiểu. Vấn đề là phó chủ tịch bên khách hàng chiều mai bay rồi." },
        { speaker: "Bao", english: "Makes sense. If this is top priority, which of my current tasks would you like me to deprioritize? Or if we keep the Q3 report on track, a more realistic timeline for the full proposal is Thursday at 2 PM.", vietnamese: "Hợp lý. Nếu đây là ưu tiên số 1, bạn muốn mình lùi đầu việc nào lại? Còn nếu giữ đúng tiến độ Q3, mốc khả thi cho bản đầy đủ là 2 giờ chiều thứ Năm." },
        { speaker: "Mark", english: "We really can't delay the Q3 report either.", vietnamese: "Báo cáo Q3 cũng không thể trễ được." },
        { speaker: "Bao", english: "In that case, if we can't move tomorrow's 10 AM meeting, we could trim the scope: I'll send a crisp two-page pricing summary tonight so they have what they need for the flight, and deliver the detailed appendix on Thursday.", vietnamese: "Vậy nếu không dời được buổi 10 giờ sáng mai, tụi mình thu gọn phạm vi nhé: tối nay mình gửi bản tóm tắt giá 2 trang gọn để họ kịp mang theo chuyến bay, còn phụ lục chi tiết gửi vào thứ Năm." },
        { speaker: "Mark", english: "Oh, that's brilliant! Send me the summary by 7 PM if you can.", vietnamese: "Ồ quá tuyệt! Gửi mình bản tóm tắt trước 7 giờ tối nếu được nhé." }
      ],
      importantExpressions: [
        "my plate is pretty full...",
        "which of my current tasks would you like me to deprioritize?",
        "a more realistic timeline would be...",
        "we could trim the scope..."
      ],
      naturalAlternatives: [
        "turn it around -> get it done quickly",
        "short notice -> last-minute request"
      ],
      naturalnessNotesVi: [
        "Khi cả 2 việc đều không dời được, chiến thuật tách thành 'bản tóm tắt gấp + bản đầy đủ sau' luôn giúp bạn ghi điểm cực cao."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l5_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu thương lượng và xác định giải pháp người nói đề xuất:",
        difficulty: 5,
        promptEn: "How does the speaker propose meeting tomorrow's tight deadline?",
        audioTextEn: "Tomorrow morning is tough with the full package, though we can hit 9 AM if we trim the scope to the core pricing summary and send the appendix Friday.",
        options: [
          "Deliver the core summary at 9 AM and the appendix on Friday",
          "Refuse to deliver anything tomorrow",
          "Ask the client to write the summary themselves",
          "Skip quality checking altogether"
        ],
        expectedAnswer: "Deliver the core summary at 9 AM and the appendix on Friday",
        explanationVi: "Chú ý kỹ thuật chia giai đoạn: core summary trước, appendix sau."
      },
      {
        id: "ex_l5_u1_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 từ phù hợp với nghĩa 'giảm mức ưu tiên':",
        promptEn: "If this is urgent, which current task should I _____?",
        audioTextEn: "If this is urgent, which current task should I deprioritize?",
        expectedAnswer: "deprioritize",
        alternativeAnswers: ["pause", "postpone"],
        explanationVi: "'deprioritize' là từ chuẩn khi thương lượng lại danh sách ưu tiên."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l5_u1_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing theo nhịp đàm phán bình tĩnh, chắc chắn:",
        difficulty: 5,
        promptEn: "I'd love to help with this, though my plate is pretty full until Thursday.",
        promptVi: "Mình rất muốn hỗ trợ việc này, tuy nhiên lịch mình đang khá kín cho đến thứ Năm.",
        audioTextEn: "I'd love to help with this, though my plate is pretty full until Thursday.",
        expectedAnswer: "I'd love to help with this, though my plate is pretty full until Thursday.",
        explanationVi: "Chú ý phát âm rõ bộ âm TH ở 'with', 'this', 'though', 'Thursday'."
      },
      {
        id: "ex_l5_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu hỏi đánh đổi ưu tiên với giọng hợp tác:",
        difficulty: 5,
        promptEn: "If this is top priority, which of my current tasks would you like me to deprioritize?",
        promptVi: "Nếu đây là ưu tiên hàng đầu, anh/chị muốn em lùi đầu việc hiện tại nào lại ạ?",
        audioTextEn: "If this is top priority, which of my current tasks would you like me to deprioritize?",
        expectedAnswer: "If this is top priority, which of my current tasks would you like me to deprioritize?",
        explanationVi: "Bật rõ âm /sks/ trong 'tasks'."
      },
      {
        id: "ex_l5_u1_spk_c",
        type: "SITUATION_RESPONSE",
        practiceTag: "Practice C",
        instructionVi: "Đáp lại yêu cầu gấp mà không nói 'I can't':",
        difficulty: 5,
        promptVi: "Sếp hỏi: 'Làm xong báo cáo 20 trang này trước 5 giờ chiều nay nhé?' (lúc này đã 2 giờ chiều và bạn còn 2 cuộc họp). Hãy thương lượng khéo.",
        expectedAnswer: "I'd love to get this over to you quickly, though 5 PM is tight with two afternoon meetings. To keep quality high, could I send a two-page executive summary by 5 PM and the full 20-page deck tomorrow morning?",
        alternativeAnswers: [
          "My plate is pretty full this afternoon, so a more realistic timeline for the full report is tomorrow morning. Or if 5 PM is fixed, I can trim the scope to key highlights first."
        ],
        requiredKeywordGroups: [["tight", "full", "meetings", "bandwidth"], ["quality", "realistic", "summary", "scope", "tomorrow"]],
        mechanicalVietlishExample: "No boss, I cannot do 20 pages in 3 hours, too busy.",
        explanationVi: "Công thức: Sẵn lòng -> Nêu giới hạn thực tế -> Đưa 2 phương án trade-off."
      },
      {
        id: "ex_l5_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Trả lời câu hỏi khi bị hỏi về thời gian khả thi:",
        difficulty: 5,
        promptEn: "Why do you need until Thursday afternoon instead of tomorrow morning?",
        promptVi: "Tại sao bạn lại cần tới chiều thứ Năm thay vì sáng mai?",
        audioTextEn: "Why do you need until Thursday afternoon instead of tomorrow morning?",
        expectedAnswer: "To keep the quality high, I need time to cross-check the vendor figures and align with finance—a rushed version might lead to pricing errors.",
        alternativeAnswers: [
          "Tomorrow morning doesn't leave enough bandwidth for proper review; Thursday afternoon ensures accurate numbers without delaying my other deliverables."
        ],
        requiredKeywordGroups: [["quality", "accurate", "check", "review", "errors"], ["bandwidth", "time", "thursday", "align", "deliverables"]],
        explanationVi: "Gắn lý do trực tiếp vào lợi ích bảo vệ chất lượng và tránh rủi ro sai sót."
      },
      {
        id: "ex_l5_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai thương lượng deadline với Project Manager:",
        difficulty: 5,
        rolePlayRoleVi: "Chuyên viên phụ trách chính",
        rolePlayPartnerVi: "Elena (Project Manager)",
        rolePlayObjectiveVi: "Thương lượng dời hạn hoặc thu gọn phạm vi để giữ chất lượng công việc.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hey, we just got a last-minute request to add three new charts to tomorrow's client deck. Can you fit them in?",
            partnerLineVi: "Này, mình vừa nhận yêu cầu phút chót thêm 3 biểu đồ mới vào slide khách hàng ngày mai. Bạn nhét kịp không?",
            learnerGoalVi: "Nêu lịch đang kín và hỏi đánh đổi ưu tiên hoặc đề xuất mốc khả thi.",
            suggestedEn: "I'd love to add those, though my plate is pretty full tonight. Which existing task should I deprioritize, or could we aim for Thursday noon to keep quality high?",
            expectedKeywords: ["plate", "full", "bandwidth", "deprioritize", "priority", "quality", "realistic", "thursday"]
          },
          {
            partnerLineEn: "Unfortunately the meeting is tomorrow morning, and the other tasks can't move. Any compromise?",
            partnerLineVi: "Tiếc là cuộc họp diễn ra ngay sáng mai, và các việc kia cũng không dời được. Có phương án dung hòa nào không?",
            learnerGoalVi: "Đề xuất cắt gọn phạm vi (trim the scope) — làm 1 biểu đồ quan trọng nhất trước.",
            suggestedEn: "If tomorrow morning is fixed, we could trim the scope: I'll include the top-impact revenue chart for tomorrow and follow up with the other two by Friday.",
            expectedKeywords: ["trim", "scope", "compromise", "one", "core", "summary", "follow up", "friday"]
          }
        ],
        expectedAnswer: "My plate is pretty full; if tomorrow is fixed, we can trim the scope to the key chart now and send the rest Friday.",
        requiredKeywordGroups: [["plate", "full", "deprioritize", "quality"], ["scope", "trim", "chart", "follow up", "core"]]
      },
      {
        id: "ex_l5_u1_spk_f",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Thử thách 60 giây: Đóng vai phản hồi một yêu cầu gấp bất hợp lý bằng 3 bước win-win.",
        difficulty: 5,
        promptEn: "Deliver a calm 60-second response pushing back on an unrealistic deadline: state what's on your plate, explain the trade-off, and offer two clear options.",
        promptVi: "Nói 60 giây từ chối khéo một deadline bất khả thi: nêu việc đang ôm, chỉ ra sự đánh đổi và đưa 2 phương án lựa chọn.",
        suggestedStructureVi: [
          "1. Ghi nhận thiện chí: I'd love to help with this...",
          "2. Nêu thực tế & trade-off: Right now my plate is full with... If we rush...",
          "3. Hai phương án: Option A (deprioritize) vs Option B (trim scope / realistic deadline)"
        ],
        targetDurationSec: 60,
        expectedAnswer: "I'd love to support this initiative, though my plate is completely full until Thursday with the client onboarding launch. If we squeeze in the full audit by tomorrow, the trade-off is rushing data validation and risking errors. So here are two options: Option A, I deprioritize the onboarding checklist and finish the audit tomorrow; or Option B, to keep quality high on both, I send a trimmed summary tomorrow and deliver the complete audit Thursday afternoon.",
        requiredKeywordGroups: [["plate", "full", "bandwidth"], ["trade-off", "quality", "risk"], ["option", "deprioritize", "scope", "timeline"]],
        scoringCriteriaVi: [
          "Không nói 'No, I can't' cộc lốc",
          "Chỉ rõ được trade-off giữa thời gian, phạm vi và chất lượng",
          "Đưa ra ít nhất 2 lựa chọn rõ ràng"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l5_u1_1",
        categoryVi: "Từ chối trực diện gây cảm giác thiếu hợp tác",
        incorrectEn: "I am too busy, I cannot finish before Friday, find someone else.",
        correctEn: "I don't have the bandwidth before Friday without delaying my current tasks.",
        naturalEn: "My plate is pretty full until Friday—if this is top priority, which task should I deprioritize?",
        explanationVi: "Người Việt hay dịch thẳng 'Tôi bận lắm, không làm kịp đâu'. Trong môi trường chuyên nghiệp, luôn nói rõ cái giá phải đánh đổi (trade-off).",
        fixExercise: {
          id: "ex_l5_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Chuyển câu từ chối thô sau sang cách nói win-win:",
          promptEn: "I am too busy now so I cannot do this report before Friday.",
          expectedAnswer: "My plate is pretty full right now, so a more realistic timeline for the report is Friday.",
          alternativeAnswers: ["I don't have the bandwidth right now—if this is top priority, which task should I deprioritize?"],
          requiredKeywordGroups: [["plate", "bandwidth", "tight", "full"], ["realistic", "deprioritize", "priority", "friday"]],
          mechanicalVietlishExample: "I am too busy now so I cannot do this report before Friday.",
          explanationVi: "Thay 'I am too busy' bằng 'my plate is pretty full' / 'limited bandwidth' kèm giải pháp."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l5_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ chuẩn nhất cho 'quỹ thời gian còn trống':",
        promptEn: "I'd love to join that committee, but I simply don't have the _____ this quarter.",
        options: ["bandwidth", "broadband", "wavelength", "handwriting"],
        expectedAnswer: "bandwidth",
        explanationVi: "'have the bandwidth' là cụm cực phổ biến trong công sở hiện đại."
      },
      {
        id: "ex_l5_u1_qr2",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn phương án thương lượng tốt nhất khi cả thời hạn lẫn nguồn lực đều không đổi được:",
        promptEn: "The Friday deadline is immovable, and no extra staff is available. What do you suggest?",
        options: [
          "Trim the scope to core deliverables first and send extras next week.",
          "Promise everything and deliver broken work.",
          "Ignore the manager's message.",
          "Say 'more better do next month'."
        ],
        expectedAnswer: "Trim the scope to core deliverables first and send extras next week.",
        explanationVi: "Thu gọn phạm vi ('trim the scope') là đòn bẩy chuẩn khi deadline cố định."
      },
      {
        id: "ex_l5_u1_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu thương lượng mốc thời gian gắn với chất lượng:",
        orderingItems: ["To keep", "quality high,", "a more realistic timeline", "would be Thursday."],
        expectedAnswer: "To keep quality high, a more realistic timeline would be Thursday.",
        explanationVi: "Đặt lợi ích chất lượng lên đầu câu."
      },
      {
        id: "ex_l5_u1_qr4",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 danh từ (có dấu gạch ngang) mang nghĩa 'sự đánh đổi':",
        promptEn: "Let's discuss the _____ between shipping fast and testing thoroughly.",
        expectedAnswer: "trade-off",
        alternativeAnswers: ["tradeoff"],
        explanationVi: "'trade-off' = sự đánh đổi."
      }
    ],
    finalChallenge: {
      id: "fc_l5_u1",
      scenarioVi: "Khách hàng lớn yêu cầu giao sớm hơn 3 ngày so với kế hoạch, trong khi bạn đang phụ trách một dự án trọng điểm khác.",
      promptEn: "Push back diplomatically: explain what's currently on your plate, highlight the quality trade-off, and propose either reprioritizing tasks or trimming the initial scope.",
      promptVi: "Từ chối khéo yêu cầu giao sớm 3 ngày: nêu lịch đang kín, chỉ ra rủi ro chất lượng nếu làm vội và đề xuất đổi ưu tiên hoặc thu gọn phạm vi ban đầu.",
      targetDurationSec: 60,
      requiredCheckpointsVi: [
        "Thể hiện thiện chí hợp tác",
        "Nêu lịch hiện tại (plate is full / bandwidth)",
        "Chỉ rõ trade-off về chất lượng",
        "Đưa ra phương án đánh đổi cụ thể"
      ],
      requiredKeywordGroups: [["love", "happy", "support"], ["plate", "full", "bandwidth", "tight"], ["quality", "trade-off", "risk", "accurate"], ["deprioritize", "scope", "trim", "realistic"]],
      recommendedExpressions: [
        "I'd love to help with this, though my plate is pretty full...",
        "which of my current tasks should I deprioritize?",
        "To keep quality high, a more realistic timeline would be...",
        "we could trim the scope..."
      ],
      sampleAnswerEn: "I'd love to support this request, though my plate is completely full this week finalizing the Q4 supplier contracts. Moving this up by three days creates a real trade-off: rushing the analysis could cause costly pricing inaccuracies. To keep quality high, I see two solid options—either we deprioritize the secondary contract audit until next week, or we trim the initial scope so I deliver the core executive numbers three days early and send the full appendix on our original schedule.",
      sampleAnswerVi: "Mình rất sẵn lòng hỗ trợ yêu cầu này, nhưng tuần này lịch mình đã kín để chốt hợp đồng nhà cung cấp Q4. Đẩy sớm lên 3 ngày tạo ra một sự đánh đổi thực tế: làm vội phần phân tích có thể dẫn đến sai lệch giá tốn kém. Để giữ chất lượng tốt, mình thấy có 2 phương án: hoặc mình lùi kiểm tra hợp đồng phụ sang tuần sau, hoặc thu gọn phạm vi ban đầu để mình giao bộ số liệu cốt lõi sớm 3 ngày và gửi phụ lục đầy đủ đúng lịch cũ.",
      selfCheckCriteriaVi: [
        "Giữ thái độ hợp tác, không đối đầu",
        "Đủ 2 phương án cụ thể cho người nghe chọn",
        "Nói tự nhiên, nhấn nhá rõ các cụm từ khóa"
      ]
    }
  },

  // 10. UPPER-INTERMEDIATE (751-850) — L5_U2_INTERVIEW_STAR
  {
    id: "L5_U2_INTERVIEW_STAR",
    topicId: "T_INTERVIEW_STAR",
    pillarId: "CAREER_DEVELOPMENT",
    levelId: "UPPER_INTERMEDIATE",
    difficulty: 5,
    estimatedMinutes: 12,
    title: "Job Interview: Achievements & STAR Stories",
    subtitleVi: "Kể thành tựu có số liệu và trả lời phỏng vấn theo mô hình STAR",
    learningObjectivesVi: [
      "Nâng cấp bài tự giới thiệu lên phiên bản phỏng vấn: Hiện tại -> Thành tựu số liệu -> Vì sao chọn vị trí này",
      "Kể câu chuyện vượt thử thách mạch lạc theo khung STAR (Situation - Task - Action - Result)",
      "Nói về điểm yếu một cách thông minh (kèm hành động cải thiện thực tế)"
    ],
    realLifeScenarioVi: "Buổi phỏng vấn vòng chuyên môn bằng tiếng Anh với Hiring Manager nước ngoài.",
    expectedSpeakingOutcomeVi: "Trả lời trôi chảy câu hỏi 'Tell me about a challenge you solved' trong 60 giây theo chuẩn STAR.",
    warmUp: {
      situationVi: "Nhà tuyển dụng mở đầu bằng câu hỏi kinh điển. Thay vì đọc lại từng dòng CV, hãy thử trả lời gọn trong 3 câu!",
      openQuestionEn: "Thanks for joining today! To kick things off, tell me a bit about yourself and what excites you about this role.",
      openQuestionVi: "Cảm ơn bạn đã tham gia hôm nay! Mở đầu nhé, hãy chia sẻ về bản thân và điều khiến bạn hào hứng ở vị trí này.",
      sampleAnswerEn: "Thanks for having me! I've spent the past four years leading operations projects, cutting delivery delays by twenty-five percent. What excites me most here is scaling your regional supply network.",
      sampleAnswerVi: "Cảm ơn anh/chị đã mời em! Em đã có 4 năm dẫn dắt các dự án vận hành, giúp giảm 25% tỷ lệ giao trễ. Điều khiến em hào hứng nhất ở đây là cơ hội mở rộng mạng lưới cung ứng khu vực.",
      activationPromptsEn: [
        "I've spent the past [N] years...",
        "One achievement I'm proud of is...",
        "What excites me most about this role is..."
      ],
      miniDialogue: [
        { speaker: "Interviewer", english: "What would you say is your biggest strength?", vietnamese: "Bạn thấy điểm mạnh lớn nhất của mình là gì?" },
        { speaker: "Nam", english: "Translating messy problems into clear action plans—last quarter that helped my team ship two weeks ahead of schedule.", vietnamese: "Chuyển các vấn đề rối rắm thành kế hoạch hành động rõ ràng — quý trước điều đó giúp team em hoàn thành sớm hơn 2 tuần." }
      ]
    },
    expressions: [
      {
        id: "exp_l5_u2_1",
        english: "I've spent the past four years leading cross-functional projects.",
        ipa: "/aɪv spent ðə pæst fɔːr jɪrz ˈliːdɪŋ krɔːs ˈfʌŋkʃənəl ˈprɑːdʒekts/",
        vietnamese: "Tôi đã có 4 năm dẫn dắt các dự án liên phòng ban.",
        contextVi: "Câu mở đầu tự giới thiệu khi phỏng vấn súc tích, mạnh mẽ hơn 'My name is... I graduated from...'.",
        exampleEn: "I've spent the past five years building backend services for e-commerce platforms.",
        exampleVi: "Tôi đã có 5 năm xây dựng các dịch vụ backend cho nền tảng thương mại điện tử.",
        alternatives: [
          "Over the last four years, I've focused on leading...",
          "My background spans four years in..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Bật đuôi /ts/ rõ trong 'projects' (/ˈprɑːdʒekts/)."
      },
      {
        id: "exp_l5_u2_2",
        english: "Last quarter, we faced a tight deadline with shifting client requirements.",
        ipa: "/læst ˈkwɔːrtər wi feɪst ə taɪt ˈdedlaɪn wɪð ˈʃɪftɪŋ ˈklaɪənt rɪˈkwaɪərmənts/",
        vietnamese: "Quý trước, chúng tôi đối mặt với hạn chót gấp trong khi yêu cầu khách hàng liên tục đổi.",
        contextVi: "Phần S & T (Situation/Task) trong mô hình STAR: nêu bối cảnh thử thách chỉ trong 1 câu.",
        exampleEn: "Six months ago, our primary vendor suddenly cut capacity by thirty percent.",
        exampleVi: "6 tháng trước, nhà cung cấp chính đột ngột cắt giảm 30% công suất.",
        alternatives: [
          "A tough challenge I navigated recently was when...",
          "The situation was that our team had only two weeks to..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Bật /t/ ở 'faced' (/feɪst/) và đuôi /ts/ ở 'requirements'."
      },
      {
        id: "exp_l5_u2_3",
        english: "So I stepped in to align stakeholders and break the work into two phases.",
        ipa: "/soʊ aɪ stept ɪn tə əˈlaɪn ˈsteɪkhoʊldərz ænd breɪk ðə wɜːrk ˈɪntə tuː ˈfeɪzɪz/",
        vietnamese: "Vì vậy tôi đã đứng ra điều phối các bên liên quan và tách công việc thành hai giai đoạn.",
        contextVi: "Phần A (Action) trong STAR: luôn dùng chủ ngữ 'I' để làm nổi bật đóng góp cá nhân của bạn.",
        exampleEn: "To solve it, I set up a daily 10-minute sync and automated our quality checks.",
        exampleVi: "Để giải quyết, tôi thiết lập họp nhanh 10 phút mỗi ngày và tự động hóa bước kiểm tra chất lượng.",
        alternatives: [
          "I took ownership of the issue by...",
          "My approach was to first..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nối 'stepped in' (/steptɪn/), nhấn âm 1 ở 'STAKE-holders'."
      },
      {
        id: "exp_l5_u2_4",
        english: "As a result, we cut delivery time by thirty percent and saved twenty thousand dollars.",
        ipa: "/æz ə rɪˈzʌlt wi kʌt dɪˈlɪvəri taɪm baɪ ˈθɜːrti pərˈsent ænd seɪvd ˈtwenti ˈθaʊzənd ˈdɑːlərz/",
        vietnamese: "Kết quả là chúng tôi rút ngắn thời gian giao hàng 30% và tiết kiệm 20.000 đô la.",
        contextVi: "Phần R (Result) trong STAR: con số cụ thể luôn tạo sức thuyết phục cao gấp nhiều lần tính từ chung chung.",
        exampleEn: "As a result, user sign-ups increased by eighteen percent in the first month.",
        exampleVi: "Kết quả là lượt đăng ký người dùng tăng 18% ngay trong tháng đầu tiên.",
        alternatives: [
          "The outcome was a thirty percent drop in errors.",
          "Ultimately, we hit the deadline with zero critical bugs."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Bật âm /θ/ trong 'thirty' và 'thousand'."
      }
    ],
    vocabulary: [
      {
        id: "voc_l5_u2_1",
        phrase: "cross-functional",
        ipa: "/ˌkrɔːs ˈfʌŋkʃənəl/",
        meaningVi: "liên phòng ban (nhiều bộ phận cùng làm)",
        exampleEn: "I enjoy working in cross-functional teams with product and sales.",
        exampleVi: "Tôi thích làm việc trong các nhóm liên phòng ban cùng sản phẩm và kinh doanh.",
        collocations: ["cross-functional collaboration", "cross-functional project"],
        vietnameseMistakeVi: "Từ khóa cực ghi điểm trong CV & phỏng vấn."
      },
      {
        id: "voc_l5_u2_2",
        phrase: "take ownership of",
        ipa: "/teɪk ˈoʊnərʃɪp ʌv/",
        meaningVi: "chủ động nhận trách nhiệm giải quyết đến cùng",
        exampleEn: "I took ownership of the delayed shipment and coordinated the air-freight fix.",
        exampleVi: "Tôi chủ động nhận trách nhiệm xử lý lô hàng trễ và điều phối chuyển đường bay.",
        collocations: ["take full ownership", "step in and take ownership"],
        vietnameseMistakeVi: "Tự nhiên và mạnh mẽ hơn nhiều so với 'I was very responsible'."
      },
      {
        id: "voc_l5_u2_3",
        phrase: "quantifiable impact",
        ipa: "/ˈkwɑːntɪfaɪəbəl ˈɪmpækt/",
        meaningVi: "tác động / kết quả đo đếm được bằng số liệu",
        exampleEn: "Try to highlight quantifiable impact when describing past roles.",
        exampleVi: "Hãy cố gắng làm nổi bật kết quả đo đếm được khi mô tả công việc cũ.",
        collocations: ["measurable impact", "deliver real impact"],
        vietnameseMistakeVi: "Nhấn âm 1 ở 'IM-pact' khi là danh từ."
      },
      {
        id: "voc_l5_u2_4",
        phrase: "step in",
        ipa: "/step ɪn/",
        meaningVi: "can thiệp / đứng ra hỗ trợ đúng lúc",
        exampleEn: "When our lead was away, I stepped in to run the client workshop.",
        exampleVi: "Khi trưởng nhóm vắng mặt, tôi đứng ra điều phối buổi họp khách hàng.",
        collocations: ["step in to help", "step up and lead"],
        vietnameseMistakeVi: "Nối âm /stepɪn/ tự nhiên."
      }
    ],
    modelDialogue: {
      contextVi: "Nam phỏng vấn vị trí Senior Operations / Project Lead với Hannah (Hiring Manager).",
      characters: ["Hannah", "Nam"],
      lines: [
        { speaker: "Hannah", english: "Thanks for making time today, Nam! To kick things off, could you walk me through your background?", vietnamese: "Cảm ơn Nam đã dành thời gian hôm nay! Mở đầu nhé, bạn giới thiệu tổng quan về kinh nghiệm của mình được không?" },
        { speaker: "Nam", english: "Thanks for having me! I've spent the past four years leading cross-functional projects in e-commerce operations. Most recently, I helped my team cut order processing time by thirty percent. What excites me most about this role is scaling your regional workflows.", vietnamese: "Cảm ơn chị đã mời em! Em có 4 năm dẫn dắt các dự án liên phòng ban trong vận hành thương mại điện tử. Gần đây nhất em giúp đội giảm 30% thời gian xử lý đơn hàng. Điều làm em hào hứng nhất ở vị trí này là mở rộng quy trình khu vực của công ty." },
        { speaker: "Hannah", english: "Impressive! Tell me about a tough challenge you faced at work and how you handled it.", vietnamese: "Ấn tượng đấy! Kể chị nghe về một thử thách khó em từng gặp và cách em xử lý nhé." },
        { speaker: "Nam", english: "Sure. Last quarter, we faced a tight holiday deadline with shifting client requirements. As project lead, I needed to keep launch on track without burning out the team. So I stepped in to align all stakeholders early, broke the delivery into two phases, and cut low-impact features from phase one. As a result, we hit our launch date on time with zero critical issues, and client satisfaction rose by fifteen percent.", vietnamese: "Vâng. Quý trước tụi em gặp hạn chót mùa lễ rất gấp trong khi yêu cầu khách liên tục đổi. Với vai trò trưởng dự án, em cần giữ đúng ngày ra mắt mà không khiến team kiệt sức. Nên em chủ động họp thống nhất sớm các bên, tách thành 2 giai đoạn và cắt bớt tính năng ít tác động khỏi giai đoạn 1. Kết quả là tụi em ra mắt đúng hạn với 0 lỗi nghiêm trọng và mức hài lòng khách hàng tăng 15%." },
        { speaker: "Hannah", english: "Love the structured approach. And what's one area you're actively working to improve?", vietnamese: "Chị rất thích cách tiếp cận có cấu trúc đó. Thế có điểm nào em đang chủ động rèn luyện để cải thiện không?" },
        { speaker: "Nam", english: "I used to jump into fixing details myself instead of delegating early. Over the past year, I've been building clear checklists and coaching juniors, which freed up thirty percent of my time for strategic planning.", vietnamese: "Trước đây em hay tự nhảy vào sửa chi tiết thay vì ủy quyền sớm. Một năm qua em đã xây dựng checklist rõ ràng và hướng dẫn các bạn mới, giúp giải phóng 30% thời gian cho việc lập kế hoạch chiến lược." }
      ],
      importantExpressions: [
        "I've spent the past four years leading...",
        "What excites me most about this role is...",
        "So I stepped in to align stakeholders...",
        "As a result, we cut ... by thirty percent..."
      ],
      naturalAlternatives: [
        "walk me through your background -> tell me about yourself",
        "used to jump into -> previously tended to"
      ],
      naturalnessNotesVi: [
        "Khi nói về điểm yếu, tránh câu sáo rỗng ('I'm a perfectionist'). Hãy chọn 1 thói quen thật + hành động bạn đã sửa + kết quả tích cực."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l5_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu trả lời phỏng vấn và xác định phần nào tương ứng với chữ R (Result) trong STAR:",
        difficulty: 5,
        promptEn: "What was the measurable Result of the candidate's action?",
        audioTextEn: "When our checkout error rate spiked, I stepped in to lead a quick triage and added automated alerts. As a result, we cut downtime by forty percent in two weeks.",
        options: [
          "Downtime dropped by 40% within two weeks",
          "The candidate quit the project",
          "The team doubled the number of bugs",
          "They waited three months for help"
        ],
        expectedAnswer: "Downtime dropped by 40% within two weeks",
        explanationVi: "Chú ý cụm tín hiệu 'As a result...' đi kèm con số 40%."
      },
      {
        id: "ex_l5_u2_lis2",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn cách trả lời câu hỏi 'What is your weakness?' thông minh nhất:",
        promptEn: "Interviewer: 'What's an area you're working to improve?'",
        options: [
          "I used to spend too much time polishing minor details, so now I set strict time-boxes and share early drafts.",
          "I have no weaknesses at all; I'm always perfect.",
          "I'm really lazy on Monday mornings and miss deadlines.",
          "I don't like working with other colleagues."
        ],
        expectedAnswer: "I used to spend too much time polishing minor details, so now I set strict time-boxes and share early drafts.",
        explanationVi: "Chân thật + chứng minh bạn đã có phương pháp khắc phục."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l5_u2_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing câu tự giới thiệu phỏng vấn đầy tự tin:",
        difficulty: 5,
        promptEn: "I've spent the past four years leading cross-functional projects and improving team efficiency.",
        promptVi: "Tôi đã có 4 năm dẫn dắt các dự án liên phòng ban và nâng cao hiệu suất đội ngũ.",
        audioTextEn: "I've spent the past four years leading cross-functional projects and improving team efficiency.",
        expectedAnswer: "I've spent the past four years leading cross-functional projects and improving team efficiency.",
        explanationVi: "Bật đuôi /ts/ ở 'projects' và âm /ʃ/ trong 'efficiency'."
      },
      {
        id: "ex_l5_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu nêu Action và Result với giọng dứt khoát:",
        difficulty: 5,
        promptEn: "So I stepped in to align stakeholders, and as a result we cut delivery time by thirty percent.",
        promptVi: "Vì vậy tôi đã đứng ra kết nối các bên liên quan, và kết quả là rút ngắn thời gian giao hàng 30%.",
        audioTextEn: "So I stepped in to align stakeholders, and as a result we cut delivery time by thirty percent.",
        expectedAnswer: "So I stepped in to align stakeholders, and as a result we cut delivery time by thirty percent.",
        explanationVi: "Nhấn ở 'stepped in', 'align', 'thirty percent'."
      },
      {
        id: "ex_l5_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt đoạn giới thiệu bản thân phỏng vấn sau sang tiếng Anh tự nhiên:",
        difficulty: 5,
        promptVi: "Tôi đã có 3 năm làm việc trong ngành IT/thu mua, và điều khiến tôi hào hứng nhất ở vị trí này là cơ hội giải quyết bài toán thực tế cùng đội ngũ quốc tế.",
        expectedAnswer: "I've spent the past three years working in this field, and what excites me most about this role is the opportunity to solve real problems with an international team.",
        alternativeAnswers: [
          "Over the last three years I've built strong experience in this area, and I'm especially excited about solving real-world challenges with your global team."
        ],
        requiredKeywordGroups: [["three years", "spent", "experience"], ["excites", "excited", "role", "opportunity"], ["solve", "international", "team", "real"]],
        mechanicalVietlishExample: "I have 3 years work, I very happy for this job because can work foreign team.",
        explanationVi: "Dùng cấu trúc 'What excites me most about this role is...' tạo năng lượng tích cực."
      },
      {
        id: "ex_l5_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Trả lời câu hỏi phỏng vấn bằng thành tựu có thật của bạn:",
        difficulty: 5,
        promptEn: "What's one professional achievement you're most proud of?",
        promptVi: "Một thành tựu công việc khiến bạn tự hào nhất là gì?",
        audioTextEn: "What's one professional achievement you're most proud of?",
        expectedAnswer: "I'm proudest of leading our supplier cost-reduction initiative last year. By renegotiating annual contracts and consolidating orders, we saved the company fifteen percent without sacrificing quality.",
        alternativeAnswers: [
          "Last year I took ownership of automating our reporting workflow, which saved my team six hours every week and eliminated manual errors."
        ],
        requiredKeywordGroups: [["proud", "led", "ownership", "built", "saved", "improved", "cut", "increased"], ["percent", "hours", "result", "impact", "team", "company"]],
        explanationVi: "Luôn đính kèm 1 con số (% hoặc số giờ/tiền tiết kiệm được)."
      },
      {
        id: "ex_l5_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai trả lời phỏng vấn với Hiring Manager:",
        difficulty: 5,
        rolePlayRoleVi: "Ứng viên phỏng vấn",
        rolePlayPartnerVi: "Hannah (Hiring Manager)",
        rolePlayObjectiveVi: "Trả lời câu hỏi về thử thách công việc theo mô hình STAR và nêu lý do chọn công ty.",
        rolePlayTurns: [
          {
            partnerLineEn: "Tell me about a time you handled a tough conflict or tight deadline at work. How did you navigate it?",
            partnerLineVi: "Hãy kể về một lần bạn xử lý xung đột khó hoặc deadline gấp ở chỗ làm. Bạn đã xoay xở thế nào?",
            learnerGoalVi: "Trả lời theo S-T-A-R (bối cảnh -> hành động của BẠN -> kết quả).",
            suggestedEn: "Last quarter we faced a sudden vendor delay right before launch. I stepped in to qualify a backup supplier and split the urgent batch, so as a result we launched on time with zero lost sales.",
            expectedKeywords: ["faced", "challenge", "stepped", "ownership", "result", "on time", "saved", "cut", "delivered"]
          },
          {
            partnerLineEn: "Great example! And why are you interested in joining our team at this stage of your career?",
            partnerLineVi: "Ví dụ rất hay! Và vì sao bạn muốn gia nhập đội ngũ chúng tôi ở giai đoạn này?",
            learnerGoalVi: "Nêu điều khiến bạn hào hứng + giá trị bạn mang lại cho vị trí.",
            suggestedEn: "What excites me most about this role is working at regional scale—I can apply my cross-functional experience to help your team hit its growth targets faster.",
            expectedKeywords: ["excites", "role", "opportunity", "experience", "help", "scale", "grow", "team"]
          }
        ],
        expectedAnswer: "Last quarter I stepped in to resolve a tight deadline, and as a result we launched on time. What excites me most about this role is contributing at scale.",
        requiredKeywordGroups: [["stepped", "ownership", "result", "delivered"], ["excites", "role", "opportunity", "team"]]
      },
      {
        id: "ex_l5_u2_spk_f",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Thử thách 60 giây: Kể trọn vẹn 1 câu chuyện STAR của riêng bạn.",
        difficulty: 5,
        promptEn: "In 60 seconds, tell one complete STAR story from your real work experience (Situation, Task, Action, and measurable Result).",
        promptVi: "Kể trong 60 giây một câu chuyện phỏng vấn theo chuẩn STAR từ kinh nghiệm thật của bạn.",
        suggestedStructureVi: [
          "1. S & T (15s): Last year, our team faced... My goal was to...",
          "2. A (25s): So I stepped in to... / I took ownership by...",
          "3. R (20s): As a result, we achieved / cut / improved ... by [number]%"
        ],
        targetDurationSec: 60,
        expectedAnswer: "Last year, our team faced a major bottleneck in monthly client onboarding, which was taking up to two weeks per account. My task was to speed it up without adding headcount. I took ownership by interviewing our support staff, redesigning the intake checklist, and automating reminder emails. As a result, we cut onboarding time by forty percent and boosted first-month client satisfaction.",
        requiredKeywordGroups: [["faced", "challenge", "situation", "last"], ["i ", "stepped", "ownership", "created", "built", "aligned"], ["result", "cut", "saved", "improved", "increased", "percent"]],
        scoringCriteriaVi: [
          "Rõ đủ 4 chữ S-T-A-R, không sa đà kể lể bối cảnh quá dài",
          "Nhấn mạnh hành động cá nhân ('I stepped in...', 'I led...')",
          "Có kết quả đo lường cụ thể"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l5_u2_1",
        categoryVi: "Chỉ nói 'We' mãi trong phỏng vấn mà quên nêu đóng góp của 'I'",
        incorrectEn: "We had a problem, and we worked hard and we solved it together.",
        correctEn: "Our team faced a bottleneck, and I took ownership of redesigning the workflow.",
        naturalEn: "We faced a tight deadline, so I stepped in to align stakeholders, which cut delays by 30%.",
        explanationVi: "Nhà tuyển dụng tuyển BẠN, không tuyển cả team cũ. Hãy dùng 'I' cho phần Action để thể hiện năng lực cá nhân rõ nét.",
        fixExercise: {
          id: "ex_l5_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Nâng cấp câu trả lời chung chung sau sang kiểu STAR có chủ thể 'I' và kết quả:",
          promptEn: "Our team had a delay problem, we worked hard and finished it.",
          expectedAnswer: "Our team faced a delay, so I stepped in to coordinate priorities, and as a result we delivered on time.",
          alternativeAnswers: ["We faced a delay, and I took ownership by aligning the team, helping us finish on schedule."],
          requiredKeywordGroups: [["i stepped", "i took", "i coordinated", "i aligned", "i led"], ["result", "on time", "schedule", "delivered"]],
          mechanicalVietlishExample: "Our team had a delay problem, we worked hard and finished it.",
          explanationVi: "Chỉ rõ BẠN đã làm hành động gì và kết quả ra sao."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l5_u2_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ chuẩn khi mô tả chủ động giải quyết việc khó:",
        promptEn: "No one assigned it to me, so I decided to _____ the issue and fix it.",
        options: ["take ownership of", "take owner for", "make own with", "bring ownership"],
        expectedAnswer: "take ownership of",
        explanationVi: "Cụm chuẩn: 'take ownership of [something]'."
      },
      {
        id: "ex_l5_u2_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu chốt kết quả ấn tượng trong phỏng vấn:",
        orderingItems: ["As a result,", "we cut", "processing time", "by thirty percent."],
        expectedAnswer: "As a result, we cut processing time by thirty percent.",
        explanationVi: "Chú ý giới từ 'by' đi với mức phần trăm thay đổi."
      },
      {
        id: "ex_l5_u2_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Trong mô hình STAR, phần nào nên chiếm nhiều thời gian nhất (khoảng 45%)?",
        promptEn: "Which part of a STAR interview answer deserves the most focus?",
        options: [
          "Action — the specific steps YOU took to solve the challenge",
          "Situation — spending 2 minutes describing company history",
          "Only listing your university courses",
          "Asking about vacation days first"
        ],
        expectedAnswer: "Action — the specific steps YOU took to solve the challenge",
        explanationVi: "Phần Action + Result là nơi chứng minh năng lực thực chiến của bạn."
      },
      {
        id: "ex_l5_u2_qr4",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 từ nối trong '_____ - functional teams':",
        promptEn: "I love leading _____-functional projects across engineering and design.",
        expectedAnswer: "cross",
        explanationVi: "'cross-functional' = liên phòng ban."
      }
    ],
    finalChallenge: {
      id: "fc_l5_u2",
      scenarioVi: "Bạn đang ngồi trong vòng phỏng vấn cuối cùng với Giám đốc bộ phận người nước ngoài.",
      promptEn: "Deliver a 60-second elevator pitch + mini STAR story: introduce your years of experience, share one quantifiable achievement using STAR, and explain why this role excites you.",
      promptVi: "Nói 60 giây bài pitch phỏng vấn + mini STAR: nêu số năm kinh nghiệm, kể 1 thành tựu có số liệu theo khung STAR và lý do bạn hào hứng với vị trí này.",
      targetDurationSec: 60,
      requiredCheckpointsVi: [
        "Thâm niên & chuyên môn ('I've spent the past ... years...')",
        "Bối cảnh + Hành động cá nhân ('I stepped in / took ownership')",
        "Kết quả số liệu ('As a result, we cut/increased ... by ...%')",
        "Lý do hào hứng với vị trí ('What excites me most...')"
      ],
      requiredKeywordGroups: [["spent", "years", "experience"], ["stepped", "ownership", "led", "built"], ["result", "percent", "cut", "saved", "increased"], ["excites", "role", "opportunity"]],
      recommendedExpressions: [
        "I've spent the past ... years leading...",
        "So I stepped in to...",
        "As a result, we cut ... by ...",
        "What excites me most about this role is..."
      ],
      sampleAnswerEn: "Thanks for having me! I've spent the past four years leading cross-functional projects in digital operations. Last year, our team faced a twenty percent drop in on-time deliveries due to manual handoffs. I took ownership of the workflow, aligned stakeholders from three departments, and automated our tracking dashboard. As a result, we boosted on-time delivery to ninety-six percent within two months. What excites me most about this role is bringing that same structured execution to help scale your regional operations.",
      sampleAnswerVi: "Cảm ơn anh/chị đã mời em! Em đã có 4 năm dẫn dắt các dự án liên phòng ban trong vận hành số. Năm ngoái team em gặp tình trạng tỷ lệ giao đúng hạn giảm 20% do chuyển giao thủ công. Em chủ động nhận trách nhiệm xử lý quy trình, kết nối 3 phòng ban và tự động hóa bảng theo dõi. Kết quả là trong 2 tháng tỷ lệ đúng hạn tăng lên 96%. Điều khiến em hào hứng nhất ở vị trí này là mang kinh nghiệm triển khai bài bản đó góp phần mở rộng vận hành khu vực của công ty.",
      selfCheckCriteriaVi: [
        "Dùng ngôi 'I' mạnh mẽ cho phần Action",
        "Có con số cụ thể ở phần Result",
        "Tốc độ ổn định 125–145 WPM"
      ]
    }
  },

  // 11. ADVANCED (851-920) — L6_U1_CLIENT_NEGOTIATION
  {
    id: "L6_U1_CLIENT_NEGOTIATION",
    topicId: "T_NEGOTIATION",
    pillarId: "PROFESSIONAL_COMMUNICATION",
    levelId: "ADVANCED",
    difficulty: 6,
    estimatedMinutes: 12,
    title: "Client Complaints, Negotiation & Persuasion",
    subtitleVi: "Xoa dịu khách hàng bức xúc và bảo vệ giá trị trong thương lượng",
    learningObjectivesVi: [
      "Hạ nhiệt bức xúc của khách hàng/đối tác bằng sự đồng cảm chuyên nghiệp trước khi giải thích",
      "Chuyển cuộc đàm phán từ ép giá sang tổng giá trị & đánh đổi có điều kiện (if-then)",
      "Sử dụng ngôn ngữ ngoại giao (hedging & framing) để giữ thế chủ động"
    ],
    realLifeScenarioVi: "Khách hàng lớn phàn nàn về lỗi dịch vụ gần đây và yêu cầu giảm giá 20% cho hợp đồng gia hạn.",
    expectedSpeakingOutcomeVi: "Xử lý cuộc gọi khiếu nại và đàm phán giữ biên lợi nhuận bằng phương án win-win trong 75 giây.",
    warmUp: {
      situationVi: "Khách hàng đang rất bực vì đơn hàng bị trễ và đòi giảm 20% hóa đơn. Câu đầu tiên bạn nói để họ hạ hỏa mà không mất thế đàm phán là gì?",
      openQuestionEn: "Honestly, this delay disrupted our entire week. Unless you take twenty percent off this invoice, we're reconsidering the renewal.",
      openQuestionVi: "Thật sự là sự chậm trễ này làm xáo trộn cả tuần của chúng tôi. Nếu không giảm 20% hóa đơn này, chúng tôi sẽ cân nhắc lại việc gia hạn.",
      sampleAnswerEn: "I completely understand how frustrating that disruption was, and we take full responsibility for making it right—let's look at a fair recovery package together.",
      sampleAnswerVi: "Tôi hoàn toàn hiểu sự gián đoạn đó gây bức xúc thế nào, và chúng tôi hoàn toàn chịu trách nhiệm khắc phục — hãy cùng xem một gói bồi hoàn hợp lý nhé.",
      activationPromptsEn: [
        "I completely understand your frustration...",
        "To make this right...",
        "Rather than cutting straight across the board, what if we...?"
      ],
      miniDialogue: [
        { speaker: "Client", english: "Your competitor quoted us 15% lower for next year.", vietnamese: "Đối thủ của bạn báo giá thấp hơn 15% cho năm tới đấy." },
        { speaker: "Minh", english: "I appreciate your transparency. When you factor in total cost of ownership and our 99.9% SLA, let's compare apples to apples.", vietnamese: "Tôi trân trọng sự thẳng thắn của bạn. Khi tính cả tổng chi phí sở hữu và cam kết SLA 99.9% của chúng tôi, hãy so sánh tương đương với nhau nhé." }
      ]
    },
    expressions: [
      {
        id: "exp_l6_u1_1",
        english: "I completely understand why that's frustrating, and we take full responsibility.",
        ipa: "/aɪ kəmˈpliːtli ˌʌndərˈstænd waɪ ðæts ˈfrʌstreɪtɪŋ ænd wi teɪk fʊl rɪˌspɑːnsəˈbɪləti/",
        vietnamese: "Tôi hoàn toàn hiểu vì sao điều đó gây bực mình, và chúng tôi hoàn toàn nhận trách nhiệm.",
        contextVi: "Bước 1 khi xử lý khiếu nại: đồng cảm thật lòng và nhận trách nhiệm trước khi biện minh hay đàm phán.",
        exampleEn: "I hear your frustration on the delayed batch, and I'm committed to resolving it today.",
        exampleVi: "Tôi hiểu sự bức xúc của bạn về lô hàng trễ, và tôi cam kết xử lý dứt điểm hôm nay.",
        alternatives: [
          "You have every right to be frustrated—let's fix this.",
          "I appreciate you bringing this directly to our attention."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nhấn ở 'com-PLETE-ly' và 'FRUS-trating'."
      },
      {
        id: "exp_l6_u1_2",
        english: "Rather than an across-the-board discount, what if we add dedicated priority support?",
        ipa: "/ˈræðər ðæn ən əˈkrɔːs ðə bɔːrd ˈdɪskaʊnt wʌt ɪf wi æd ˈdedɪkeɪtɪd praɪˈɔːrəti səˈpɔːrt/",
        vietnamese: "Thay vì giảm giá trực tiếp đại trà, nếu chúng tôi bổ sung gói hỗ trợ ưu tiên riêng thì sao?",
        contextVi: "Kỹ thuật giữ giá: đổi giá trị gia tăng (service credit / hỗ trợ VIP) thay cho giảm tiền mặt.",
        exampleEn: "Instead of cutting unit price, we can waive expedited shipping fees for Q4.",
        exampleVi: "Thay vì cắt đơn giá, chúng tôi có thể miễn phí vận chuyển hỏa tốc cho Q4.",
        alternatives: [
          "While a twenty percent cut isn't sustainable, we can offer...",
          "To protect both our partnership and service quality, let's structure it as..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Cụm 'across-the-board' = áp dụng đồng loạt/trên diện rộng."
      },
      {
        id: "exp_l6_u1_3",
        english: "If you commit to an annual volume, we have room to sharpen our pricing by five percent.",
        ipa: "/ɪf ju kəˈmɪt tə ən ˈænjuəl ˈvɑːljuːm wi hæv ruːm tə ˈʃɑːrpən aʊər ˈpraɪsɪŋ baɪ faɪv pərˈsent/",
        vietnamese: "Nếu bên bạn cam kết sản lượng theo năm, chúng tôi có dư địa tối ưu giá thêm 5%.",
        contextVi: "Quy tắc vàng trong đàm phán: không bao giờ nhượng bộ miễn phí — luôn đi kèm điều kiện 'If you..., we can...'.",
        exampleEn: "If we lock in a two-year term, we can extend payment terms to Net 60.",
        exampleVi: "Nếu chốt hợp đồng 2 năm, chúng tôi có thể giãn điều khoản thanh toán lên Net 60.",
        alternatives: [
          "We'd be open to reviewing the rate if we expand the scope to...",
          "On condition of a twelve-month commitment, we can absorb..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'sharpen pricing' = đưa ra mức giá cạnh tranh/sắc nét hơn."
      },
      {
        id: "exp_l6_u1_4",
        english: "Let's make sure we're comparing apples to apples on total landed cost.",
        ipa: "/lets meɪk ʃʊr wɪr kəmˈperɪŋ ˈæpəlz tuː ˈæpəlz ɑːn ˈtoʊtəl ˈlændɪd kɔːst/",
        vietnamese: "Hãy chắc chắn chúng ta đang so sánh tương đương với nhau dựa trên tổng chi phí thực tế.",
        contextVi: "Bảo vệ giá trị khi đối tác mang báo giá rẻ hơn nhưng thiếu dịch vụ/bảo hành ra so sánh.",
        exampleEn: "Once you factor in warranty and zero downtime, our total cost is actually lower.",
        exampleVi: "Khi tính cả bảo hành và cam kết không gián đoạn, tổng chi phí bên tôi thực ra còn thấp hơn.",
        alternatives: [
          "When you look at total cost of ownership...",
          "The headline price looks lower, though hidden fees add up quickly."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Thành ngữ 'compare apples to apples' = so sánh ngang hàng cùng tiêu chuẩn."
      }
    ],
    vocabulary: [
      {
        id: "voc_l6_u1_1",
        phrase: "de-escalate",
        ipa: "/ˌdiː ˈeskəleɪt/",
        meaningVi: "làm dịu / hạ nhiệt căng thẳng",
        exampleEn: "Listening actively is the fastest way to de-escalate an angry customer.",
        exampleVi: "Lắng nghe chủ động là cách nhanh nhất để hạ nhiệt một khách hàng đang giận.",
        collocations: ["de-escalate tension", "de-escalate a complaint"],
        vietnameseMistakeVi: "Đọc rõ âm /iː/ ở 'de-' trước 'escalate'."
      },
      {
        id: "voc_l6_u1_2",
        phrase: "concession",
        ipa: "/kənˈseʃən/",
        meaningVi: "sự nhượng bộ (trong đàm phán)",
        exampleEn: "Every concession we offer should be tied to a clear commitment.",
        exampleVi: "Mọi nhượng bộ ta đưa ra đều nên gắn với một cam kết rõ ràng.",
        collocations: ["make a concession", "mutual concessions", "offer a pricing concession"],
        vietnameseMistakeVi: "Nhấn âm 2: con-CES-sion (/kənˈseʃən/)."
      },
      {
        id: "voc_l6_u1_3",
        phrase: "across-the-board",
        ipa: "/əˈkrɔːs ðə bɔːrd/",
        meaningVi: "đồng loạt / toàn bộ",
        exampleEn: "We can't offer an across-the-board discount right now.",
        exampleVi: "Hiện chúng tôi không thể giảm giá đồng loạt được.",
        collocations: ["across-the-board cut", "across-the-board increase"],
        vietnameseMistakeVi: "Dùng rất đắt khi từ chối giảm giá chung."
      },
      {
        id: "voc_l6_u1_4",
        phrase: "compare apples to apples",
        ipa: "/kəmˈper ˈæpəlz tuː ˈæpəlz/",
        meaningVi: "so sánh công bằng, cùng hệ quy chiếu",
        exampleEn: "Let's compare apples to apples by including freight and warranty.",
        exampleVi: "Hãy so sánh ngang hàng bằng cách tính cả cước vận chuyển và bảo hành.",
        collocations: ["apples-to-apples comparison"],
        vietnameseMistakeVi: "Thành ngữ kinh doanh được dùng rất thường xuyên ở cấp quản lý."
      }
    ],
    modelDialogue: {
      contextVi: "Khách hàng doanh nghiệp (Ms. Carter) bức xúc vì sự cố gián đoạn gần đây và đòi giảm 20% phí gia hạn.",
      characters: ["Ms. Carter", "Minh"],
      lines: [
        { speaker: "Ms. Carter", english: "Minh, to be blunt, last week's outage hurt our team's productivity. We expect a twenty percent discount on our renewal if you want us to stay.", vietnamese: "Minh à, nói thẳng là sự cố tuần trước làm giảm năng suất đội tôi. Chúng tôi yêu cầu giảm 20% phí gia hạn nếu bên bạn muốn giữ hợp đồng." },
        { speaker: "Minh", english: "I completely understand why that's frustrating, Ms. Carter, and we take full responsibility for the disruption. Before we talk numbers, I want to confirm we've already patched the root cause so it won't recur.", vietnamese: "Tôi hoàn toàn hiểu vì sao điều đó gây bức xúc, thưa bà Carter, và chúng tôi hoàn toàn nhận trách nhiệm về sự gián đoạn đó. Trước khi bàn về con số, tôi muốn xác nhận bên tôi đã vá triệt để nguyên nhân gốc để không tái diễn." },
        { speaker: "Ms. Carter", english: "Glad it's fixed, though our finance team is pushing for a real concession—plus another vendor quoted lower.", vietnamese: "Mừng là đã sửa, nhưng đội tài chính bên tôi đang ép phải có nhượng bộ thực chất — hơn nữa một bên khác cũng báo giá thấp hơn." },
        { speaker: "Minh", english: "I appreciate your candor. Let's make sure we're comparing apples to apples: our package includes 24/7 response SLAs and zero hidden setup fees. While a twenty percent across-the-board cut isn't sustainable, what if we offer a ten percent service credit on next month's invoice plus dedicated priority support?", vietnamese: "Tôi rất trân trọng sự thẳng thắn của bà. Hãy so sánh cùng tiêu chuẩn nhé: gói của chúng tôi đã bao gồm cam kết hỗ trợ 24/7 và không có phí ẩn. Dù mức giảm đồng loạt 20% không khả thi về vận hành, nhưng nếu chúng tôi tặng credit 10% vào hóa đơn tháng tới kèm kênh hỗ trợ ưu tiên riêng thì sao?" },
        { speaker: "Ms. Carter", english: "Ten percent plus priority support helps, though finance still wants annual savings.", vietnamese: "10% cộng hỗ trợ ưu tiên cũng tốt, nhưng tài chính vẫn muốn tiết kiệm tính theo năm." },
        { speaker: "Minh", english: "That makes sense. If you commit to a two-year renewal today, we do have room to sharpen our annual rate by six percent on top of that recovery credit. Would that work for your finance team?", vietnamese: "Hoàn toàn hợp lý. Nếu bên bà cam kết gia hạn 2 năm ngay hôm nay, chúng tôi có dư địa giảm thêm 6% đơn giá năm cộng thêm gói bồi hoàn vừa rồi. Phương án đó có phù hợp với bên tài chính không?" }
      ],
      importantExpressions: [
        "I completely understand why that's frustrating, and we take full responsibility.",
        "compare apples to apples",
        "Rather than an across-the-board cut...",
        "If you commit to..., we have room to sharpen our pricing..."
      ],
      naturalAlternatives: [
        "to be blunt -> to speak frankly",
        "isn't sustainable -> isn't workable for our margins"
      ],
      naturalnessNotesVi: [
        "Ba bước vàng hạ nhiệt & chốt đơn: 1) Đồng cảm + nhận lỗi -> 2) Đổi sang giá trị gia tăng / credit -> 3) Đàm phán có điều kiện (If you commit...)."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l6_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe chiến thuật đàm phán và chọn câu mô tả đúng nhất:",
        difficulty: 6,
        promptEn: "How does the account manager respond to the 20% discount demand?",
        audioTextEn: "Rather than an across-the-board discount, we can issue a one-time service credit and sharpen our annual rate by five percent if you sign a two-year agreement.",
        options: [
          "Offers a service credit plus a conditional 5% discount for a 2-year deal",
          "Immediately accepts the 20% cut with no conditions",
          "Blames the client for using the product wrong",
          "Ends the partnership"
        ],
        expectedAnswer: "Offers a service credit plus a conditional 5% discount for a 2-year deal",
        explanationVi: "Chú ý sự kết hợp giữa bồi hoàn 1 lần + giảm giá có điều kiện (2-year agreement)."
      },
      {
        id: "ex_l6_u1_lis2",
        type: "CONVERSATION_COMPLETION",
        instructionVi: "Chọn câu mở đầu chuẩn mực nhất khi khách hàng đang nóng giận:",
        promptEn: "Angry Client: 'This mistake cost us half a day of work!'",
        options: [
          "I completely understand why that's frustrating, and we take full responsibility for making this right.",
          "Actually it wasn't our fault, it was your internet.",
          "Calm down, half a day is not a big deal.",
          "Please send an email instead of shouting."
        ],
        expectedAnswer: "I completely understand why that's frustrating, and we take full responsibility for making this right.",
        explanationVi: "Không bao giờ đôi co khi khách hàng đang bức xúc; hạ nhiệt trước, giải pháp sau."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l6_u1_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing với ngữ điệu trầm tĩnh, đáng tin cậy:",
        difficulty: 6,
        promptEn: "I completely understand why that's frustrating, and we take full responsibility.",
        promptVi: "Tôi hoàn toàn hiểu vì sao điều đó gây bức xúc, và chúng tôi hoàn toàn chịu trách nhiệm.",
        audioTextEn: "I completely understand why that's frustrating, and we take full responsibility.",
        expectedAnswer: "I completely understand why that's frustrating, and we take full responsibility.",
        explanationVi: "Nhấn ở 'completely', 'frustrating', 'full responsibility'."
      },
      {
        id: "ex_l6_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu đàm phán có điều kiện thật sắc nét:",
        difficulty: 6,
        promptEn: "If you commit to an annual volume, we have room to sharpen our pricing by five percent.",
        promptVi: "Nếu bên bạn cam kết sản lượng năm, chúng tôi có dư địa tối ưu giá thêm 5%.",
        audioTextEn: "If you commit to an annual volume, we have room to sharpen our pricing by five percent.",
        expectedAnswer: "If you commit to an annual volume, we have room to sharpen our pricing by five percent.",
        explanationVi: "Ngắt nhẹ sau 'volume' để nhấn mạnh phần điều kiện."
      },
      {
        id: "ex_l6_u1_spk_c",
        type: "SITUATION_RESPONSE",
        practiceTag: "Practice C",
        instructionVi: "Phản hồi tình huống ép giá bằng tiếng Anh chuyên nghiệp:",
        difficulty: 6,
        promptVi: "Khách hàng nói đối thủ báo giá rẻ hơn 15%. Hãy nhắc khéo so sánh tương đương (apples to apples) về bảo hành và chất lượng.",
        expectedAnswer: "I appreciate your transparency. Let's make sure we're comparing apples to apples—when you factor in our 24/7 support and full warranty, our total cost of ownership is actually lower.",
        alternativeAnswers: [
          "Thanks for sharing that. Looking at total landed cost rather than just the headline price, our SLA and zero hidden fees deliver stronger long-term value."
        ],
        requiredKeywordGroups: [["apples", "compare", "total", "value"], ["support", "warranty", "sla", "quality", "cost"]],
        mechanicalVietlishExample: "Our competitor is bad quality, you must compare carefully before buy.",
        explanationVi: "Không chê đối thủ trực tiếp — hãy kéo khách hàng về so sánh tổng giá trị sở hữu."
      },
      {
        id: "ex_l6_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Trả lời khi đối tác đòi giảm giá ngay lập tức không điều kiện:",
        difficulty: 6,
        promptEn: "Can you give us a flat fifteen percent discount just to close this deal today?",
        promptVi: "Bạn có thể giảm thẳng 15% chỉ để chốt hợp đồng hôm nay không?",
        audioTextEn: "Can you give us a flat fifteen percent discount just to close this deal today?",
        expectedAnswer: "While a flat fifteen percent cut isn't sustainable for our service standards, if we lock in a two-year commitment or quarterly volume target, we could offer a five percent discount plus free onboarding.",
        alternativeAnswers: [
          "Rather than an across-the-board cut, we have room to adjust by five percent if we standardize on a twelve-month prepayment."
        ],
        requiredKeywordGroups: [["across-the-board", "flat", "sustainable", "room", "rather"], ["if", "commit", "volume", "year", "instead", "plus"]],
        explanationVi: "Từ chối giảm không điều kiện và đổi lấy cam kết dài hạn hoặc giá trị cộng thêm."
      },
      {
        id: "ex_l6_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai xử lý khiếu nại và chốt gia hạn hợp đồng với khách hàng:",
        difficulty: 6,
        rolePlayRoleVi: "Quản lý tài khoản khách hàng (Account Lead)",
        rolePlayPartnerVi: "Mr. Vance (Giám đốc mua hàng bên khách)",
        rolePlayObjectiveVi: "Hạ nhiệt căng thẳng, bảo vệ giá gốc bằng giá trị dịch vụ và chốt nhượng bộ có điều kiện.",
        rolePlayTurns: [
          {
            partnerLineEn: "Look, two late deliveries in one month is unacceptable. Why shouldn't we switch vendors or demand twenty percent off?",
            partnerLineVi: "Nghe này, trễ giao hàng 2 lần trong 1 tháng là không chấp nhận được. Tại sao chúng tôi không nên đổi nhà cung cấp hoặc đòi giảm 20%?",
            learnerGoalVi: "Đồng cảm + nhận trách nhiệm + đề xuất credit bồi hoàn thay vì cắt 20% giá.",
            suggestedEn: "I completely understand why that's frustrating, and we take full responsibility. Rather than a twenty percent across-the-board cut, let's fix the immediate issue with a ten percent service credit and dedicated priority tracking.",
            expectedKeywords: ["understand", "frustrating", "responsibility", "credit", "rather", "priority", "right"]
          },
          {
            partnerLineEn: "Okay, I appreciate the accountability. Still, our CFO wants lower unit pricing for next year—what can you do?",
            partnerLineVi: "Ok, tôi ghi nhận tinh thần trách nhiệm của bạn. Nhưng CFO bên tôi vẫn muốn đơn giá năm tới thấp hơn — bạn làm được gì?",
            learnerGoalVi: "Đặt điều kiện đổi lại ('If you commit to annual volume / 2-year contract...').",
            suggestedEn: "If your team commits to a two-year agreement or twenty percent higher annual volume, we have room to sharpen our unit pricing by five percent.",
            expectedKeywords: ["if", "commit", "volume", "contract", "year", "sharpen", "room", "percent"]
          }
        ],
        expectedAnswer: "I completely understand your frustration and take full responsibility. Rather than an across-the-board cut, we offer a service credit—and if you commit to annual volume, we can sharpen pricing by 5%.",
        requiredKeywordGroups: [["understand", "responsibility", "credit"], ["if", "commit", "volume", "sharpen", "year"]]
      },
      {
        id: "ex_l6_u1_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói 75 giây xử lý trọn vẹn cuộc gọi khiếu nại & đàm phán giữ hợp đồng.",
        difficulty: 6,
        promptEn: "Record a 75-second executive response to an upset client threatening to leave for a cheaper competitor: de-escalate, reframe value (apples to apples), and propose a conditional win-win concession.",
        promptVi: "Nói 75 giây phản hồi khách hàng đang dọa chuyển sang đối thủ rẻ hơn: hạ nhiệt, tái định vị giá trị (so sánh ngang hàng) và đề xuất nhượng bộ win-win có điều kiện.",
        suggestedStructureVi: [
          "1. Hạ nhiệt & Nhận trách nhiệm (15s): I completely understand...",
          "2. Tái định vị giá trị (25s): Comparing apples to apples on total cost...",
          "3. Nhượng bộ có điều kiện (35s): Rather than... If you commit to..."
        ],
        targetDurationSec: 75,
        expectedAnswer: "I completely understand why last week's disruption was frustrating, and we take full responsibility for resolving it permanently. Before we talk about switching over a headline quote, let's make sure we're comparing apples to apples on total cost of ownership: our SLA guarantees 99.9% uptime and zero hidden support charges. Rather than an across-the-board twenty percent cut, we'd like to issue an immediate service credit for last week—and if you commit to an annual renewal today, we have room to sharpen our rate by five percent while keeping dedicated priority support.",
        requiredKeywordGroups: [["understand", "responsibility", "frustrating"], ["apples", "total", "value", "sla", "cost"], ["if", "commit", "concession", "credit", "sharpen", "instead"]],
        scoringCriteriaVi: [
          "Hạ nhiệt trước khi bảo vệ giá",
          "Dùng được ngôn ngữ ngoại giao tự nhiên",
          "Đưa ra nhượng bộ có điều kiện rõ ràng"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l6_u1_1",
        categoryVi: "Phòng thủ hoặc đổ lỗi lại cho khách hàng khi bị phàn nàn",
        incorrectEn: "Actually, our team followed the contract, so the delay was because your team replied late.",
        correctEn: "While there were delays on both sides, we take responsibility for improving our handoff.",
        naturalEn: "I completely understand why that's frustrating—let's focus on how we can make this right today.",
        explanationVi: "Tranh cãi ai sai lúc khách hàng đang giận chỉ làm mất hợp đồng. Tách 'cảm xúc của khách' ra khỏi 'giải pháp tiến về phía trước'.",
        fixExercise: {
          id: "ex_l6_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Đổi câu đổ lỗi sau sang câu hạ nhiệt ngoại giao:",
          promptEn: "It's not our fault, your team sent the requirements too late.",
          expectedAnswer: "I understand how tight that timeline was; let's align on a clearer handoff so we stay on track moving forward.",
          alternativeAnswers: ["I appreciate your frustration—we take responsibility for improving our coordination going forward."],
          requiredKeywordGroups: [["understand", "frustration", "appreciate"], ["align", "responsibility", "forward", "fix", "right"]],
          mechanicalVietlishExample: "It's not our fault, your team sent the requirements too late.",
          explanationVi: "Bỏ 'It's not our fault' — chuyển sang thừa nhận cảm xúc + hành động khắc phục."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l6_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ có nghĩa 'làm dịu căng thẳng':",
        promptEn: "Listening first helps _____ tension before discussing pricing.",
        options: ["de-escalate", "accelerate", "exaggerate", "separate"],
        expectedAnswer: "de-escalate",
        explanationVi: "'de-escalate tension' = hạ nhiệt căng thẳng."
      },
      {
        id: "ex_l6_u1_qr2",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Nguyên tắc vàng khi đưa ra nhượng bộ (concession) là gì?",
        promptEn: "What is the best practice when offering a pricing concession?",
        options: [
          "Tie every concession to a clear commitment from the other side ('If you..., we can...')",
          "Give the maximum discount immediately on the first call",
          "Say 'more better you pay half'",
          "Refuse to speak until they apologize"
        ],
        expectedAnswer: "Tie every concession to a clear commitment from the other side ('If you..., we can...')",
        explanationVi: "Đàm phán chuyên nghiệp là trao đổi giá trị có điều kiện."
      },
      {
        id: "ex_l6_u1_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp thành ngữ so sánh công bằng:",
        orderingItems: ["Let's make sure", "we're comparing", "apples to apples", "on total cost."],
        expectedAnswer: "Let's make sure we're comparing apples to apples on total cost.",
        explanationVi: "Thành ngữ kinh doanh chuẩn xác."
      },
      {
        id: "ex_l6_u1_qr4",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 động từ có nghĩa 'tối ưu / hạ giá cạnh tranh hơn':",
        promptEn: "If you increase quarterly volume, we can _____ our unit pricing by 4%.",
        expectedAnswer: "sharpen",
        alternativeAnswers: ["lower", "reduce"],
        explanationVi: "'sharpen our pricing' nghe tinh tế hơn 'cut price'."
      }
    ],
    finalChallenge: {
      id: "fc_l6_u1",
      scenarioVi: "Bạn đại diện công ty họp trực tuyến với khách hàng quốc tế đang phàn nàn về lỗi bàn giao và đòi giảm 20% phí.",
      promptEn: "Handle the escalation in 75 seconds: de-escalate with empathy, reframe value (apples to apples), decline the flat 20% cut diplomatically, and propose a win-win conditional package.",
      promptVi: "Xử lý khiếu nại trong 75 giây: hạ nhiệt bằng sự đồng cảm, bảo vệ giá trị gói dịch vụ, từ chối khéo mức giảm 20% đại trà và đưa ra gói win-win có điều kiện.",
      targetDurationSec: 75,
      requiredCheckpointsVi: [
        "Hạ nhiệt & nhận trách nhiệm",
        "Bảo vệ giá trị (apples to apples / total cost)",
        "Từ chối mức giảm 20% đại trà",
        "Đề xuất nhượng bộ có điều kiện (If you commit...)"
      ],
      requiredKeywordGroups: [["understand", "frustrating", "responsibility"], ["apples", "value", "total", "sla", "quality"], ["across-the-board", "rather", "sustainable", "credit"], ["if", "commit", "sharpen", "year", "volume"]],
      recommendedExpressions: [
        "I completely understand why that's frustrating...",
        "compare apples to apples",
        "Rather than an across-the-board discount...",
        "If you commit to..., we have room to sharpen..."
      ],
      sampleAnswerEn: "Thank you for raising this directly—I completely understand why last week's delay was frustrating, and we take full responsibility for making it right. Before we look at pricing, I want to confirm we've eliminated the root cause. When comparing quotes, let's make sure we're comparing apples to apples on total cost: our agreement covers dedicated support and strict quality guarantees that budget vendors charge extra for. While an across-the-board twenty percent cut isn't sustainable, we'd like to offer a ten percent one-time credit on this month's bill—and if you commit to a twelve-month renewal, we have room to sharpen our annual rate by five percent.",
      sampleAnswerVi: "Cảm ơn anh/chị đã trao đổi thẳng thắn — tôi hoàn toàn hiểu sự chậm trễ tuần trước gây bức xúc thế nào, và chúng tôi hoàn toàn chịu trách nhiệm khắc phục triệt để. Trước khi bàn về giá, tôi xin xác nhận nguyên nhân gốc đã được xử lý xong. Khi so sánh báo giá, hãy đảm bảo chúng ta so sánh cùng hệ quy chiếu về tổng chi phí: gói bên tôi đã bao gồm hỗ trợ riêng và cam kết chất lượng mà các bên giá rẻ thu phí ngoài. Dù mức giảm đồng loạt 20% không khả thi, chúng tôi xin tặng credit 10% vào hóa đơn tháng này — và nếu bên anh/chị cam kết gia hạn 12 tháng, chúng tôi có thể tối ưu thêm 5% đơn giá năm.",
      selfCheckCriteriaVi: [
        "Phong thái điềm tĩnh, không phòng thủ",
        "Đủ 4 cấu phần thương lượng",
        "Ngữ điệu nhấn mạnh tự nhiên"
      ]
    }
  },

  // 12. ADVANCED (851-920) — L6_U2_NETWORKING_FEEDBACK
  {
    id: "L6_U2_NETWORKING_FEEDBACK",
    topicId: "T_NETWORKING",
    pillarId: "PROFESSIONAL_COMMUNICATION",
    levelId: "ADVANCED",
    difficulty: 6,
    estimatedMinutes: 12,
    title: "Executive Networking & Difficult 1-on-1 Feedback",
    subtitleVi: "Định vị chuyên môn khi networking & trao đổi góp ý thẳng thắn",
    learningObjectivesVi: [
      "Nâng cấp Self-Introduction lên trình độ Executive Networking (định vị giá trị & mở kết nối)",
      "Đưa ra góp ý thẳng thắn nhưng mang tính xây dựng (SBI: Situation - Behavior - Impact)",
      "Đón nhận feedback gai góc với tâm thế cởi mở, cầu tiến"
    ],
    realLifeScenarioVi: "Tham dự hội thảo đối tác quốc tế (networking) và họp 1-on-1 góp ý hiệu suất với thành viên trong nhóm.",
    expectedSpeakingOutcomeVi: "Tự tin giới thiệu định vị bản thân trong 30s tại sự kiện và thực hiện đối thoại feedback 1-on-1 tinh tế.",
    warmUp: {
      situationVi: "Tại hội thảo ngành, một giám đốc đối tác hỏi bạn làm mảng gì. Làm sao trả lời ấn tượng trong 2 câu rồi khéo léo hỏi lại họ?",
      openQuestionEn: "Great panel, wasn't it? So what brings you to the summit, and what do you focus on?",
      openQuestionVi: "Phiên thảo luận vừa rồi hay nhỉ? Điều gì đưa bạn tới hội thảo này và bạn đang tập trung vào mảng nào?",
      sampleAnswerEn: "Totally agree! I lead digital procurement in Vietnam—mostly helping factories cut supplier risk. What space is your team focused on?",
      sampleAnswerVi: "Đồng ý luôn! Mình phụ trách thu mua số tại Việt Nam — chủ yếu giúp các nhà máy giảm rủi ro nhà cung cấp. Đội của bạn đang tập trung mảng nào thế?",
      activationPromptsEn: [
        "I specialize in helping [who] achieve [outcome].",
        "What brings you to...?",
        "One thing that could make it even stronger..."
      ],
      miniDialogue: [
        { speaker: "Maya", english: "Thanks for being candid with me in this 1-on-1.", vietnamese: "Cảm ơn bạn đã góp ý thẳng thắn với mình trong buổi 1-on-1 này." },
        { speaker: "Tuan", english: "Of course—I only share it because I know you're ready for the next level.", vietnamese: "Tất nhiên rồi — mình chia sẻ vì biết bạn hoàn toàn sẵn sàng cho cấp độ tiếp theo." }
      ]
    },
    expressions: [
      {
        id: "exp_l6_u2_1",
        english: "I lead supply operations here, helping teams cut lead times without raising costs.",
        ipa: "/aɪ liːd səˈplaɪ ˌɑːpəˈreɪʃənz hɪr ˈhelpɪŋ tiːmz kʌt liːd taɪmz wɪˈðaʊt ˈreɪzɪŋ kɔːsts/",
        vietnamese: "Tôi phụ trách vận hành chuỗi cung ứng ở đây, giúp các đội rút ngắn thời gian giao hàng mà không đội chi phí.",
        contextVi: "Giới thiệu bản thân kiểu Executive Networking: nêu vai trò + giá trị tạo ra thay vì chỉ đọc chức danh.",
        exampleEn: "I lead backend architecture here, helping product teams scale reliably under heavy traffic.",
        exampleVi: "Tôi phụ trách kiến trúc backend ở đây, giúp đội sản phẩm mở rộng ổn định dưới tải cao.",
        alternatives: [
          "My focus is helping mid-sized firms streamline...",
          "I specialize in bridging engineering and business strategy."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Dùng V-ing 'helping...' để nối mượt mệnh đề giá trị."
      },
      {
        id: "exp_l6_u2_2",
        english: "In yesterday's client call, jumping straight to technical details made executives tune out.",
        ipa: "/ɪn ˈjestərdeɪz ˈklaɪənt kɔːl ˈdʒʌmpɪŋ streɪt tə ˈteknɪkəl ˈdiːteɪlz meɪd ɪɡˈzekjətɪvz tuːn aʊt/",
        vietnamese: "Ở cuộc gọi khách hàng hôm qua, việc đi thẳng vào chi tiết kỹ thuật khiến ban giám đốc bị mất tập trung.",
        contextVi: "Góp ý theo khung SBI (Situation -> Behavior -> Impact): nhận xét hành vi cụ thể và tác động, không công kích con người.",
        exampleEn: "During Friday's standup, interrupting twice made junior members hesitant to speak up.",
        exampleVi: "Trong buổi họp thứ Sáu, việc ngắt lời 2 lần khiến các bạn mới ngại phát biểu.",
        alternatives: [
          "One observation from yesterday's meeting: when we skipped the summary, the client looked lost.",
          "What I noticed in the deck was that dense text diluted your main message."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'tune out' = không còn chú ý / mất tập trung."
      },
      {
        id: "exp_l6_u2_3",
        english: "One tweak that would make your pitch land even stronger is leading with the takeaway.",
        ipa: "/wʌn twiːk ðæt wʊd meɪk jʊr pɪtʃ lænd ˈiːvən ˈstrɔːŋɡər ɪz ˈliːdɪŋ wɪð ðə ˈteɪkəweɪ/",
        vietnamese: "Một điều chỉnh nhỏ giúp bài trình bày của bạn ấn tượng hơn nữa là đưa kết luận chính lên đầu.",
        contextVi: "Đưa lời khuyên hành động tích cực sau phần nhận xét.",
        exampleEn: "One small tweak for next time: start with the ROI slide before diving into methodology.",
        exampleVi: "Một chỉnh nhỏ cho lần tới: bắt đầu bằng slide ROI trước khi đi sâu vào phương pháp.",
        alternatives: [
          "Next time, opening with a 30-second summary would really elevate your presentation.",
          "To maximize impact, try framing the business outcome upfront."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'land stronger' = tạo sức nặng / chạm tới người nghe tốt hơn."
      },
      {
        id: "exp_l6_u2_4",
        english: "I really appreciate your candor—let me put that into practice in tomorrow's review.",
        ipa: "/aɪ ˈrɪəli əˈpriːʃieɪt jʊr ˈkændər let mi pʊt ðæt ˈɪntə ˈpræktɪs ɪn təˈmɑːroʊz rɪˈvjuː/",
        vietnamese: "Tôi thực sự trân trọng sự thẳng thắn của bạn — để tôi áp dụng ngay vào buổi review ngày mai.",
        contextVi: "Đáp lại feedback khó nghe một cách trưởng thành, tự tin và hướng hành động.",
        exampleEn: "Thanks for the candid feedback—I hadn't noticed that habit, and I'll definitely work on it.",
        exampleVi: "Cảm ơn góp ý thẳng thắn — trước giờ mình không để ý thói quen đó, mình chắc chắn sẽ sửa.",
        alternatives: [
          "That's a huge blind spot I needed to hear—thank you.",
          "I'm glad you brought that up; here's how I plan to adjust."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nhấn âm 1 ở 'CAN-dor' (/ˈkændər/)."
      }
    ],
    vocabulary: [
      {
        id: "voc_l6_u2_1",
        phrase: "candor / candid",
        ipa: "/ˈkændər/",
        meaningVi: "sự thẳng thắn, chân thành",
        exampleEn: "Healthy teams thrive on radical candor and mutual respect.",
        exampleVi: "Đội ngũ lành mạnh phát triển nhờ sự thẳng thắn và tôn trọng lẫn nhau.",
        collocations: ["appreciate your candor", "be candid with someone", "candid feedback"],
        vietnameseMistakeVi: "Thay cho 'honesty' khi nói về góp ý công việc sắc sảo."
      },
      {
        id: "voc_l6_u2_2",
        phrase: "tune out",
        ipa: "/tuːn aʊt/",
        meaningVi: "ngừng lắng nghe / mất tập trung",
        exampleEn: "Audiences tune out if slides are packed with tiny text.",
        exampleVi: "Khán giả sẽ mất tập trung nếu slide nhồi nhét toàn chữ nhỏ.",
        collocations: ["start to tune out", "make people tune out"],
        vietnameseMistakeVi: "Rất tự nhiên trong ngữ cảnh thuyết trình và họp."
      },
      {
        id: "voc_l6_u2_3",
        phrase: "blind spot",
        ipa: "/ˈblaɪnd spɑːt/",
        meaningVi: "điểm mù (khuyết điểm bản thân không tự nhận ra)",
        exampleEn: "Good coaching helps you spot your own blind spots.",
        exampleVi: "Sự dẫn dắt tốt giúp bạn nhìn ra những điểm mù của chính mình.",
        collocations: ["a blind spot", "uncover blind spots"],
        vietnameseMistakeVi: "Từ hay dùng trong buổi đánh giá năng lực / 1-on-1."
      },
      {
        id: "voc_l6_u2_4",
        phrase: "streamline",
        ipa: "/ˈstriːmlaɪn/",
        meaningVi: "tinh gọn, làm quy trình trơn tru hơn",
        exampleEn: "My team helps streamline cross-border vendor approvals.",
        exampleVi: "Nhóm tôi giúp tinh gọn quy trình duyệt nhà cung cấp xuyên biên giới.",
        collocations: ["streamline operations", "streamline workflows"],
        vietnameseMistakeVi: "Từ khóa cực 'đắt' khi định vị bản thân lúc networking."
      }
    ],
    modelDialogue: {
      contextVi: "Phần 1 tại hội thảo networking, phần 2 trong buổi họp góp ý 1-on-1 giữa Linh và đồng nghiệp quốc tế.",
      characters: ["Alex", "Linh"],
      lines: [
        { speaker: "Alex", english: "Hey, great questions during the Q&A! I'm Alex—what space do you work in?", vietnamese: "Chào bạn, câu hỏi ở phần Q&A lúc nãy hay lắm! Mình là Alex — bạn làm mảng nào thế?" },
        { speaker: "Linh", english: "Thanks, Alex! I'm Linh. I lead IT delivery in Ho Chi Minh City, helping global product teams streamline releases without sacrificing reliability. What brings you to the summit?", vietnamese: "Cảm ơn Alex! Mình là Linh. Mình phụ trách điều phối IT ở TP.HCM, giúp các đội sản phẩm toàn cầu tinh gọn việc phát hành mà vẫn giữ độ ổn định. Điều gì đưa bạn tới hội thảo này?" },
        { speaker: "Alex", english: "We're expanding our engineering hub in Asia! Actually, could I get your candid take on how our team presented earlier?", vietnamese: "Tụi mình đang mở rộng trung tâm kỹ thuật ở châu Á! Thực ra mình xin góc nhìn thẳng thắn của bạn về phần trình bày của team mình lúc nãy được không?" },
        { speaker: "Linh", english: "Sure—I thought your technical depth was fantastic. One small observation though: jumping straight into architecture diagrams made a few business executives tune out in the first five minutes.", vietnamese: "Được chứ — mình thấy chiều sâu kỹ thuật của các bạn rất xuất sắc. Có một nhận xét nhỏ: việc đi thẳng vào sơ đồ kiến trúc khiến vài lãnh đạo mảng kinh doanh hơi mất tập trung trong 5 phút đầu." },
        { speaker: "Alex", english: "Oh, I hadn't realized that! Any advice for our next pitch?", vietnamese: "Ồ, mình không để ý điều đó luôn! Có lời khuyên nào cho buổi thuyết trình tới không?" },
        { speaker: "Linh", english: "One tweak that would make it land even stronger is leading with the customer takeaway upfront, then walking through the diagrams.", vietnamese: "Một điều chỉnh nhỏ giúp bài nói ăn điểm hơn nữa là mở đầu bằng giá trị mang lại cho khách hàng, rồi mới đi vào sơ đồ." },
        { speaker: "Alex", english: "I really appreciate your candor—that's a blind spot I'll put into practice right away!", vietnamese: "Mình thực sự trân trọng sự thẳng thắn của bạn — đó đúng là điểm mù mình sẽ áp dụng sửa ngay!" }
      ],
      importantExpressions: [
        "I lead ... helping teams streamline...",
        "jumping straight to ... made executives tune out",
        "One tweak that would make your pitch land even stronger is...",
        "I really appreciate your candor"
      ],
      naturalAlternatives: [
        "What space do you work in? -> What industry are you in?",
        "put into practice -> apply right away"
      ],
      naturalnessNotesVi: [
        "Khi đưa feedback, nhận xét vào 'hành vi + hệ quả' ('jumping straight into... made them tune out') luôn khách quan hơn 'you are too technical'."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l6_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe phần góp ý và xác định người nói đang dùng kỹ thuật nào:",
        difficulty: 6,
        promptEn: "What feedback framework is the speaker demonstrating?",
        audioTextEn: "In yesterday's review, sharing the slides ten minutes late made the client rush through the budget. Next time, sending them a day ahead will keep the discussion calm.",
        options: [
          "Situation -> Behavior -> Impact -> Constructive tweak",
          "Personal insult without context",
          "Vague compliment with no actionable detail",
          "Refusing to give feedback"
        ],
        expectedAnswer: "Situation -> Behavior -> Impact -> Constructive tweak",
        explanationVi: "Rõ bối cảnh (yesterday's review) -> hành vi (sending late) -> tác động (client rushed) -> gợi ý sửa."
      },
      {
        id: "ex_l6_u2_lis2",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng nhất cho 'điểm yếu mình không tự thấy':",
        promptEn: "Thank you for pointing out that _____—I never noticed I spoke too fast in Q&A.",
        options: ["blind spot", "dark corner", "black eye", "empty space"],
        expectedAnswer: "blind spot",
        explanationVi: "'blind spot' = điểm mù nhận thức."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l6_u2_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing câu định vị năng lực chuyên môn khi networking:",
        difficulty: 6,
        promptEn: "I lead supply operations here, helping teams streamline workflows without raising costs.",
        promptVi: "Tôi phụ trách vận hành cung ứng ở đây, giúp các đội tinh gọn quy trình mà không tăng chi phí.",
        audioTextEn: "I lead supply operations here, helping teams streamline workflows without raising costs.",
        expectedAnswer: "I lead supply operations here, helping teams streamline workflows without raising costs.",
        explanationVi: "Nhấn ở 'lead', 'streamline', 'without raising costs'."
      },
      {
        id: "ex_l6_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu đón nhận góp ý với thái độ tự tin, cởi mở:",
        difficulty: 6,
        promptEn: "I really appreciate your candor—let me put that tweak into practice tomorrow.",
        promptVi: "Mình rất trân trọng sự thẳng thắn của bạn — để mình áp dụng điều chỉnh đó ngay ngày mai.",
        audioTextEn: "I really appreciate your candor—let me put that tweak into practice tomorrow.",
        expectedAnswer: "I really appreciate your candor—let me put that tweak into practice tomorrow.",
        explanationVi: "Âm /ʃ/ trong 'appreciate', nhấn âm 1 ở 'CAN-dor'."
      },
      {
        id: "ex_l6_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt lời góp ý 1-on-1 tinh tế bằng tiếng Anh:",
        difficulty: 6,
        promptVi: "Trong cuộc họp hôm qua, việc bạn nói quá nhiều thuật ngữ khiến khách hàng hơi mất tập trung. Một chỉnh sửa nhỏ giúp bài trình bày ấn tượng hơn là giải thích bằng ví dụ đời thường.",
        expectedAnswer: "In yesterday's meeting, using too much jargon made the client tune out a bit. One tweak that would make your pitch land stronger is explaining with everyday examples.",
        alternativeAnswers: [
          "During yesterday's call, diving deep into jargon caused the client to lose focus. Next time, using simple examples would make your point land much better."
        ],
        requiredKeywordGroups: [["yesterday", "meeting", "call"], ["jargon", "technical", "tune out", "focus"], ["tweak", "stronger", "land", "examples", "simple"]],
        mechanicalVietlishExample: "Yesterday meeting you speak too difficult words, customer sleep.",
        explanationVi: "Nhận xét hành vi + tác động ('tune out') + gợi ý cải thiện tích cực."
      },
      {
        id: "ex_l6_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Đáp lại câu hỏi tại một sự kiện networking chuyên nghiệp:",
        difficulty: 6,
        promptEn: "Nice to meet you! What's your focus right now, and what kind of partners are you hoping to meet here?",
        promptVi: "Rất vui được gặp bạn! Hiện tại bạn đang tập trung mảng nào và bạn muốn kết nối với đối tác ra sao tại sự kiện này?",
        audioTextEn: "Nice to meet you! What's your focus right now, and what kind of partners are you hoping to meet here?",
        expectedAnswer: "Great to meet you! I lead product delivery, helping fintech teams cut release bottlenecks. Right now I'm hoping to connect with cloud partners expanding across Southeast Asia. How about you?",
        alternativeAnswers: [
          "Thanks! I specialize in strategic sourcing for electronics manufacturing, helping factories reduce single-vendor risk. I'd love to meet logistics innovators here."
        ],
        requiredKeywordGroups: [["lead", "specialize", "focus", "helping", "work"], ["connect", "meet", "partners", "hoping", "about you"]],
        explanationVi: "Gồm 3 nhịp: Vai trò + Giá trị tạo ra -> Mục tiêu kết nối -> Hỏi lại."
      },
      {
        id: "ex_l6_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai buổi góp ý 1-on-1 với đồng nghiệp thân thiết:",
        difficulty: 6,
        rolePlayRoleVi: "Team Lead / Đồng nghiệp cấp cao",
        rolePlayPartnerVi: "Jordan (thành viên có năng lực tốt nhưng thuyết trình quá dài dòng)",
        rolePlayObjectiveVi: "Khen điểm mạnh, góp ý theo SBI (tình huống -> hành vi -> tác động) và gợi ý 1 điều chỉnh cụ thể.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hey, thanks for grabbing coffee for our 1-on-1. How do you think my Q3 deck went with leadership yesterday?",
            partnerLineVi: "Chào bạn, cảm ơn đã ngồi cà phê 1-on-1. Bạn thấy bài thuyết trình Q3 của mình với ban lãnh đạo hôm qua sao?",
            learnerGoalVi: "Khen điểm mạnh thật trước, rồi dùng SBI chỉ ra chỗ làm lãnh đạo mất tập trung.",
            suggestedEn: "Your data analysis was spot-on! One observation though: spending fifteen minutes on background details made the directors tune out before your main recommendation.",
            expectedKeywords: ["great", "strong", "analysis", "observation", "though", "tune out", "background", "details", "long"]
          },
          {
            partnerLineEn: "Oh, good to know! What should I change for next month's board update?",
            partnerLineVi: "Ồ, may mà biết! Tháng sau họp ban giám đốc mình nên đổi gì?",
            learnerGoalVi: "Đưa 1 gợi ý điều chỉnh ('One tweak that would make it land stronger...').",
            suggestedEn: "One tweak that would make it land much stronger is leading with the headline takeaway in minute one, and keeping background slides in the appendix.",
            expectedKeywords: ["tweak", "land", "stronger", "leading", "summary", "takeaway", "upfront", "appendix"]
          }
        ],
        expectedAnswer: "Your data was strong, though long background details made leadership tune out. One tweak to land stronger is leading with the takeaway upfront.",
        requiredKeywordGroups: [["strong", "great", "tune out", "details"], ["tweak", "land", "takeaway", "upfront", "summary"]]
      },
      {
        id: "ex_l6_u2_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói 60 giây bài giới thiệu định vị chuyên môn của bạn tại một hội nghị quốc tế.",
        difficulty: 6,
        promptEn: "Deliver a 60-second executive networking introduction: who you are, the measurable value you help teams/clients achieve, one current trend you're exploring, and an open question to spark conversation.",
        promptVi: "Nói 60 giây giới thiệu định vị bản thân tại sự kiện quốc tế: bạn là ai, giá trị bạn tạo ra cho đội ngũ/khách hàng, một xu hướng bạn đang quan tâm và câu hỏi mở kết nối.",
        suggestedStructureVi: [
          "1. Định vị: I lead / specialize in..., helping [who] [achieve what].",
          "2. Thành quả / Bối cảnh: Recently we streamlined...",
          "3. Xu hướng quan tâm & Câu hỏi mở: Lately I've been exploring... What's your take on...?"
        ],
        targetDurationSec: 60,
        expectedAnswer: "Great to meet you! I'm Minh, and I lead procurement operations here in Ho Chi Minh City, helping manufacturing teams streamline supplier sourcing and cut lead-time risks. Recently we transitioned key lines to dual-sourcing, which saved twelve percent in disruption costs. Lately I've been exploring how AI forecasting helps mid-sized factories stay agile. What space are you focused on, and are you seeing similar supply shifts in your market?",
        requiredKeywordGroups: [["lead", "specialize", "work", "helping"], ["streamline", "cut", "saved", "risk", "value", "improve"], ["you", "what", "how", "exploring"]],
        scoringCriteriaVi: [
          "Không đọc liệt kê chức danh khô khan",
          "Thể hiện rõ giá trị mang lại ('helping... achieve...')",
          "Mở đường tự nhiên cho đối phương chia sẻ lại"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l6_u2_1",
        categoryVi: "Góp ý đánh giá con người thay vì hành vi cụ thể",
        incorrectEn: "You are always too slow and disorganized in client meetings.",
        correctEn: "In the last two client meetings, starting without an agenda made the call run over time.",
        naturalEn: "One observation from the last call: opening with a two-minute agenda would really keep us focused.",
        explanationVi: "Không dán nhãn tính cách ('always too slow / disorganized'). Chỉ nói về hành vi cụ thể trong một tình huống cụ thể và tác động của nó.",
        fixExercise: {
          id: "ex_l6_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Chuyển nhận xét mang tính chỉ trích sau sang góp ý xây dựng (SBI):",
          promptEn: "You always make boring slides with too many words.",
          expectedAnswer: "In yesterday's presentation, packing dense text on the slides made the client tune out—one tweak is cutting each slide to three bullet points.",
          alternativeAnswers: ["One observation on yesterday's deck: dense paragraphs diluted your message. Using short bullet points would make it land stronger."],
          requiredKeywordGroups: [["slide", "deck", "presentation", "text"], ["tune out", "message", "tweak", "land", "bullet", "short"]],
          mechanicalVietlishExample: "You always make boring slides with too many words.",
          explanationVi: "Bỏ 'You always make boring...' — tập trung vào slide cụ thể và cách cải thiện."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l6_u2_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng cho 'sự thẳng thắn xây dựng':",
        promptEn: "I value your _____ in this 1-on-1—it really helps me grow.",
        options: ["candor", "candle", "candy", "caution"],
        expectedAnswer: "candor",
        explanationVi: "'candor' = sự thẳng thắn chân thành."
      },
      {
        id: "ex_l6_u2_qr2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 2 từ cho cụm 'ngừng lắng nghe / mất tập trung':",
        promptEn: "If you open with five minutes of raw data, executives start to _____ _____.",
        expectedAnswer: "tune out",
        explanationVi: "'tune out' = ngừng chú ý."
      },
      {
        id: "ex_l6_u2_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu phản hồi cầu tiến khi nhận góp ý:",
        orderingItems: ["I really", "appreciate your candor—", "let me put that", "into practice."],
        expectedAnswer: "I really appreciate your candor—let me put that into practice.",
        explanationVi: "Ghi nhận + cam kết thực hành ngay."
      },
      {
        id: "ex_l6_u2_qr4",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Cách tự giới thiệu nào tạo ấn tượng mạnh nhất khi networking?",
        promptEn: "A senior partner asks what you do at a conference:",
        options: [
          "I lead cloud architecture, helping fintech teams handle peak traffic with zero downtime.",
          "I am just an IT staff in Vietnam.",
          "My name is Minh and I'm 28 years old, I like football.",
          "I do many tasks that my manager tells me."
        ],
        expectedAnswer: "I lead cloud architecture, helping fintech teams handle peak traffic with zero downtime.",
        explanationVi: "Nêu vai trò + đối tượng phục vụ + kết quả tạo ra."
      }
    ],
    finalChallenge: {
      id: "fc_l6_u2",
      scenarioVi: "Bạn có một buổi 1-on-1 với đồng nghiệp cấp dưới vừa thuyết trình chưa tốt trước khách hàng, nhưng đồng thời bạn muốn khích lệ bạn ấy.",
      promptEn: "Deliver a 75-second coaching conversation: start with a genuine strength, give SBI feedback on what caused the client to tune out, suggest one actionable tweak, and check how they feel.",
      promptVi: "Thực hiện 75 giây trao đổi góp ý: khen 1 điểm mạnh thật, nêu nhận xét theo SBI về nguyên nhân khách hàng mất tập trung, gợi ý 1 điều chỉnh cụ thể và hỏi cảm nhận của bạn ấy.",
      targetDurationSec: 75,
      requiredCheckpointsVi: [
        "Ghi nhận điểm mạnh thật sự",
        "Nêu Tình huống -> Hành vi -> Tác động (SBI)",
        "Đưa ra 1 điều chỉnh cụ thể (One tweak...)",
        "Đặt câu hỏi mở để đối thoại hai chiều"
      ],
      requiredKeywordGroups: [["great", "strong", "appreciated", "well"], ["yesterday", "meeting", "client", "tune out", "focus"], ["tweak", "land", "takeaway", "summary", "next time"], ["think", "feel", "sound", "thoughts"]],
      recommendedExpressions: [
        "jumping straight to ... made ... tune out",
        "One tweak that would make it land even stronger is...",
        "How does that sound to you?"
      ],
      sampleAnswerEn: "First off, I really appreciated how thoroughly you prepared the financial model yesterday—your grasp of the numbers gave the client real confidence. One observation I wanted to share candidly: in the first ten minutes, jumping straight into spreadsheet formulas made the client's VP tune out before you reached your main recommendation. One tweak that would make your pitch land even stronger next time is opening with a sixty-second executive takeaway upfront, then walking into the model only if they ask. How does that sound to you for Thursday's follow-up?",
      sampleAnswerVi: "Trước hết, mình thực sự đánh giá cao việc bạn chuẩn bị mô hình tài chính rất kỹ hôm qua — sự nắm chắc số liệu của bạn tạo niềm tin rõ rệt cho khách. Có một nhận xét mình muốn chia sẻ thẳng thắn: trong 10 phút đầu, việc đi thẳng vào công thức bảng tính khiến phó giám đốc bên khách hơi mất tập trung trước khi bạn tới được đề xuất chính. Một chỉnh sửa nhỏ giúp bài trình bày lần tới ăn điểm hơn là mở đầu bằng 60 giây tóm tắt kết luận, rồi chỉ đi sâu vào bảng tính khi họ hỏi. Bạn thấy hướng đó cho buổi gặp thứ Năm tới thế nào?",
      selfCheckCriteriaVi: [
        "Không dán nhãn cá nhân tiêu cực",
        "Khung SBI rõ ràng và mang tính nâng đỡ",
        "Kết thúc bằng câu hỏi mở hai chiều"
      ]
    }
  },

  // 13. PROFICIENT (921-990) — L7_U1_CRITICAL_DEBATE
  {
    id: "L7_U1_CRITICAL_DEBATE",
    topicId: "T_DEBATE",
    pillarId: "ADVANCED_COMMUNICATION",
    levelId: "PROFICIENT",
    difficulty: 7,
    estimatedMinutes: 13,
    title: "Defending Opinions & Spontaneous Tough Q&A",
    subtitleVi: "Phản biện đa chiều, thừa nhận góc nhìn đối lập và ứng biến tức thì",
    learningObjectivesVi: [
      "Câu giờ tự nhiên để tổ chức suy nghĩ khi gặp câu hỏi hóc búa bất ngờ",
      "Sử dụng cấu trúc nhượng bộ -> phản đề ('While it's true that..., the broader picture is...')",
      "Bảo vệ quan điểm sắc bén trên các chủ đề phức tạp (AI, tự động hóa, chiến lược)"
    ],
    realLifeScenarioVi: "Phiên chất vấn chiến lược với ban lãnh đạo hoặc tranh luận về tác động của AI/tự động hóa tới mô hình vận hành công ty.",
    expectedSpeakingOutcomeVi: "Ứng biến 90 giây bảo vệ quan điểm đa chiều trước câu hỏi phản biện gay gắt.",
    warmUp: {
      situationVi: "Giám đốc chất vấn bất ngờ: 'Nếu áp dụng AI tự động hóa hết, liệu đội ngũ mình có mất đi sự sáng tạo và gắn kết với khách hàng không?' — Bạn ứng biến ngay trong 2–3 câu thế nào?",
      openQuestionEn: "Playing devil's advocate here: won't leaning heavily on AI tools make our team's communication feel robotic and generic?",
      openQuestionVi: "Đặt góc nhìn phản biện chút nhé: liệu việc dựa nhiều vào công cụ AI có làm giao tiếp của đội mình trở nên máy móc và đại trà không?",
      sampleAnswerEn: "That's a fair challenge—on the surface, over-relying on templates does risk sounding generic. Yet used thoughtfully, AI handles repetitive drafting so our people can invest far more human judgment where it counts.",
      sampleAnswerVi: "Đó là một chất vấn rất đáng suy ngẫm — thoạt nhìn, lạm dụng mẫu sẵn đúng là dễ bị đại trà. Tuy nhiên nếu dùng có chủ đích, AI gánh phần nháp lặp lại để con người dồn trọn trí tuệ và sự tinh tế vào những chỗ quyết định.",
      activationPromptsEn: [
        "That's a nuanced question...",
        "While I grant that..., the flip side is...",
        "If we zoom out for a second..."
      ],
      miniDialogue: [
        { speaker: "Board", english: "Why shouldn't we wait a year before investing?", vietnamese: "Tại sao chúng ta không đợi thêm một năm rồi hẵng đầu tư?" },
        { speaker: "Lan", english: "To frame this candidly, waiting feels safer short-term, yet the compounding cost of falling behind our competitors is far steeper.", vietnamese: "Nói thẳng thì chờ đợi có vẻ an toàn ngắn hạn, nhưng cái giá tích lũy của việc tụt lại sau đối thủ lớn hơn nhiều." }
      ]
    },
    expressions: [
      {
        id: "exp_l7_u1_1",
        english: "That's a nuanced question—let me unpack it from two angles.",
        ipa: "/ðæts ə ˈnuːɑːnst ˈkwestʃən let mi ʌnˈpæk ɪt frʌm tuː ˈæŋɡəlz/",
        vietnamese: "Đó là một câu hỏi nhiều tầng nghĩa — hãy để tôi bóc tách từ hai góc độ.",
        contextVi: "Cách câu giờ đẳng cấp nhất khi bị hỏi bất ngờ: vừa cho bạn 3 giây suy nghĩ, vừa thể hiện tư duy sâu.",
        exampleEn: "That's a great challenge. Let me unpack the short-term cost versus the long-term payoff.",
        exampleVi: "Câu phản biện rất hay. Hãy để tôi bóc tách chi phí ngắn hạn so với lợi ích dài hạn.",
        alternatives: [
          "To look at this through two lenses...",
          "If we zoom out for a second, there are two sides to consider."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'nuanced' đọc /ˈnuːɑːnst/ (2 âm tiết, bật đuôi /st/)."
      },
      {
        id: "exp_l7_u1_2",
        english: "While I grant that the upfront cost is steep, the cost of inaction is far higher.",
        ipa: "/waɪl aɪ ɡrænt ðæt ði ˈʌpfrʌnt kɔːst ɪz stiːp ðə kɔːst əv ɪnˈækʃən ɪz fɑːr ˈhaɪər/",
        vietnamese: "Dù tôi thừa nhận chi phí ban đầu khá cao, cái giá của việc không hành động còn đắt hơn nhiều.",
        contextVi: "Cấu trúc 'Concession + Pivot' (Thừa nhận rồi xoay trục) giúp phản biện cực kỳ thuyết phục.",
        exampleEn: "While it's true that migration takes effort, staying on legacy systems bottlenecks every launch.",
        exampleVi: "Dù đúng là việc chuyển đổi tốn công, giữ hệ thống cũ sẽ làm nghẽn mọi đợt ra mắt.",
        alternatives: [
          "Granted, there are short-term growing pains; however, in the broader picture...",
          "Admittedly, X is a valid concern—that said, Y outweighs it because..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nhấn mạnh tương phản ở 'upfront cost' và 'cost of inaction'."
      },
      {
        id: "exp_l7_u1_3",
        english: "Playing devil's advocate, what happens if our core assumption turns out to be wrong?",
        ipa: "/ˈpleɪɪŋ ˈdevəlz ˈædvəkət wʌt ˈhæpənz ɪf aʊər kɔːr əˈsʌmpʃən tɜːrnz aʊt tə bi rɔːŋ/",
        vietnamese: "Đóng vai người phản biện ngược lại nhé, chuyện gì xảy ra nếu giả định cốt lõi của ta sai?",
        contextVi: "Dùng để tự kiểm thử chiến lược của đội ngũ trước khi trình lên cấp cao.",
        exampleEn: "Playing devil's advocate, could expanding too fast dilute our service quality?",
        exampleVi: "Thử đặt góc nhìn phản biện xem: mở rộng quá nhanh có làm loãng chất lượng dịch vụ không?",
        alternatives: [
          "To stress-test this idea...",
          "Let's challenge our own assumption for a moment."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Chữ 'w' trong 'wrong' câm (/rɔːŋ/)."
      },
      {
        id: "exp_l7_u1_4",
        english: "On balance, the evidence tilts strongly in favor of a phased rollout.",
        ipa: "/ɑːn ˈbæləns ðə ˈevɪdəns tɪlts ˈstrɔːŋli ɪn ˈfeɪvər əv ə feɪzd ˈroʊlaʊt/",
        vietnamese: "Cân nhắc tổng thể, các dữ kiện nghiêng mạnh về phương án triển khai theo từng giai đoạn.",
        contextVi: "Câu chốt tổng kết tranh luận cực kỳ điềm tĩnh và khách quan.",
        exampleEn: "On balance, hybrid collaboration outperforms rigid mandates in retention.",
        exampleVi: "Xét tổng thể, mô hình làm việc kết hợp vượt trội hơn quy định cứng nhắc về giữ chân nhân sự.",
        alternatives: [
          "All things considered, the case for X is compelling.",
          "Taken together, the upside clearly outweighs the downside."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Cụm 'On balance' = xét trên tổng thể mọi mặt."
      }
    ],
    vocabulary: [
      {
        id: "voc_l7_u1_1",
        phrase: "nuanced",
        ipa: "/ˈnuːɑːnst/",
        meaningVi: "đa sắc thái, tinh tế (không trắng-đen cực đoan)",
        exampleEn: "Remote work productivity is a nuanced topic that depends heavily on management culture.",
        exampleVi: "Năng suất làm việc từ xa là chủ đề nhiều khía cạnh, phụ thuộc lớn vào văn hóa quản lý.",
        collocations: ["a nuanced view", "a nuanced discussion"],
        vietnameseMistakeVi: "Thay cho 'complicated/difficult' khi muốn tỏ ra sâu sắc."
      },
      {
        id: "voc_l7_u1_2",
        phrase: "cost of inaction",
        ipa: "/kɔːst əv ɪnˈækʃən/",
        meaningVi: "cái giá phải trả nếu không làm gì cả",
        exampleEn: "Executives often underestimate the hidden cost of inaction.",
        exampleVi: "Ban lãnh đạo thường đánh giá thấp cái giá ngầm của việc chần chừ không hành động.",
        collocations: ["the cost of inaction", "outweigh the upfront cost"],
        vietnameseMistakeVi: "Cụm từ thuyết phục cực mạnh trong tranh luận đầu tư."
      },
      {
        id: "voc_l7_u1_3",
        phrase: "devil's advocate",
        ipa: "/ˈdevəlz ˈædvəkət/",
        meaningVi: "người đóng vai phản biện trái chiều để kiểm thử ý tưởng",
        exampleEn: "Let me play devil's advocate for two minutes before we vote.",
        exampleVi: "Để tôi đóng vai phản biện 2 phút trước khi mọi người biểu quyết nhé.",
        collocations: ["play devil's advocate"],
        vietnameseMistakeVi: "Giúp bạn hỏi khó đồng nghiệp mà không khiến họ cảm thấy bị công kích cá nhân."
      },
      {
        id: "voc_l7_u1_4",
        phrase: "zoom out",
        ipa: "/zuːm aʊt/",
        meaningVi: "lùi lại nhìn bức tranh tổng thể lớn hơn",
        exampleEn: "If we zoom out, this technical hurdle is tiny compared to the market opportunity.",
        exampleVi: "Nếu lùi lại nhìn toàn cảnh, trở ngại kỹ thuật này rất nhỏ so với cơ hội thị trường.",
        collocations: ["zoom out to the big picture", "step back and zoom out"],
        vietnameseMistakeVi: "Đối lập với 'zoom in' (soi chi tiết)."
      }
    ],
    modelDialogue: {
      contextVi: "Phiên tranh luận cấp điều hành về việc có nên đầu tư mạnh vào tự động hóa và đào tạo lại nhân sự trong năm tới.",
      characters: ["Director", "Vy"],
      lines: [
        { speaker: "Director", english: "Vy, our board is skeptical. Won't investing heavily in automation just inflate costs while creating pushback from staff?", vietnamese: "Vy này, hội đồng quản trị đang nghi ngờ. Liệu đầu tư mạnh vào tự động hóa có chỉ làm phình chi phí và gây phản ứng ngược từ nhân viên không?" },
        { speaker: "Vy", english: "That's a nuanced question—let me unpack it from two angles: financial return and team morale.", vietnamese: "Đó là một câu hỏi rất nhiều khía cạnh — hãy để em bóc tách từ hai góc độ: hiệu quả tài chính và tinh thần đội ngũ." },
        { speaker: "Vy", english: "While I grant that the upfront cost is steep and change makes people anxious, the cost of inaction is far higher. Right now, skilled staff spend thirty percent of their week copying data manually.", vietnamese: "Dù em thừa nhận chi phí ban đầu khá cao và sự thay đổi khiến mọi người lo lắng, cái giá của việc đứng yên còn đắt hơn nhiều. Hiện tại, nhân sự giỏi đang tốn 30% tuần làm việc chỉ để nhập liệu thủ công." },
        { speaker: "Director", english: "Playing devil's advocate, what if the new tool fails to deliver those savings in six months?", vietnamese: "Đóng vai phản biện nhé: lỡ công cụ mới không mang lại mức tiết kiệm đó sau 6 tháng thì sao?" },
        { speaker: "Vy", english: "If we zoom out, we don't have to bet the whole budget at once. We can run a ninety-day pilot on one workflow with clear success metrics. On balance, the evidence tilts strongly in favor of starting small and scaling what works.", vietnamese: "Nếu nhìn bức tranh rộng hơn, mình không cần đặt cược toàn bộ ngân sách một lúc. Ta có thể chạy thử nghiệm 90 ngày trên 1 quy trình với chỉ số đo lường rõ ràng. Xét tổng thể, mọi dữ kiện đều nghiêng về hướng bắt đầu nhỏ và nhân rộng cái hiệu quả." }
      ],
      importantExpressions: [
        "That's a nuanced question—let me unpack it from two angles.",
        "While I grant that..., the cost of inaction is far higher.",
        "If we zoom out...",
        "On balance, the evidence tilts strongly in favor of..."
      ],
      naturalAlternatives: [
        "the board is skeptical -> leadership has reservations",
        "bet the whole budget -> commit all capital upfront"
      ],
      naturalnessNotesVi: [
        "Ngắt nghỉ 0.5s trước khi nói 'On balance...' tạo trọng lượng uy tín của người lãnh đạo."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l7_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe lập luận và nhận diện kỹ thuật phản biện được sử dụng:",
        difficulty: 7,
        promptEn: "What persuasive structure does the speaker use?",
        audioTextEn: "While I grant that training takes managers away from daily tasks, the cost of leaving new hires unsupported is much higher turnover down the road.",
        options: [
          "Concession (grants the cost) followed by a stronger counter-argument (cost of inaction)",
          "Ignoring the objection completely",
          "Purely emotional storytelling with no logic",
          "Repeating the same sentence twice"
        ],
        expectedAnswer: "Concession (grants the cost) followed by a stronger counter-argument (cost of inaction)",
        explanationVi: "Mô hình 'While I grant that X, Y is far higher' là vũ khí tranh luận đỉnh cao."
      },
      {
        id: "ex_l7_u1_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 cụm 3 từ có nghĩa 'lùi lại nhìn toàn cảnh':",
        promptEn: "If we _____ _____ for a moment, this short-term dip won't affect our five-year goal.",
        audioTextEn: "If we zoom out for a moment, this short-term dip won't affect our five-year goal.",
        expectedAnswer: "zoom out",
        alternativeAnswers: ["step back"],
        explanationVi: "'zoom out' = mở rộng góc nhìn ra toàn cảnh."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l7_u1_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing theo nhịp nói điềm tĩnh, ngắt nghỉ uy lực:",
        difficulty: 7,
        promptEn: "While I grant that the upfront cost is steep, the cost of inaction is far higher.",
        promptVi: "Dù tôi thừa nhận chi phí ban đầu cao, cái giá của việc không hành động còn đắt hơn nhiều.",
        audioTextEn: "While I grant that the upfront cost is steep, the cost of inaction is far higher.",
        expectedAnswer: "While I grant that the upfront cost is steep, the cost of inaction is far higher.",
        explanationVi: "Nhấn mạnh cặp tương phản 'upfront cost' vs 'cost of inaction'."
      },
      {
        id: "ex_l7_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu tổng kết tranh luận trang trọng:",
        difficulty: 7,
        promptEn: "That's a nuanced question—on balance, the evidence tilts strongly in favor of a phased rollout.",
        promptVi: "Đó là câu hỏi nhiều khía cạnh — cân nhắc tổng thể, dữ kiện nghiêng mạnh về việc triển khai theo từng giai đoạn.",
        audioTextEn: "That's a nuanced question—on balance, the evidence tilts strongly in favor of a phased rollout.",
        expectedAnswer: "That's a nuanced question—on balance, the evidence tilts strongly in favor of a phased rollout.",
        explanationVi: "Bật rõ âm cuối ở 'nuanced' và 'tilts'."
      },
      {
        id: "ex_l7_u1_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt lập luận nhượng bộ -> phản đề sau sang tiếng Anh cấp C1:",
        difficulty: 7,
        promptVi: "Mặc dù đúng là làm việc từ xa khiến việc kết nối ngẫu nhiên khó hơn, xét tổng thể sự linh hoạt giúp công ty giữ chân nhân tài giỏi hơn nhiều.",
        expectedAnswer: "While I grant that remote work makes spontaneous bonding harder, on balance the flexibility tilts strongly in favor of retaining top talent.",
        alternativeAnswers: [
          "Granted, remote setups reduce casual hallway chats; however, when you zoom out, flexibility dramatically boosts retention of top performers."
        ],
        requiredKeywordGroups: [["grant", "granted", "while", "admittedly"], ["remote", "bonding", "casual"], ["balance", "zoom out", "flexibility", "retain", "talent"]],
        mechanicalVietlishExample: "Although work at home hard meet people, but flexible good for keep good staff.",
        explanationVi: "Dùng 'While I grant that... on balance...' tạo sự thuyết phục chín chắn, tránh 'Although... but...' (lỗi thừa từ)."
      },
      {
        id: "ex_l7_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Ứng biến ngay trước câu hỏi bất ngờ kiểu 'devil's advocate':",
        difficulty: 7,
        promptEn: "If your strategy is so effective, why hasn't our biggest competitor adopted it yet?",
        promptVi: "Nếu chiến lược của bạn hiệu quả thế, tại sao đối thủ lớn nhất của chúng ta vẫn chưa áp dụng?",
        audioTextEn: "If your strategy is so effective, why hasn't our biggest competitor adopted it yet?",
        expectedAnswer: "That's a nuanced question—let me unpack two reasons. First, large incumbents are often locked into legacy contracts that make rapid shifts risky. Second, that exact gap is our window of opportunity: moving first lets us capture the agile mid-market before they react.",
        alternativeAnswers: [
          "Granted, it looks unusual at first glance. Yet if we zoom out, legacy players rarely move early because their current model cannibalizes new ideas—which gives us a clear first-mover advantage."
        ],
        requiredKeywordGroups: [["nuanced", "angle", "reason", "first", "zoom out", "granted"], ["legacy", "advantage", "opportunity", "first", "competitor"]],
        explanationVi: "Dùng 3 giây đầu để mở khung ('That's a nuanced question...'), rồi chia 2 ý sắc bén."
      },
      {
        id: "ex_l7_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai bảo vệ đề xuất chiến lược trước thành viên hội đồng khó tính:",
        difficulty: 7,
        rolePlayRoleVi: "Trưởng bộ phận trình bày chiến lược",
        rolePlayPartnerVi: "Mr. Sterling (Board Advisor)",
        rolePlayObjectiveVi: "Trả lời chất vấn thẳng, giữ vững lập luận bằng concession + bằng chứng và đề xuất thử nghiệm có kiểm soát.",
        rolePlayTurns: [
          {
            partnerLineEn: "Your proposal sounds idealistic. Why should we spend capital upgrading our vendor platform when the old spreadsheet process still works?",
            partnerLineVi: "Đề xuất của bạn nghe hơi lý tưởng hóa. Tại sao phải tốn vốn nâng cấp nền tảng nhà cung cấp khi quy trình bảng tính cũ vẫn chạy?",
            learnerGoalVi: "Dùng cấu trúc 'While I grant that... the cost of inaction...' để phản đề sắc nét.",
            suggestedEn: "While I grant that spreadsheets have zero licensing cost, the hidden cost of inaction is huge—manual errors and slow RFQ cycles already cost us five percent in missed volume rebates.",
            expectedKeywords: ["grant", "spreadsheets", "cost", "inaction", "errors", "manual", "hidden", "rebates", "risk"]
          },
          {
            partnerLineEn: "Interesting. Still, playing devil's advocate, what if adoption lags and we waste the whole budget?",
            partnerLineVi: "Thú vị đấy. Nhưng đóng vai phản biện nhé, lỡ nhân viên ngại dùng và ta lãng phí cả ngân sách thì sao?",
            learnerGoalVi: "Zoom out và đề xuất thí điểm đo lường được (phased pilot) để chốt đồng thuận.",
            suggestedEn: "If we zoom out, we eliminate that downside with a phased rollout: a sixty-day pilot with one procurement team and strict ROI gates before unlocking the full budget.",
            expectedKeywords: ["zoom out", "phased", "pilot", "on balance", "roi", "metrics", "risk", "rollout"]
          }
        ],
        expectedAnswer: "While I grant spreadsheets seem cheap, the cost of inaction is steep. If we zoom out, a phased pilot protects our budget; on balance, the evidence favors moving forward.",
        requiredKeywordGroups: [["grant", "cost", "inaction", "manual"], ["zoom out", "pilot", "phased", "on balance"]]
      },
      {
        id: "ex_l7_u1_spk_f",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Thử thách 90 giây: Tranh luận đa chiều chủ đề trừu tượng và bảo vệ quan điểm cá nhân.",
        difficulty: 7,
        promptEn: "Speak for 90 seconds defending your stance on this debate topic: 'Should companies prioritize rapid AI/automation adoption even if it disrupts traditional roles, or move slowly?' Use concession, zooming out, and a balanced conclusion.",
        promptVi: "Nói 90 giây bảo vệ quan điểm về chủ đề tranh luận: 'Doanh nghiệp nên ưu tiên ứng dụng nhanh AI/tự động hóa dù làm thay đổi các vai trò truyền thống, hay nên đi chậm lại?' Dùng kỹ thuật nhượng bộ, nhìn toàn cảnh và kết luận cân bằng.",
        suggestedStructureVi: [
          "1. Đặt vấn đề đa chiều (15s): That's a nuanced debate...",
          "2. Thừa nhận mặt trái (25s): While I grant that rapid change creates anxiety...",
          "3. Phản đề & Bằng chứng (30s): Yet the cost of inaction... If we zoom out...",
          "4. Kết luận cân bằng (20s): On balance, the smartest path is..."
        ],
        targetDurationSec: 90,
        expectedAnswer: "That's a nuanced question that every leadership team is wrestling with right now. While I grant that rapid AI adoption creates short-term anxiety and disrupts familiar workflows, the cost of inaction is far steeper in competitive markets. If we zoom out, technology rarely eliminates human value—it shifts where human judgment matters most, freeing teams from repetitive tasks to focus on client trust and creative problem-solving. Playing devil's advocate, moving recklessly without reskilling staff is equally dangerous. On balance, the evidence tilts strongly in favor of moving decisively through phased pilots paired with structured upskilling.",
        requiredKeywordGroups: [["nuanced", "grant", "while", "admittedly"], ["inaction", "zoom out", "judgment", "value", "risk"], ["on balance", "phased", "pilot", "reskill", "training"]],
        scoringCriteriaVi: [
          "Lập luận hai chiều cân bằng, không cực đoan",
          "Dùng tự nhiên ít nhất 3 cụm C1 (grant, cost of inaction, zoom out, on balance)",
          "Mạch lạc và thuyết phục suốt 90 giây"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l7_u1_1",
        categoryVi: "Lặp cặp 'Although ... but ...' (lỗi dịch từ 'Tuy ... nhưng ...')",
        incorrectEn: "Although AI saves a lot of time, but it also creates new security risks.",
        correctEn: "Although AI saves a lot of time, it also creates new security risks.",
        naturalEn: "While I grant that AI saves significant time, it does introduce new security risks.",
        explanationVi: "Trong tiếng Anh, 'Although / While / Even though' đã mang nghĩa tương phản rồi — tuyệt đối KHÔNG đặt thêm 'but' ở vế sau.",
        fixExercise: {
          id: "ex_l7_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Loại bỏ lỗi 'Although ... but ...' và nâng cấp câu lên mức tự nhiên:",
          promptEn: "Although the budget is tight, but we still need to invest in training.",
          expectedAnswer: "While I grant that the budget is tight, we still need to invest in training.",
          alternativeAnswers: ["Although the budget is tight, we still need to invest in training."],
          requiredKeywordGroups: [["although", "while", "granted"], ["budget"], ["we still", "invest"]],
          mechanicalVietlishExample: "Although the budget is tight, but we still need to invest in training.",
          explanationVi: "Bỏ 'but' sau 'Although/While'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l7_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ chuẩn nhất để kiểm thử chiến lược:",
        promptEn: "Before we approve the expansion, let me play _____ and ask what could go wrong.",
        options: ["devil's advocate", "angel's lawyer", "bad critic", "opposite partner"],
        expectedAnswer: "devil's advocate",
        explanationVi: "'play devil's advocate' = đóng vai phản biện trái chiều."
      },
      {
        id: "ex_l7_u1_qr2",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn câu KHÔNG mắc lỗi ngữ pháp của người Việt:",
        promptEn: "Choose the grammatically clean C1 sentence:",
        options: [
          "While I grant that the timeline is aggressive, the upside justifies the effort.",
          "Although the timeline is aggressive, but the upside justifies the effort.",
          "According to me, I am totally agree with this direction.",
          "Explain me why we cannot more better do it."
        ],
        expectedAnswer: "While I grant that the timeline is aggressive, the upside justifies the effort.",
        explanationVi: "Không dùng 'Although... but', 'According to me', 'I am agree', hay 'more better'."
      },
      {
        id: "ex_l7_u1_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu tổng kết tranh luận:",
        orderingItems: ["On balance,", "the evidence", "tilts strongly", "in favor of a pilot."],
        expectedAnswer: "On balance, the evidence tilts strongly in favor of a pilot.",
        explanationVi: "Câu kết điềm tĩnh và khách quan."
      },
      {
        id: "ex_l7_u1_qr4",
        type: "SITUATION_RESPONSE",
        instructionVi: "Ứng biến nhanh khi bị hỏi câu quá rộng ở hội thảo:",
        promptVi: "Khán giả hỏi: 'Liệu công nghệ mới có thay thế hoàn toàn vai trò của nhân viên thu mua/IT không?' — Hãy mở lời 1 câu để câu giờ tinh tế và chia 2 góc nhìn.",
        expectedAnswer: "That's a nuanced question—let me unpack it from two angles: repetitive execution versus strategic judgment.",
        alternativeAnswers: ["If we zoom out for a second, that's a nuanced topic best unpacked from two lenses."],
        requiredKeywordGroups: [["nuanced", "unpack", "angles", "lenses", "zoom out"]],
        explanationVi: "Tạo cấu trúc trả lời ngay trong câu đầu tiên."
      }
    ],
    finalChallenge: {
      id: "fc_l7_u1",
      scenarioVi: "Bạn tham gia hội đồng phản biện chiến lược cuối năm; một thành viên cấp cao đặt câu hỏi thách thức trực tiếp đề xuất của bạn.",
      promptEn: "Deliver a 90-second rebuttal: reframe the tough question, concede the valid concern ('While I grant...'), contrast with the cost of inaction, zoom out to the strategic upside, and conclude on balance.",
      promptVi: "Nói 90 giây phản biện trước hội đồng: mở khung câu hỏi, thừa nhận lo ngại hợp lý, đối chiếu với cái giá nếu không hành động, mở rộng tầm nhìn chiến lược và chốt tổng thể.",
      targetDurationSec: 90,
      requiredCheckpointsVi: [
        "Mở khung câu hỏi (nuanced / unpack)",
        "Nhượng bộ hợp lý (While I grant...)",
        "Cái giá của việc không hành động (cost of inaction)",
        "Chốt cân bằng (On balance...)"
      ],
      requiredKeywordGroups: [["nuanced", "unpack", "angle"], ["grant", "while", "admittedly"], ["inaction", "zoom out", "risk", "value"], ["on balance", "phased", "evidence"]],
      recommendedExpressions: [
        "That's a nuanced question—let me unpack it...",
        "While I grant that..., the cost of inaction is far higher.",
        "If we zoom out...",
        "On balance, the evidence tilts strongly in favor of..."
      ],
      sampleAnswerEn: "That's a nuanced question, and I appreciate you playing devil's advocate here—let me unpack it from two angles. While I grant that upgrading our core workflow demands real upfront investment and temporary adjustment, the cost of inaction is far higher: manual bottlenecks are already eroding three percent of our margins every quarter. If we zoom out, this isn't just an IT upgrade—it's how we build the agility to win bigger regional contracts next year. To protect against downside risk, we've structured it as a ninety-day pilot with clear checkpoints. On balance, the evidence tilts strongly in favor of moving forward now.",
      sampleAnswerVi: "Đó là một câu hỏi rất nhiều khía cạnh, và tôi trân trọng góc nhìn phản biện của anh/chị — hãy để tôi bóc tách từ hai góc độ. Dù tôi thừa nhận việc nâng cấp quy trình lõi đòi hỏi đầu tư ban đầu và thời gian thích nghi tạm thời, cái giá của việc không hành động còn cao hơn nhiều: các điểm nghẽn thủ công đang bào mòn 3% biên lợi nhuận mỗi quý. Nếu nhìn toàn cảnh, đây không chỉ là nâng cấp công cụ — mà là cách ta xây dựng sự linh hoạt để thắng các hợp đồng khu vực lớn hơn năm tới. Để kiểm soát rủi ro, chúng tôi thiết kế thành thử nghiệm 90 ngày với mốc đo rõ ràng. Xét tổng thể, mọi dữ kiện đều nghiêng mạnh về việc triển khai ngay bây giờ.",
      selfCheckCriteriaVi: [
        "Giọng điềm tĩnh, tự tin, không bị cuốn vào phòng thủ",
        "Không mắc lỗi Although... but",
        "Đủ 4 cấu phần lập luận C1–C2"
      ]
    }
  },

  // 14. PROFICIENT (921-990) — L7_U2_EXECUTIVE_STORYTELLING
  {
    id: "L7_U2_EXECUTIVE_STORYTELLING",
    topicId: "T_STORYTELLING",
    pillarId: "ADVANCED_COMMUNICATION",
    levelId: "PROFICIENT",
    difficulty: 7,
    estimatedMinutes: 13,
    title: "Persuasive Storytelling & Cross-Cultural Pitch",
    subtitleVi: "Kể chuyện thuyết phục & đối thoại tinh tế đa văn hóa",
    learningObjectivesVi: [
      "Biến số liệu khô khan thành câu chuyện con người giàu cảm hứng (Executive Storytelling)",
      "Điều chỉnh sắc thái giao tiếp đa văn hóa (trực diện phương Tây vs giữ hòa khí châu Á)",
      "Hoàn thiện bài tự định vị & tầm nhìn cá nhân ở trình độ thuyết phục tự nhiên"
    ],
    realLifeScenarioVi: "Thuyết trình trước đối tác đa quốc gia và truyền cảm hứng cho đội ngũ vượt qua giai đoạn chuyển đổi khó khăn.",
    expectedSpeakingOutcomeVi: "Thực hiện bài pitch 90 giây kết hợp câu chuyện thực tế, bài học chuyển hóa và lời kêu gọi hành động.",
    warmUp: {
      situationVi: "Trước một buổi họp với đối tác từ Mỹ, Nhật và Singapore, bạn muốn mở đầu bằng một câu chuyện ngắn thay vì đọc slide dày đặc chữ.",
      openQuestionEn: "Instead of walking through twenty slides, what's the core story behind your team's transformation this year?",
      openQuestionVi: "Thay vì đi qua 20 trang slide, câu chuyện cốt lõi đằng sau sự chuyển mình của đội ngũ bạn năm nay là gì?",
      sampleAnswerEn: "Six months ago, our teams were firefighting daily delays in silos. The turning point came when we put a single shared board in front of everyone—suddenly finger-pointing turned into shared ownership.",
      sampleAnswerVi: "Sáu tháng trước, các nhóm chúng tôi suốt ngày chữa cháy các vụ trễ hạn một cách rời rạc. Bước ngoặt đến khi chúng tôi đặt một bảng theo dõi chung trước mặt mọi người — đột nhiên sự đổ lỗi biến thành tinh thần làm chủ chung.",
      activationPromptsEn: [
        "Six months ago, we kept hitting the same wall...",
        "The turning point came when...",
        "What that taught us—and why it matters to you—is..."
      ],
      miniDialogue: [
        { speaker: "Partner", english: "Your Vietnam team adapts remarkably fast across cultures.", vietnamese: "Đội ngũ Việt Nam của bạn thích nghi đa văn hóa nhanh thật đấy." },
        { speaker: "Minh", english: "Thank you! We've learned to pair direct clarity on goals with genuine care for relationships.", vietnamese: "Cảm ơn bạn! Tụi mình học cách kết hợp sự rõ ràng thẳng thắn về mục tiêu với sự trân trọng chân thành trong quan hệ hợp tác." }
      ]
    },
    expressions: [
      {
        id: "exp_l7_u2_1",
        english: "The turning point came when we stopped treating symptoms and redesigned the handoff.",
        ipa: "/ðə ˈtɜːrnɪŋ pɔɪnt keɪm wen wi stɑːpt ˈtriːtɪŋ ˈsɪmptəmz ænd ˌriːdɪˈzaɪnd ðə ˈhændɔːf/",
        vietnamese: "Bước ngoặt đến khi chúng tôi ngừng chữa phần ngọn và thiết kế lại quy trình chuyển giao.",
        contextVi: "Tạo cao trào cho câu chuyện thuyết phục — giúp người nghe nhớ mãi thông điệp của bạn.",
        exampleEn: "The turning point came when we actually sat down with warehouse staff for a full shift.",
        exampleVi: "Bước ngoặt đến khi chúng tôi thực sự ngồi làm cùng nhân viên kho trọn một ca.",
        alternatives: [
          "Everything shifted the moment we...",
          "That became our inflection point."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Dừng 0.4s sau 'The turning point' để tạo kịch tính tự nhiên."
      },
      {
        id: "exp_l7_u2_2",
        english: "Numbers tell you what happened, whereas stories explain why people should care.",
        ipa: "/ˈnʌmbərz tel ju wʌt ˈhæpənd werˈæz ˈstɔːriz ɪkˈspleɪn waɪ ˈpiːpəl ʃʊd ker/",
        vietnamese: "Số liệu cho biết chuyện gì đã xảy ra, còn câu chuyện giải thích vì sao mọi người nên quan tâm.",
        contextVi: "Câu dẫn thông minh khi trình bày dữ liệu trước các lãnh đạo đa quốc gia.",
        exampleEn: "Behind that twelve percent cost saving is a night shift team that finally gets home on time.",
        exampleVi: "Đằng sau mức tiết kiệm 12% chi phí đó là một đội ca đêm cuối cùng cũng được về nhà đúng giờ.",
        alternatives: [
          "To put a human face on these metrics...",
          "Beyond the spreadsheet, here's what this actually meant for our clients."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nhấn tương phản ở 'what happened' vs 'why people should care'."
      },
      {
        id: "exp_l7_u2_3",
        english: "To bridge both cultures, we pair upfront clarity with thoughtful follow-through.",
        ipa: "/tə brɪdʒ boʊθ ˈkʌltʃərz wi per ʌpˈfrʌnt ˈklærəti wɪð ˈθɔːtfəl ˈfɑːloʊ θruː/",
        vietnamese: "Để làm cầu nối hai nền văn hóa, chúng tôi kết hợp sự rõ ràng ngay từ đầu với sự chu đáo khi theo sát.",
        contextVi: "Diễn đạt năng lực làm việc đa văn hóa tinh tế (cân bằng giữa phong cách trực diện phương Tây và sự khéo léo châu Á).",
        exampleEn: "We try to be direct on expectations while staying warm and flexible on how teams get there.",
        exampleVi: "Chúng tôi cố gắng thẳng thắn về kỳ vọng nhưng vẫn cởi mở, linh hoạt về cách đội ngũ đạt mục tiêu.",
        alternatives: [
          "Navigating cross-cultural teams comes down to clear alignment and genuine listening.",
          "We read the room carefully without losing sight of clear accountability."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Âm /dʒ/ trong 'bridge' và âm /θ/ trong 'both', 'thoughtful', 'through'."
      },
      {
        id: "exp_l7_u2_4",
        english: "If you take one thing away from today, let it be this: trust scales faster than any process.",
        ipa: "/ɪf ju teɪk wʌn θɪŋ əˈweɪ frʌm təˈdeɪ let ɪt bi ðɪs trʌst skeɪlz ˈfæstər ðæn ˈeni ˈprɑːses/",
        vietnamese: "Nếu chỉ đọng lại một điều hôm nay, hãy nhớ điều này: niềm tin nhân rộng nhanh hơn mọi quy trình.",
        contextVi: "Câu kết bài phát biểu hoặc bài pitch tạo dư âm mạnh mẽ kiểu diễn giả quốc tế.",
        exampleEn: "If there's one takeaway today, it's that clarity is the kindest thing a leader can offer.",
        exampleVi: "Nếu có một điều đọng lại hôm nay, đó là sự rõ ràng là món quà tử tế nhất mà người dẫn dắt có thể trao.",
        alternatives: [
          "At the end of the day, what truly moves the needle is...",
          "My invitation to all of us today is simple:..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Giảm tốc độ 10% ở câu chốt cuối cùng để tạo lực nhấn."
      }
    ],
    vocabulary: [
      {
        id: "voc_l7_u2_1",
        phrase: "turning point",
        ipa: "/ˈtɜːrnɪŋ pɔɪnt/",
        meaningVi: "bước ngoặt thay đổi cục diện",
        exampleEn: "Honest customer feedback was the turning point for our redesign.",
        exampleVi: "Phản hồi thật của khách hàng chính là bước ngoặt cho đợt thiết kế lại.",
        collocations: ["a decisive turning point", "the turning point came when"],
        vietnameseMistakeVi: "Tạo cấu trúc kể chuyện 3 hồi rõ ràng."
      },
      {
        id: "voc_l7_u2_2",
        phrase: "read the room",
        ipa: "/riːd ðə ruːm/",
        meaningVi: "quan sát nắm bắt không khí và cảm xúc người nghe",
        exampleEn: "Cross-cultural leaders know how to read the room before pushing a decision.",
        exampleVi: "Lãnh đạo đa văn hóa biết cách cảm nhận không khí phòng họp trước khi thúc đẩy quyết định.",
        collocations: ["read the room well", "ability to read the room"],
        vietnameseMistakeVi: "Thành ngữ bản xứ cực tinh tế khi nói về trí tuệ cảm xúc (EQ)."
      },
      {
        id: "voc_l7_u2_3",
        phrase: "move the needle",
        ipa: "/muːv ðə ˈniːdəl/",
        meaningVi: "tạo ra thay đổi thực chất, đo đếm được",
        exampleEn: "Let's focus on the two initiatives that genuinely move the needle.",
        exampleVi: "Hãy tập trung vào hai sáng kiến thực sự tạo khác biệt rõ rệt.",
        collocations: ["genuinely move the needle", "what moves the needle"],
        vietnameseMistakeVi: "Nghe tự nhiên hơn nhiều so với 'make a big change'."
      },
      {
        id: "voc_l7_u2_4",
        phrase: "in silos",
        ipa: "/ɪn ˈsaɪloʊz/",
        meaningVi: "làm việc tách biệt cục bộ, thiếu kết nối giữa các phòng ban",
        exampleEn: "When teams operate in silos, customers feel the friction immediately.",
        exampleVi: "Khi các phòng ban làm việc cục bộ, khách hàng cảm nhận sự vấp váp ngay lập tức.",
        collocations: ["work in silos", "break down silos"],
        vietnameseMistakeVi: "Đọc /ˈsaɪloʊz/ (âm /aɪ/, không đọc /siː-loʊ/)."
      }
    ],
    modelDialogue: {
      contextVi: "Linh trình bày tầm nhìn hợp tác xuyên biên giới trước ban lãnh đạo đối tác quốc tế.",
      characters: ["Executive Partner", "Linh"],
      lines: [
        { speaker: "Executive Partner", english: "Linh, your cross-border team turned around one of our hardest accounts this year. What actually made the difference?", vietnamese: "Linh à, đội ngũ xuyên biên giới của bạn đã lật ngược tình thế ở một trong những khách hàng khó nhất năm nay. Điều gì thực sự tạo nên khác biệt?" },
        { speaker: "Linh", english: "Thank you! Nine months ago, we were operating in silos—engineering in Vietnam, procurement in Singapore, and stakeholders in Europe all chasing different metrics. Every weekly call felt like firefighting.", vietnamese: "Cảm ơn anh! Chín tháng trước tụi em làm việc rất cục bộ — kỹ thuật ở Việt Nam, thu mua ở Singapore và đối tác ở châu Âu mỗi bên đuổi một chỉ số. Cuộc họp tuần nào cũng như đi chữa cháy." },
        { speaker: "Executive Partner", english: "I remember those tense calls! What shifted?", vietnamese: "Tôi nhớ mấy cuộc gọi căng thẳng đó! Điều gì đã làm thay đổi?" },
        { speaker: "Linh", english: "The turning point came when we stopped treating symptoms and bridged both cultures deliberately: we paired direct, written clarity upfront with weekly empathetic listening sessions so nobody felt blindsided. Behind our twenty-two percent faster turnaround was a team that finally trusted each other's intent.", vietnamese: "Bước ngoặt đến khi tụi em ngừng xử lý phần ngọn và chủ động kết nối hai nền văn hóa: tụi em kết hợp sự rõ ràng thẳng thắn bằng văn bản ngay từ đầu với những buổi lắng nghe thấu cảm hằng tuần để không ai bị bất ngờ. Đằng sau tốc độ xử lý nhanh hơn 22% là một đội ngũ cuối cùng đã tin tưởng thiện chí của nhau." },
        { speaker: "Executive Partner", english: "That's a powerful story. How do we carry that into next year's expansion?", vietnamese: "Câu chuyện đầy sức nặng đấy. Làm sao ta nhân rộng điều đó vào kế hoạch mở rộng năm tới?" },
        { speaker: "Linh", english: "If you take one thing away from our journey, let it be this: clear alignment plus cultural empathy moves the needle faster than any heavy rulebook.", vietnamese: "Nếu chỉ giữ lại một điều từ hành trình của tụi em, hãy nhớ điều này: thống nhất rõ ràng cộng với thấu cảm văn hóa sẽ tạo chuyển biến nhanh hơn bất kỳ bộ quy tắc nặng nề nào." }
      ],
      importantExpressions: [
        "operating in silos",
        "The turning point came when...",
        "paired upfront clarity with empathetic listening",
        "If you take one thing away from today, let it be this:..."
      ],
      naturalAlternatives: [
        "turned around -> transformed",
        "felt blindsided -> was caught off guard"
      ],
      naturalnessNotesVi: [
        "Một câu chuyện thuyết phục chỉ cần 3 nhịp: Nút thắt (Conflict) -> Bước ngoặt (Turning point) -> Bài học chuyển hóa (Takeaway)."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l7_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe đoạn kể chuyện và xác định 'bước ngoặt' (turning point):",
        difficulty: 7,
        promptEn: "What was the turning point in the speaker's story?",
        audioTextEn: "For months our teams worked in silos, blaming each other for delays. The turning point came when we put engineers and buyers in the same weekly customer call.",
        options: [
          "Bringing engineers and buyers together onto the same weekly client call",
          "Replacing the entire staff with bots",
          "Stopping all client meetings",
          "Moving the office to another city"
        ],
        expectedAnswer: "Bringing engineers and buyers together onto the same weekly client call",
        explanationVi: "Chú ý cụm báo hiệu 'The turning point came when...'."
      },
      {
        id: "ex_l7_u2_lis2",
        type: "DIALOGUE_ORDERING",
        instructionVi: "Sắp xếp 4 phần sau thành cấu trúc Storytelling chuẩn diễn giả:",
        difficulty: 7,
        orderingItems: [
          "Six months ago, our teams were firefighting delays in silos.",
          "The turning point came when we redesigned our weekly handoff.",
          "Behind our 20% faster delivery was genuine cross-team trust.",
          "If you take one thing away today, let it be this: clarity unlocks trust."
        ],
        expectedAnswer: "Six months ago, our teams were firefighting delays in silos. The turning point came when we redesigned our weekly handoff. Behind our 20% faster delivery was genuine cross-team trust. If you take one thing away today, let it be this: clarity unlocks trust.",
        explanationVi: "Khung 4 bước: Bối cảnh căng thẳng -> Bước ngoặt -> Ý nghĩa con người -> Thông điệp đọng lại."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l7_u2_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing theo nhịp kể chuyện có ngắt nghỉ nhấn ý:",
        difficulty: 7,
        promptEn: "The turning point came when we stopped treating symptoms and redesigned the handoff.",
        promptVi: "Bước ngoặt đến khi chúng tôi ngừng chữa phần ngọn và thiết kế lại quy trình chuyển giao.",
        audioTextEn: "The turning point came when we stopped treating symptoms and redesigned the handoff.",
        expectedAnswer: "The turning point came when we stopped treating symptoms and redesigned the handoff.",
        explanationVi: "Dừng nhẹ sau 'came' và nhấn ở 'symptoms', 'redesigned'."
      },
      {
        id: "ex_l7_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu kết truyền cảm hứng với tốc độ chậm rãi, chắc chắn:",
        difficulty: 7,
        promptEn: "If you take one thing away from today, let it be this: trust moves the needle faster than any rulebook.",
        promptVi: "Nếu đọng lại một điều từ hôm nay, hãy nhớ điều này: niềm tin tạo chuyển biến nhanh hơn mọi quy tắc cứng nhắc.",
        audioTextEn: "If you take one thing away from today, let it be this: trust moves the needle faster than any rulebook.",
        expectedAnswer: "If you take one thing away from today, let it be this: trust moves the needle faster than any rulebook.",
        explanationVi: "Ngắt rõ sau dấu hai chấm để câu chốt vang hơn."
      },
      {
        id: "ex_l7_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt thông điệp lãnh đạo đa văn hóa sang tiếng Anh tự nhiên:",
        difficulty: 7,
        promptVi: "Để làm việc hiệu quả giữa các nền văn hóa, chúng ta cần quan sát tinh tế không khí cuộc họp nhưng vẫn giữ sự rõ ràng về trách nhiệm.",
        expectedAnswer: "To work effectively across cultures, we need to read the room thoughtfully while maintaining crystal-clear accountability.",
        alternativeAnswers: [
          "Bridging cultures comes down to reading the room with empathy without losing sight of clear ownership."
        ],
        requiredKeywordGroups: [["across cultures", "bridging", "cultures"], ["read the room", "empathy", "thoughtful"], ["accountability", "ownership", "clarity", "clear"]],
        mechanicalVietlishExample: "For work good with foreign people, must see feeling room and clear responsibility.",
        explanationVi: "Dùng thành ngữ 'read the room' + 'crystal-clear accountability' nghe cực kỳ tinh tế."
      },
      {
        id: "ex_l7_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Trả lời câu hỏi về triết lý làm việc & định vị giá trị của bạn:",
        difficulty: 7,
        promptEn: "What sets your leadership or communication style apart when working with international stakeholders?",
        promptVi: "Điều gì tạo nên nét riêng trong phong cách giao tiếp và làm việc của bạn với đối tác quốc tế?",
        audioTextEn: "What sets your leadership or communication style apart when working with international stakeholders?",
        expectedAnswer: "What sets my style apart is bridging clarity with cultural empathy. I make expectations explicit upfront so nothing gets lost in translation, while still reading the room to keep cross-border trust high.",
        alternativeAnswers: [
          "I focus on turning complex technical or commercial constraints into clear stories that both engineers and executives can rally behind."
        ],
        requiredKeywordGroups: [["clarity", "empathy", "bridge", "story", "trust", "expectations"], ["international", "culture", "stakeholders", "team", "room"]],
        explanationVi: "Liên kết câu trả lời với giá trị thực sự mang lại cho đối phương."
      },
      {
        id: "ex_l7_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai trình bày bài pitch hợp tác trước đối tác đa quốc gia:",
        difficulty: 7,
        rolePlayRoleVi: "Đại diện đối tác chiến lược tại Việt Nam",
        rolePlayPartnerVi: "Kenji & Claire (Đối tác Nhật Bản & Mỹ)",
        rolePlayObjectiveVi: "Kể câu chuyện chuyển đổi thực tế bằng khung Turning Point và chốt tầm nhìn chung.",
        rolePlayTurns: [
          {
            partnerLineEn: "We've seen your quarterly numbers, which are solid. Still, what convinced your own team to change how they worked?",
            partnerLineVi: "Chúng tôi đã xem số liệu quý rất tốt của bạn. Nhưng điều gì thực sự thuyết phục đội ngũ bạn thay đổi cách làm việc?",
            learnerGoalVi: "Kể 1 bước ngoặt cụ thể ('The turning point came when...') gắn với con người.",
            suggestedEn: "Numbers tell you what happened, whereas the real turning point came when we broke down silos and got engineers and buyers talking weekly—suddenly blame turned into shared wins.",
            expectedKeywords: ["turning point", "silos", "numbers", "stories", "shared", "trust", "together"]
          },
          {
            partnerLineEn: "Love that! Give us one closing takeaway for our joint kickoff tomorrow.",
            partnerLineVi: "Tuyệt lắm! Cho chúng tôi một thông điệp chốt cho buổi khởi động chung ngày mai nhé.",
            learnerGoalVi: "Đưa câu kết ngắn gọn, truyền cảm hứng ('If you take one thing away...').",
            suggestedEn: "If we take one thing into tomorrow's kickoff, let it be this: when we pair upfront clarity with cultural respect, trust scales faster than any contract.",
            expectedKeywords: ["take", "away", "clarity", "trust", "culture", "needle", "together"]
          }
        ],
        expectedAnswer: "The turning point came when we broke down silos. If you take one thing away, clarity and trust move the needle faster than any rulebook.",
        requiredKeywordGroups: [["turning point", "silos", "trust"], ["take", "clarity", "needle", "culture"]]
      },
      {
        id: "ex_l7_u2_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Bài tổng kết Capstone 90 giây: Kể câu chuyện chuyển hóa của chính bạn và định vị bản thân.",
        difficulty: 7,
        promptEn: "Deliver a 90-second capstone pitch: share a real turning point in your career or English/work journey, connect it to the value you bring to global teams today, and close with a memorable takeaway.",
        promptVi: "Thực hiện bài pitch tổng kết 90 giây: kể một bước ngoặt thật trong sự nghiệp/hành trình công việc của bạn, kết nối với giá trị bạn mang lại cho đội ngũ toàn cầu hôm nay và kết thúc bằng 1 thông điệp đọng lại.",
        suggestedStructureVi: [
          "1. Bối cảnh ban đầu (20s): Earlier in my career, I used to / our team worked in silos...",
          "2. Bước ngoặt (25s): The turning point came when...",
          "3. Giá trị hiện tại (25s): Today I bridge... helping teams...",
          "4. Thông điệp chốt (20s): If you take one thing away..."
        ],
        targetDurationSec: 90,
        expectedAnswer: "Earlier in my career, I hesitated to speak up in international calls because I translated every sentence from Vietnamese in my head—and when our teams worked in silos, small misunderstandings turned into week-long delays. The turning point came when I stopped aiming for textbook perfection and focused on real clarity and active listening. Today, whether I'm reviewing technical trade-offs or negotiating with overseas suppliers, I bridge cultures by pairing upfront clarity with genuine empathy. Behind every smooth delivery isn't just a spreadsheet—it's people who feel heard and aligned. If you take one thing away from my story, let it be this: confidence doesn't come before you speak; clarity and trust are built every time you choose to speak up.",
        requiredKeywordGroups: [["turning point", "earlier", "used to", "silos"], ["bridge", "clarity", "empathy", "value", "teams"], ["take", "away", "trust", "needle", "speak"]],
        scoringCriteriaVi: [
          "Có chiều sâu câu chuyện (Bối cảnh -> Bước ngoặt -> Giá trị -> Thông điệp)",
          "Ngôn ngữ tự nhiên, nhịp ngắt nghỉ truyền cảm",
          "Hoàn toàn tư duy bằng tiếng Anh"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l7_u2_1",
        categoryVi: "Lạm dụng từ học thuật sáo rỗng khi thuyết trình",
        incorrectEn: "Utilizing synergistic paradigms, we endeavor to optimize cross-boundary deliverables.",
        correctEn: "By working across teams, we deliver faster results for customers.",
        naturalEn: "When we break down silos, our teams actually move the needle for customers.",
        explanationVi: "Tiếng Anh lãnh đạo hiện đại ưu tiên sự sắc nét, ngắn gọn và giàu hình ảnh ('break down silos', 'move the needle') hơn những từ sáo rỗng nặng nề.",
        fixExercise: {
          id: "ex_l7_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Chuyển câu sáo rỗng, nặng nề sau sang văn phong diễn giả hiện đại, rõ ràng:",
          promptEn: "We must endeavor to implement enhanced inter-departmental synergy immediately.",
          expectedAnswer: "We need to break down silos between departments right away.",
          alternativeAnswers: ["Let's start collaborating across departments immediately so we move the needle faster."],
          requiredKeywordGroups: [["break down silos", "collaborate", "across", "departments", "bridge"]],
          mechanicalVietlishExample: "We must endeavor to implement enhanced inter-departmental synergy immediately.",
          explanationVi: "Thay danh từ trừu tượng nặng nề bằng động từ hành động sống động."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l7_u2_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ chuẩn nhất cho 'làm việc cục bộ thiếu kết nối':",
        promptEn: "Great products suffer when engineering and marketing work _____.",
        options: ["in silos", "in buckets", "in boxes", "in tunnels"],
        expectedAnswer: "in silos",
        explanationVi: "'work in silos' = làm việc tách biệt giữa các phòng ban."
      },
      {
        id: "ex_l7_u2_qr2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 2 từ tạo cụm 'tạo chuyển biến thực chất':",
        promptEn: "Let's focus on initiatives that genuinely _____ the _____.",
        expectedAnswer: "move needle",
        alternativeAnswers: ["move the needle"],
        explanationVi: "'move the needle' = tạo ra tác động đo được."
      },
      {
        id: "ex_l7_u2_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu mở đầu bước ngoặt câu chuyện:",
        orderingItems: ["The turning point", "came when", "we stopped", "treating symptoms."],
        expectedAnswer: "The turning point came when we stopped treating symptoms.",
        explanationVi: "Cấu trúc kể chuyện giàu nhịp điệu."
      },
      {
        id: "ex_l7_u2_qr4",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Đâu là cách tốt nhất để khiến số liệu thuyết trình trở nên đáng nhớ?",
        promptEn: "How should an executive present a 15% efficiency gain?",
        options: [
          "Pair the 15% metric with a concrete human story of who benefited and why.",
          "Read 40 rows of Excel data word-for-word.",
          "Use as many complex academic nouns as possible.",
          "Skip explaining why the number matters."
        ],
        expectedAnswer: "Pair the 15% metric with a concrete human story of who benefited and why.",
        explanationVi: "Numbers tell what happened; stories explain why people should care."
      }
    ],
    finalChallenge: {
      id: "fc_l7_u2",
      scenarioVi: "Bài tổng kết tốt nghiệp lộ trình TOEIC 350–990: bạn thuyết trình 90 giây trước ban lãnh đạo quốc tế để định vị bản thân và truyền cảm hứng cho dự án mới.",
      promptEn: "Deliver your 90-second executive pitch: set a vivid before-state, highlight the turning point, connect data to human impact, and leave one memorable closing takeaway.",
      promptVi: "Thực hiện bài pitch 90 giây: vẽ bức tranh ban đầu đầy thách thức, nêu bước ngoặt thay đổi, gắn số liệu với tác động con người và kết thúc bằng 1 thông điệp đọng lại.",
      targetDurationSec: 90,
      requiredCheckpointsVi: [
        "Bức tranh thách thức ban đầu (in silos / firefighting)",
        "Bước ngoặt rõ nét (The turning point came when...)",
        "Kết nối số liệu với con người",
        "Thông điệp chốt sâu sắc (If you take one thing away...)"
      ],
      requiredKeywordGroups: [["silos", "before", "challenge", "ago"], ["turning point", "shifted", "when"], ["numbers", "percent", "people", "trust", "bridge"], ["take", "away", "needle", "clarity"]],
      recommendedExpressions: [
        "The turning point came when...",
        "Numbers tell you what happened, whereas stories explain...",
        "To bridge both cultures...",
        "If you take one thing away from today, let it be this:..."
      ],
      sampleAnswerEn: "Two years ago, our regional teams were working in silos—every urgent supplier delay sparked a blame game across three time zones. The turning point came when we stopped treating symptoms and redesigned how we communicate: we paired crystal-clear written goals upfront with weekly cross-cultural check-ins where everyone felt safe flagging risks early. Numbers tell you what happened—we cut urgent air-freight costs by twenty-eight percent—whereas the real story is a team that finally sleeps easy knowing they have each other's backs. Today, I bridge technical execution and commercial trust across borders. If you take one thing away from today, let it be this: clarity and empathy move the needle faster than any heavy rulebook.",
      sampleAnswerVi: "Hai năm trước, các nhóm khu vực của chúng tôi làm việc rời rạc — mỗi lần nhà cung cấp giao trễ lại thành một màn đổ lỗi xuyên ba múi giờ. Bước ngoặt đến khi chúng tôi ngừng chữa phần ngọn và thiết kế lại cách giao tiếp: kết hợp mục tiêu viết rõ ràng ngay từ đầu với những buổi trao đổi đa văn hóa hằng tuần để ai cũng yên tâm báo rủi ro sớm. Số liệu nói lên kết quả — chúng tôi giảm 28% chi phí hàng không khẩn cấp — nhưng câu chuyện thật sự là một đội ngũ cuối cùng đã tin tưởng và bọc lót cho nhau. Hôm nay, tôi làm cầu nối giữa triển khai kỹ thuật và niềm tin thương mại xuyên biên giới. Nếu đọng lại một điều từ hôm nay, hãy nhớ điều này: sự rõ ràng và thấu cảm tạo chuyển biến nhanh hơn bất kỳ bộ quy tắc nặng nề nào.",
      selfCheckCriteriaVi: [
        "Kể chuyện cuốn hút, không đọc slide khô khan",
        "Sử dụng tự nhiên ngôn ngữ C1–C2",
        "Tư duy 100% bằng tiếng Anh"
      ]
    }
  }
];
