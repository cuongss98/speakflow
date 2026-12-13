export const tier2Lessons = [
  // 5. PRE-INTERMEDIATE (551-650) — L3_U1_EXPERIENCE
  {
    id: "L3_U1_EXPERIENCE",
    topicId: "T_RESPONSIBILITIES",
    pillarId: "WORKPLACE_ENGLISH",
    levelId: "PRE_INTERMEDIATE",
    difficulty: 3,
    estimatedMinutes: 10,
    title: "Work Experience & Key Responsibilities",
    subtitleVi: "Nâng cấp giới thiệu bản thân: kể kinh nghiệm & vai trò phụ trách",
    learningObjectivesVi: [
      "Nâng cấp từ giới thiệu tên/nghề (Level 1) lên trình bày kinh nghiệm và đầu việc chính",
      "Dùng đúng 'I've been working as...' và 'I'm responsible for + V-ing'",
      "Giải thích công việc chuyên môn bằng ngôn ngữ đơn giản cho người khác phòng ban"
    ],
    realLifeScenarioVi: "Tham gia buổi họp khởi động dự án với các đồng nghiệp từ bộ phận hoặc chi nhánh khác.",
    expectedSpeakingOutcomeVi: "Nói trôi chảy 45 giây về thâm niên làm việc, 2 trách nhiệm chính và dự án đang phụ trách.",
    warmUp: {
      situationVi: "Bạn vừa tham gia cuộc họp liên phòng ban. Trưởng nhóm đề nghị mọi người giới thiệu nhanh xem mình đang phụ trách mảng nào.",
      openQuestionEn: "Could you share a bit about your background and what you're currently responsible for?",
      openQuestionVi: "Bạn có thể chia sẻ đôi chút về kinh nghiệm của mình và bạn đang phụ trách mảng nào không?",
      sampleAnswerEn: "Sure! I've been working in supply chain for three years, and right now I'm responsible for coordinating vendor deliveries.",
      sampleAnswerVi: "Chắc chắn rồi! Mình đã làm trong ngành chuỗi cung ứng được 3 năm, và hiện mình phụ trách điều phối giao hàng từ nhà cung cấp.",
      activationPromptsEn: [
        "I've been working in [field] for [N] years.",
        "I'm mainly responsible for...",
        "Day to day, I handle..."
      ],
      miniDialogue: [
        { speaker: "Rachel", english: "How long have you been with the company?", vietnamese: "Bạn làm ở công ty được bao lâu rồi?" },
        { speaker: "Tuan", english: "About two and a half years—I joined right after my last project wrapped up.", vietnamese: "Khoảng 2 năm rưỡi — mình vào ngay sau khi dự án trước của mình kết thúc." }
      ]
    },
    expressions: [
      {
        id: "exp_l3_u1_1",
        english: "I've been working as a product analyst for three years.",
        ipa: "/aɪv bɪn ˈwɜːrkɪŋ æz ə ˈprɑːdʌkt ˈænəlɪst fɔːr θriː jɪrz/",
        vietnamese: "Tôi đã làm chuyên viên phân tích sản phẩm được ba năm rồi.",
        contextVi: "Diễn tả công việc bắt đầu từ quá khứ và vẫn đang làm ở hiện tại (KHÔNG dùng 'I am working... for 3 years').",
        exampleEn: "I've been working in customer operations for almost four years.",
        exampleVi: "Mình đã làm trong mảng vận hành khách hàng gần 4 năm rồi.",
        alternatives: [
          "I've worked in product analysis for three years.",
          "I have around three years of experience in product analysis."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Rút gọn 'I have' thành 'I've' (/aɪv/), đọc nhẹ 'been' (/bɪn/)."
      },
      {
        id: "exp_l3_u1_2",
        english: "I'm mainly responsible for coordinating with overseas clients.",
        ipa: "/aɪm ˈmeɪnli rɪˈspɑːnsəbəl fɔːr koʊˈɔːrdɪneɪtɪŋ wɪð ˌoʊvərˈsiːz ˈklaɪənts/",
        vietnamese: "Tôi phụ trách chính việc phối hợp với khách hàng nước ngoài.",
        contextVi: "Nêu trọng tâm vai trò trong đội ngũ một cách chuyên nghiệp.",
        exampleEn: "On this project, I'm responsible for tracking timelines and reporting weekly metrics.",
        exampleVi: "Ở dự án này, mình chịu trách nhiệm theo dõi tiến độ và báo cáo chỉ số hằng tuần.",
        alternatives: [
          "My main role involves working closely with overseas clients.",
          "I handle client communication on a day-to-day basis."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Sau 'responsible for' luôn dùng V-ing ('for coordinating')."
      },
      {
        id: "exp_l3_u1_3",
        english: "On a day-to-day basis, I manage vendor orders and invoices.",
        ipa: "/ɑːn ə deɪ tə deɪ ˈbeɪsɪs aɪ ˈmænɪdʒ ˈvendər ˈɔːrdərz ænd ˈɪnvɔɪsɪz/",
        vietnamese: "Công việc hằng ngày của tôi là quản lý đơn hàng nhà cung cấp và hóa đơn.",
        contextVi: "Mô tả cụ thể việc bạn làm mỗi ngày thay vì chỉ nói chung chung tên chức danh.",
        exampleEn: "Day to day, I review pull requests and mentor two junior engineers.",
        exampleVi: "Hằng ngày mình review code và hướng dẫn hai bạn kỹ sư mới.",
        alternatives: [
          "My daily tasks include managing orders and checking invoices.",
          "Most of my time goes into working with vendors."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Bật đuôi /z/ ở 'orders' và 'invoices' (/ˈɪnvɔɪsɪz/)."
      },
      {
        id: "exp_l3_u1_4",
        english: "Right now, I'm focusing on launching our new mobile app.",
        ipa: "/raɪt naʊ aɪm ˈfoʊkəsɪŋ ɑːn ˈlɔːntʃɪŋ aʊər njuː ˈmoʊbəl æp/",
        vietnamese: "Hiện tại, tôi đang tập trung vào việc ra mắt ứng dụng di động mới.",
        contextVi: "Chia sẻ ưu tiên hoặc dự án hiện tại để đồng nghiệp biết bạn đang bận gì.",
        exampleEn: "Right now, I'm focusing on cutting delivery lead times by ten percent.",
        exampleVi: "Hiện tại mình đang tập trung rút ngắn thời gian giao hàng xuống 10%.",
        alternatives: [
          "At the moment, my main priority is the mobile app launch.",
          "Currently I'm leading the mobile rollout."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Cụm 'focus on + V-ing' (/ˈfoʊkəsɪŋ ɑːn ˈlɔːntʃɪŋ/)."
      }
    ],
    vocabulary: [
      {
        id: "voc_l3_u1_1",
        phrase: "responsible for",
        ipa: "/rɪˈspɑːnsəbəl fɔːr/",
        meaningVi: "chịu trách nhiệm cho",
        exampleEn: "Who is responsible for approving the budget?",
        exampleVi: "Ai chịu trách nhiệm phê duyệt ngân sách vậy?",
        collocations: ["be responsible for + V-ing", "primarily responsible for"],
        vietnameseMistakeVi: "Hay sai thành 'responsible to do' hoặc quên '-ing' sau 'for'."
      },
      {
        id: "voc_l3_u1_2",
        phrase: "coordinate with",
        ipa: "/koʊˈɔːrdɪneɪt wɪð/",
        meaningVi: "phối hợp làm việc cùng",
        exampleEn: "I coordinate with the logistics team every Tuesday.",
        exampleVi: "Tôi phối hợp với đội logistics mỗi thứ Ba hằng tuần.",
        collocations: ["coordinate closely with", "coordinate schedules", "coordinate across teams"],
        vietnameseMistakeVi: "Nhấn âm 2 ở 'co-OR-di-nate' (/koʊˈɔːrdɪneɪt/)."
      },
      {
        id: "voc_l3_u1_3",
        phrase: "day-to-day",
        ipa: "/ˌdeɪ tə ˈdeɪ/",
        meaningVi: "hằng ngày, thường nhật",
        exampleEn: "She handles the day-to-day operations of the warehouse.",
        exampleVi: "Cô ấy xử lý các hoạt động vận hành hằng ngày của kho.",
        collocations: ["on a day-to-day basis", "day-to-day tasks", "day-to-day operations"],
        vietnameseMistakeVi: "Thay vì nói 'everyday work' mãi, 'day-to-day' nghe chuyên nghiệp hơn hẳn."
      },
      {
        id: "voc_l3_u1_4",
        phrase: "collaborate on",
        ipa: "/kəˈlæbəreɪt ɑːn/",
        meaningVi: "cùng cộng tác làm về",
        exampleEn: "Our teams are collaborating on the Q3 product launch.",
        exampleVi: "Hai nhóm chúng ta đang cộng tác cho đợt ra mắt sản phẩm Q3.",
        collocations: ["collaborate with teammates", "collaborate on a project"],
        vietnameseMistakeVi: "'collaborate with [person] on [project]' — đừng dùng 'collaborate together with' (bị thừa 'together')."
      }
    ],
    modelDialogue: {
      contextVi: "Trong buổi họp khởi động dự án mới, Rachel (từ văn phòng Úc) hỏi thăm kinh nghiệm và vai trò của Tuấn.",
      characters: ["Rachel", "Tuan"],
      lines: [
        { speaker: "Rachel", english: "Hey Tuan, we haven't worked together before! How long have you been in this field?", vietnamese: "Chào Tuấn, tụi mình chưa làm chung trước đây nhỉ! Bạn làm trong mảng này bao lâu rồi?" },
        { speaker: "Tuan", english: "I've been working in IT project management for about four years.", vietnamese: "Mình đã làm quản lý dự án IT được khoảng 4 năm rồi." },
        { speaker: "Rachel", english: "Nice! What are you mainly responsible for on this rollout?", vietnamese: "Hay quá! Ở đợt triển khai này bạn phụ trách chính mảng nào?" },
        { speaker: "Tuan", english: "I'm responsible for coordinating with the engineering team and tracking weekly milestones.", vietnamese: "Mình phụ trách phối hợp với đội kỹ thuật và theo dõi các mốc tiến độ hằng tuần." },
        { speaker: "Rachel", english: "Got it. What does a typical day look like for you?", vietnamese: "Rõ rồi. Một ngày làm việc điển hình của bạn gồm những gì?" },
        { speaker: "Tuan", english: "On a day-to-day basis, I run morning standups, clear blockers, and update clients. Right now, I'm focusing on finalizing our Q2 scope.", vietnamese: "Hằng ngày mình điều phối họp đầu ngày, tháo gỡ vướng mắc và cập nhật khách hàng. Hiện tại mình đang tập trung chốt phạm vi Q2." },
        { speaker: "Rachel", english: "Awesome—sounds like we'll be collaborating closely over the next two months!", vietnamese: "Tuyệt vời — có vẻ hai tháng tới tụi mình sẽ phối hợp rất chặt chẽ đây!" }
      ],
      importantExpressions: [
        "I've been working in ... for about four years.",
        "I'm responsible for coordinating with...",
        "On a day-to-day basis, I run..."
      ],
      naturalAlternatives: [
        "I've been working as... -> I have around four years of experience as...",
        "I'm responsible for -> I oversee / I handle..."
      ],
      naturalnessNotesVi: [
        "Thay vì liệt kê từng đầu việc rời rạc, hãy gom thành 2–3 cụm động từ mạnh: 'run standups, clear blockers, and update clients'."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l3_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe phần giới thiệu và chọn câu đúng nhất về vai trò của người nói:",
        difficulty: 3,
        promptEn: "What does the speaker do on a day-to-day basis?",
        audioTextEn: "I've been working in procurement for three years. Day to day, I negotiate pricing with suppliers and track incoming shipments.",
        options: [
          "Negotiates supplier pricing and tracks shipments",
          "Develops mobile apps and tests software",
          "Teaches English to new employees",
          "Only works part-time on weekends"
        ],
        expectedAnswer: "Negotiates supplier pricing and tracks shipments",
        explanationVi: "Chú ý cụm 'negotiate pricing with suppliers' và 'track incoming shipments'."
      },
      {
        id: "ex_l3_u1_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe câu mẫu và điền dạng đúng của động từ (1 từ):",
        difficulty: 3,
        promptEn: "I'm mainly responsible for _____ with overseas clients.",
        audioTextEn: "I'm mainly responsible for coordinating with overseas clients.",
        expectedAnswer: "coordinating",
        explanationVi: "Sau giới từ 'for' phải là V-ing ('coordinating')."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l3_u1_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing theo giọng mẫu: đọc cùng nhịp, nối âm 'been working' và 'responsible for'.",
        difficulty: 3,
        promptEn: "I've been working in this field for three years, and I'm responsible for client support.",
        promptVi: "Tôi đã làm trong lĩnh vực này 3 năm, và tôi phụ trách hỗ trợ khách hàng.",
        audioTextEn: "I've been working in this field for three years, and I'm responsible for client support.",
        expectedAnswer: "I've been working in this field for three years, and I'm responsible for client support.",
        explanationVi: "Bật rõ âm /θ/ trong 'three' và /z/ trong 'years'."
      },
      {
        id: "ex_l3_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to rõ ràng và giữ nhịp tự nhiên ở dấu phẩy:",
        difficulty: 3,
        promptEn: "On a day-to-day basis, I coordinate with vendors and monitor quality reports.",
        promptVi: "Hằng ngày tôi phối hợp với nhà cung cấp và theo dõi báo cáo chất lượng.",
        audioTextEn: "On a day-to-day basis, I coordinate with vendors and monitor quality reports.",
        expectedAnswer: "On a day-to-day basis, I coordinate with vendors and monitor quality reports.",
        explanationVi: "Ngắt nhẹ 0.3s sau 'basis' để câu có nhịp thở."
      },
      {
        id: "ex_l3_u1_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Chuyển ý tiếng Việt sang tiếng Anh tự nhiên (tránh sai thì và thiếu -ing):",
        difficulty: 3,
        promptVi: "Tôi đã làm kỹ sư kiểm thử được 3 năm. Hiện tại tôi phụ trách kiểm tra chất lượng trước khi phát hành sản phẩm.",
        expectedAnswer: "I've been working as a QA engineer for three years. Right now, I'm responsible for verifying quality before each release.",
        alternativeAnswers: [
          "I have three years of experience as a QA engineer, and currently I handle quality checks before product launches.",
          "I've worked in software testing for three years. Right now I focus on checking product quality before release."
        ],
        requiredKeywordGroups: [["been working", "worked", "experience"], ["three"], ["responsible", "handle", "focus"], ["quality", "testing", "release"]],
        mechanicalVietlishExample: "I work tester 3 years already. Now I responsibility check quality before release.",
        explanationVi: "Dùng 'I've been working as... for 3 years' và 'I'm responsible for + V-ing'."
      },
      {
        id: "ex_l3_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu hỏi và trả lời theo công việc thực tế của bạn (2–3 câu):",
        difficulty: 3,
        promptEn: "How long have you been in your current role, and what does a typical day look like for you?",
        promptVi: "Bạn làm ở vị trí hiện tại bao lâu rồi và một ngày làm việc bình thường của bạn như thế nào?",
        audioTextEn: "How long have you been in your current role, and what does a typical day look like for you?",
        expectedAnswer: "I've been in this role for about two years. On a day-to-day basis, I coordinate with teammates, review reports, and handle client requests.",
        alternativeAnswers: [
          "I've been working here for three years. Day to day, I focus on building features and collaborating with the design team."
        ],
        requiredKeywordGroups: [["been", "years", "months", "experience"], ["day", "usually", "responsible", "handle", "coordinate", "focus"]],
        explanationVi: "Kết hợp 2 cấu trúc: thâm niên ('I've been... for...') + đầu việc hằng ngày."
      },
      {
        id: "ex_l3_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai trong cuộc họp liên phòng ban đầu dự án:",
        difficulty: 3,
        rolePlayRoleVi: "Thành viên đại diện phòng ban của bạn",
        rolePlayPartnerVi: "Chris (Quản lý dự án từ London)",
        rolePlayObjectiveVi: "Giới thiệu kinh nghiệm, vai trò trong dự án mới và ưu tiên hiện tại.",
        rolePlayTurns: [
          {
            partnerLineEn: "Thanks for joining the kickoff! Could you tell everyone how long you've been with the company and what you do?",
            partnerLineVi: "Cảm ơn bạn đã tham gia họp kickoff! Bạn chia sẻ cho mọi người bạn làm ở công ty bao lâu và làm mảng nào nhé?",
            learnerGoalVi: "Nêu thâm niên ('I've been working...') và chức danh/chuyên môn.",
            suggestedEn: "Sure! I've been working in the company for three years as a business analyst.",
            expectedKeywords: ["been", "working", "years", "months", "experience", "analyst", "engineer", "buyer", "manager"]
          },
          {
            partnerLineEn: "Great! And what are you mainly focusing on for this project?",
            partnerLineVi: "Tuyệt! Và ở dự án này bạn tập trung phụ trách chính phần nào?",
            learnerGoalVi: "Nêu trách nhiệm chính bằng 'I'm responsible for...' hoặc 'I'm focusing on...'.",
            suggestedEn: "I'm mainly responsible for gathering requirements and coordinating closely with the client team.",
            expectedKeywords: ["responsible", "focusing", "coordinate", "handle", "requirements", "client", "team", "project"]
          }
        ],
        expectedAnswer: "I've been working here for three years, and I'm mainly responsible for coordinating with the client team.",
        requiredKeywordGroups: [["been", "years", "experience"], ["responsible", "focusing", "coordinate", "handle"]]
      },
      {
        id: "ex_l3_u1_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói liên tục 45 giây giới thiệu kinh nghiệm và công việc hiện tại như trong buổi họp với team mới.",
        difficulty: 3,
        promptEn: "Speak for 45 seconds introducing your professional background, day-to-day responsibilities, and what you're focusing on this quarter.",
        promptVi: "Nói 45 giây về kinh nghiệm làm việc, các đầu việc hằng ngày và trọng tâm công việc quý này.",
        suggestedStructureVi: [
          "1. Thâm niên: I've been working in [field] for [N] years.",
          "2. Trách nhiệm chính: I'm mainly responsible for + V-ing...",
          "3. Hằng ngày: On a day-to-day basis, I handle...",
          "4. Trọng tâm hiện tại: Right now, I'm focusing on..."
        ],
        targetDurationSec: 45,
        expectedAnswer: "I've been working in procurement for three years. Currently I'm a senior buyer, and I'm mainly responsible for sourcing new suppliers and negotiating contracts. On a day-to-day basis, I coordinate with logistics and review quotations. Right now, I'm focusing on reducing our average lead time.",
        requiredKeywordGroups: [["been", "years", "experience"], ["responsible", "handle", "manage"], ["day", "coordinate", "focus", "currently"]],
        scoringCriteriaVi: [
          "Dùng đúng 'I've been working... for...'",
          "Không thiếu V-ing sau 'responsible for'",
          "Có sự chuyển tiếp tự nhiên sang trọng tâm hiện tại"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l3_u1_1",
        categoryVi: "Dùng sai thì khi nói đã làm được bao lâu",
        incorrectEn: "I am working here since 3 years.",
        correctEn: "I have been working here for 3 years.",
        naturalEn: "I've been working here for about three years.",
        explanationVi: "Khi có khoảng thời gian kéo dài tới hiện tại ('for 3 years'), dùng 'I've been working...' và dùng 'for' cho khoảng thời gian (không dùng 'since 3 years').",
        fixExercise: {
          id: "ex_l3_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa câu sai cả thì lẫn giới từ sau:",
          promptEn: "I am working as a developer since four years.",
          expectedAnswer: "I've been working as a developer for four years.",
          alternativeAnswers: ["I have worked as a developer for four years."],
          requiredKeywordGroups: [["been working", "have worked"], ["for four years", "for 4 years"]],
          mechanicalVietlishExample: "I am working as a developer since four years.",
          explanationVi: "Đổi 'am working -> have been working' và 'since -> for'."
        }
      },
      {
        id: "cm_l3_u1_2",
        categoryVi: "Dùng động từ nguyên mẫu sau 'responsible for'",
        incorrectEn: "I am responsible for check the monthly reports.",
        correctEn: "I am responsible for checking the monthly reports.",
        naturalEn: "I'm responsible for reviewing the monthly reports.",
        explanationVi: "Sau giới từ 'for' phải luôn dùng danh động từ V-ing.",
        fixExercise: {
          id: "ex_l3_u1_cm2",
          type: "FILL_IN_THE_BLANK",
          instructionVi: "Điền dạng đúng của động từ 'manage':",
          promptEn: "She's responsible for _____ our key supplier accounts.",
          expectedAnswer: "managing",
          explanationVi: "Sau giới từ 'for' dùng 'managing'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l3_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng điền vào chỗ trống:",
        promptEn: "I _____ closely with the design team to finalize the layout.",
        options: ["collaborate", "collaboration", "collaborating", "collect"],
        expectedAnswer: "collaborate",
        explanationVi: "'collaborate with [someone]' = cộng tác với ai đó."
      },
      {
        id: "ex_l3_u1_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp thành câu giới thiệu kinh nghiệm chuẩn:",
        orderingItems: ["I've been", "working in", "tech sales", "for three years."],
        expectedAnswer: "I've been working in tech sales for three years.",
        explanationVi: "Cấu trúc chuẩn nêu thâm niên công việc."
      },
      {
        id: "ex_l3_u1_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn câu KHÔNG mắc lỗi thừa từ:",
        promptEn: "Pick the natural workplace sentence:",
        options: [
          "We collaborate with the marketing team on this campaign.",
          "We collaborate together with the marketing team.",
          "I'm responsible to manage this campaign.",
          "I work here since two years."
        ],
        expectedAnswer: "We collaborate with the marketing team on this campaign.",
        explanationVi: "'collaborate' đã bao hàm nghĩa cùng nhau nên không thêm 'together'; 'responsible for + V-ing'."
      },
      {
        id: "ex_l3_u1_qr4",
        type: "SITUATION_RESPONSE",
        instructionVi: "Trả lời nhanh khi được hỏi ở buổi họp:",
        promptEn: "Manager: 'What's taking up most of your time this week?'",
        promptVi: "Nói bạn đang tập trung hoàn thiện báo cáo cho khách hàng.",
        expectedAnswer: "Right now, I'm focusing on finishing the client report.",
        alternativeAnswers: ["This week I'm mainly focusing on wrapping up the client report."],
        requiredKeywordGroups: [["focusing", "working", "wrapping"], ["report", "client"]],
        explanationVi: "Dùng 'Right now, I'm focusing on + V-ing' rất gọn và rõ."
      }
    ],
    finalChallenge: {
      id: "fc_l3_u1",
      scenarioVi: "Bạn tham gia cuộc họp giới thiệu giữa đội của bạn và một đối tác nước ngoài mới.",
      promptEn: "Introduce your background (how long you've been in your field), your main responsibilities, your day-to-day tasks, and what you're focusing on right now.",
      promptVi: "Giới thiệu kinh nghiệm (làm bao lâu), trách nhiệm chính, công việc hằng ngày và mục tiêu đang tập trung lúc này.",
      targetDurationSec: 45,
      requiredCheckpointsVi: [
        "Thâm niên làm việc (I've been working... for...)",
        "Trách nhiệm chính (responsible for + V-ing)",
        "Việc hằng ngày (day-to-day / coordinate with)",
        "Việc đang tập trung hiện tại (Right now, I'm focusing on...)"
      ],
      requiredKeywordGroups: [["been", "years", "experience"], ["responsible", "handle", "manage"], ["day", "coordinate", "collaborate"], ["focusing", "currently", "right now"]],
      recommendedExpressions: [
        "I've been working as ... for ...",
        "I'm mainly responsible for...",
        "On a day-to-day basis, I...",
        "Right now, I'm focusing on..."
      ],
      sampleAnswerEn: "Hi everyone! I've been working in software operations for about three years. I'm mainly responsible for managing deployment schedules and coordinating closely with our international clients. On a day-to-day basis, I run quick syncs and resolve workflow blockers. Right now, I'm focusing on speeding up our onboarding process.",
      sampleAnswerVi: "Chào mọi người! Mình đã làm trong mảng vận hành phần mềm khoảng 3 năm. Mình phụ trách chính quản lý lịch triển khai và phối hợp chặt với khách hàng quốc tế. Hằng ngày mình chạy họp nhanh và xử lý vướng mắc quy trình. Hiện tại mình đang tập trung tăng tốc quy trình onboarding.",
      selfCheckCriteriaVi: [
        "Không nhầm since/for hoặc thiếu V-ing sau for",
        "Đủ 4 phần từ quá khứ đến hiện tại",
        "Tốc độ nói đều, rõ âm cuối"
      ]
    }
  },

  // 6. PRE-INTERMEDIATE (551-650) — L3_U2_HELP_UPDATES
  {
    id: "L3_U2_HELP_UPDATES",
    topicId: "T_HELP_UPDATES",
    pillarId: "WORKPLACE_ENGLISH",
    levelId: "PRE_INTERMEDIATE",
    difficulty: 3,
    estimatedMinutes: 10,
    title: "Asking for Help & Giving Clear Daily Updates",
    subtitleVi: "Nhờ hỗ trợ khéo léo và cập nhật tiến độ đầu ngày gọn gàng",
    learningObjectivesVi: [
      "Nhờ đồng nghiệp giúp hoặc xin làm rõ yêu cầu mà không ngại ngùng",
      "Báo cáo tiến độ 3 phần chuẩn công sở: Đã xong -> Đang làm -> Vướng mắc",
      "Nắm kỹ thuật hỏi lại khi nghe chưa rõ trong cuộc họp online"
    ],
    realLifeScenarioVi: "Họp đầu ngày (Daily Sync) và nhắn/nói chuyện nhờ đồng nghiệp hỗ trợ xử lý một đầu việc bị kẹt.",
    expectedSpeakingOutcomeVi: "Nói mượt bản cập nhật tiến độ 45 giây và đặt câu hỏi nhờ hỗ trợ lịch sự.",
    warmUp: {
      situationVi: "Trong cuộc họp sáng, trưởng nhóm hỏi tiến độ của bạn và xem bạn có bị vướng gì không.",
      openQuestionEn: "Morning! How are things coming along on your tasks today? Need a hand with anything?",
      openQuestionVi: "Chào buổi sáng! Tiến độ các việc của bạn hôm nay thế nào rồi? Có cần hỗ trợ gì không?",
      sampleAnswerEn: "Morning! I finished the draft report yesterday, and today I'm reviewing the numbers. No blockers so far, thanks!",
      sampleAnswerVi: "Chào buổi sáng! Hôm qua mình đã xong bản nháp báo cáo, hôm nay đang rà lại số liệu. Hiện chưa có vướng mắc gì, cảm ơn bạn!",
      activationPromptsEn: [
        "Yesterday I wrapped up...",
        "Today I'm working on...",
        "Could you give me a quick hand with...?"
      ],
      miniDialogue: [
        { speaker: "Leo", english: "Do you have a quick minute? I could use a second pair of eyes on this slide.", vietnamese: "Bạn có 1 phút không? Mình cần thêm một người xem giúp slide này." },
        { speaker: "Mai", english: "Sure! Send it over and let's take a look.", vietnamese: "Được chứ! Gửi qua đi rồi tụi mình cùng xem." }
      ]
    },
    expressions: [
      {
        id: "exp_l3_u2_1",
        english: "Do you have a quick minute? I'm a bit stuck on this step.",
        ipa: "/duː ju hæv ə kwɪk ˈmɪnɪt aɪm ə bɪt stʌk ɑːn ðɪs step/",
        vietnamese: "Bạn có rảnh một phút không? Mình hơi bị kẹt ở bước này chút.",
        contextVi: "Cách mở lời nhờ đồng nghiệp giúp đỡ cực kỳ tôn trọng thời gian của họ.",
        exampleEn: "Hey Sam, do you have a quick minute? I'm stuck on the formula in row 12.",
        exampleVi: "Này Sam, bạn có 1 phút không? Mình đang kẹt ở công thức dòng 12.",
        alternatives: [
          "Got a sec? Could you help me double-check something?",
          "Whenever you have a moment, could I ask you a quick question?"
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Dùng 'a bit stuck' để làm nhẹ vấn đề, tránh nghe quá căng thẳng."
      },
      {
        id: "exp_l3_u2_2",
        english: "Just to clarify, are we aiming for Friday or Monday?",
        ipa: "/dʒʌst tə ˈklærəfaɪ ɑːr wi ˈeɪmɪŋ fɔːr ˈfraɪdeɪ ɔːr ˈmʌndeɪ/",
        vietnamese: "Cho mình hỏi rõ lại một chút: mục tiêu của tụi mình là thứ Sáu hay thứ Hai vậy?",
        contextVi: "Hỏi xác nhận lại thông tin khi nghe chưa rõ hoặc yêu cầu chưa cụ thể.",
        exampleEn: "Just to clarify, should I send the file to the client directly or to you first?",
        exampleVi: "Mình xác nhận lại chút: mình gửi thẳng file cho khách hàng hay gửi qua bạn trước?",
        alternatives: [
          "Could you clarify whether we need this by Friday?",
          "Sorry, I missed that last part—could you repeat the deadline?"
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nhấn âm 1 ở 'CLAR-ify' (/ˈklærəfaɪ/)."
      },
      {
        id: "exp_l3_u2_3",
        english: "I wrapped up the draft yesterday, and today I'm finalizing the details.",
        ipa: "/aɪ ræpt ʌp ðə dræft ˈjestərdeɪ ænd təˈdeɪ aɪm ˈfaɪnəlaɪzɪŋ ðə ˈdiːteɪlz/",
        vietnamese: "Hôm qua mình đã chốt xong bản nháp, và hôm nay mình đang hoàn thiện các chi tiết.",
        contextVi: "Mẫu câu cập nhật tiến độ ngắn gọn, giàu động từ hành động.",
        exampleEn: "I wrapped up the vendor calls yesterday, and today I'm comparing the quotes.",
        exampleVi: "Hôm qua mình gọi xong cho các nhà cung cấp, hôm nay đang so sánh báo giá.",
        alternatives: [
          "I finished the first version yesterday; today I'm polishing it up.",
          "Yesterday's task is done, and now I'm moving on to the final review."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Bật âm /t/ ở 'wrapped' (/ræpt/) nối sang 'up' (/ræptʌp/)."
      },
      {
        id: "exp_l3_u2_4",
        english: "I'm currently blocked by a missing approval from finance.",
        ipa: "/aɪm ˈkɜːrəntli blɑːkt baɪ ə ˈmɪsɪŋ əˈpruːvəl frʌm ˈfaɪnæns/",
        vietnamese: "Hiện tại mình đang bị vướng vì còn thiếu phê duyệt từ bên tài chính.",
        contextVi: "Nêu rõ nguyên nhân bị chậm một cách khách quan mà không đổ lỗi cá nhân.",
        exampleEn: "Everything on my side is ready, though I'm blocked on access permissions.",
        exampleVi: "Phía mình xong hết rồi, chỉ đang vướng chưa được cấp quyền truy cập.",
        alternatives: [
          "My only blocker right now is waiting on finance sign-off.",
          "I'm waiting on one final confirmation before I can proceed."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'blocked' đọc /blɑːkt/ (đuôi /kt/ gọn, không tách thành 2 âm tiết)."
      }
    ],
    vocabulary: [
      {
        id: "voc_l3_u2_1",
        phrase: "clarify",
        ipa: "/ˈklærəfaɪ/",
        meaningVi: "làm rõ, xác nhận cho rõ ý",
        exampleEn: "Let me clarify what I meant earlier.",
        exampleVi: "Để mình nói rõ lại ý mình lúc nãy nhé.",
        collocations: ["just to clarify", "clarify a requirement", "clarify expectations"],
        vietnameseMistakeVi: "Thay vì nói 'make clear again', dùng 'clarify' vừa ngắn vừa chuẩn."
      },
      {
        id: "voc_l3_u2_2",
        phrase: "a second pair of eyes",
        ipa: "/ə ˈsekənd per əv aɪz/",
        meaningVi: "một người khác xem/rà soát giúp",
        exampleEn: "Could you be a second pair of eyes on this email before I send it?",
        exampleVi: "Bạn đọc lướt kiểm tra giúp mình email này trước khi gửi được không?",
        collocations: ["need a second pair of eyes", "get a fresh pair of eyes"],
        vietnameseMistakeVi: "Thành ngữ công sở cực tự nhiên khi nhờ đồng nghiệp review giúp."
      },
      {
        id: "voc_l3_u2_3",
        phrase: "blocker",
        ipa: "/ˈblɑːkər/",
        meaningVi: "điểm nghẽn / vướng mắc làm công việc dừng lại",
        exampleEn: "Any blockers on your end today?",
        exampleVi: "Phía bạn hôm nay có vướng mắc nào không?",
        collocations: ["major blocker", "remove a blocker", "no blockers on my end"],
        vietnameseMistakeVi: "Dùng 'blocker' trong công việc tự nhiên hơn 'difficulty/obstacle'."
      },
      {
        id: "voc_l3_u2_4",
        phrase: "sign-off",
        ipa: "/ˈsaɪn ɔːf/",
        meaningVi: "sự phê duyệt / ký duyệt cuối cùng",
        exampleEn: "We just need the manager's sign-off to launch.",
        exampleVi: "Chúng ta chỉ cần sếp duyệt chốt nữa là ra mắt được.",
        collocations: ["final sign-off", "get sign-off from", "wait for sign-off"],
        vietnameseMistakeVi: "Cả cụm đọc nối nhẹ thành /ˈsaɪnɔːf/."
      }
    ],
    modelDialogue: {
      contextVi: "Mai báo cáo tiến độ trong buổi họp sáng và nhờ Leo hỗ trợ xử lý một vướng mắc nhỏ.",
      characters: ["Leo", "Mai"],
      lines: [
        { speaker: "Leo", english: "Morning Mai! How are things looking on your end for the client presentation?", vietnamese: "Chào buổi sáng Mai! Tiến độ bài thuyết trình khách hàng bên bạn thế nào rồi?" },
        { speaker: "Mai", english: "Morning! I wrapped up the data charts yesterday, and today I'm finalizing the summary slides.", vietnamese: "Chào bạn! Hôm qua mình đã làm xong các biểu đồ số liệu, hôm nay đang chốt mấy slide tóm tắt." },
        { speaker: "Leo", english: "Awesome! Are we still on track for Thursday?", vietnamese: "Tuyệt! Vậy thứ Năm vẫn đúng tiến độ chứ?" },
        { speaker: "Mai", english: "Mostly yes, though I'm currently blocked on the updated pricing figure from finance. Also, just to clarify, do you want the slides in PDF or PowerPoint?", vietnamese: "Cơ bản là kịp, nhưng hiện mình đang vướng con số giá cập nhật bên tài chính. À, cho mình xác nhận lại chút: bạn muốn xuất slide dạng PDF hay PowerPoint?" },
        { speaker: "Leo", english: "PowerPoint is best so I can tweak notes if needed. I'll nudge finance right after this call.", vietnamese: "PowerPoint là tốt nhất để mình chỉnh ghi chú nếu cần. Ngay sau cuộc gọi này mình sẽ hối bên tài chính." },
        { speaker: "Mai", english: "Thanks a lot! Also, do you have a quick minute after lunch? I'd love a second pair of eyes on slide four.", vietnamese: "Cảm ơn nhiều nhé! À, sau giờ trưa bạn có rảnh 1 phút không? Mình muốn nhờ bạn xem giúp slide số 4." },
        { speaker: "Leo", english: "Sure thing! Ping me around 1:30 PM.", vietnamese: "Được ngay! Tầm 1 rưỡi chiều nhắn mình nhé." }
      ],
      importantExpressions: [
        "How are things looking on your end?",
        "Just to clarify, do you want...?",
        "I'd love a second pair of eyes on..."
      ],
      naturalAlternatives: [
        "nudge finance -> follow up with finance",
        "Mostly yes -> So far yes"
      ],
      naturalnessNotesVi: [
        "Động từ 'nudge' (nhắc nhẹ/hối khéo) nghe mềm mại và tự nhiên hơn 'push' hay 'urge'."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l3_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu hỏi trong cuộc họp và chọn cách đáp lịch sự, rõ ràng nhất:",
        difficulty: 3,
        promptEn: "You didn't catch the exact deadline in an online call:",
        audioTextEn: "Let's aim to get the updated slides ready before our stakeholder sync.",
        options: [
          "Sorry, just to clarify, what time is the stakeholder sync?",
          "Speak again! I don't understand anything.",
          "Why did you speak so fast?",
          "Okay, maybe next month."
        ],
        expectedAnswer: "Sorry, just to clarify, what time is the stakeholder sync?",
        explanationVi: "Dùng 'Sorry, just to clarify...' để hỏi lại một chi tiết cụ thể rất chuyên nghiệp."
      },
      {
        id: "ex_l3_u2_lis2",
        type: "CONVERSATION_COMPLETION",
        instructionVi: "Hoàn thành câu báo cáo tiến độ chuẩn 3 bước:",
        promptEn: "Yesterday I finished the draft. Today I'm reviewing it, _____.",
        options: [
          "and there are no blockers on my end",
          "and I am very finish already",
          "but yesterday is done",
          "so please don't ask me"
        ],
        expectedAnswer: "and there are no blockers on my end",
        explanationVi: "Luôn chốt phần cập nhật tiến độ bằng tình trạng blocker ('no blockers on my end' hoặc nêu rõ đang vướng gì)."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l3_u2_spk_a",
        type: "LISTEN_AND_REPEAT",
        practiceTag: "Practice A",
        instructionVi: "Nghe và lặp lại câu nhờ hỗ trợ thật tự nhiên:",
        difficulty: 3,
        promptEn: "Do you have a quick minute? I'd love a second pair of eyes on this.",
        promptVi: "Bạn có rảnh 1 phút không? Mình muốn nhờ bạn xem giúp phần này chút.",
        audioTextEn: "Do you have a quick minute? I'd love a second pair of eyes on this.",
        expectedAnswer: "Do you have a quick minute? I'd love a second pair of eyes on this.",
        explanationVi: "Nối nhẹ 'pair of eyes' (/perəvaɪz/)."
      },
      {
        id: "ex_l3_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu cập nhật tiến độ công việc sau:",
        difficulty: 3,
        promptEn: "Yesterday I wrapped up the draft, and today I'm waiting on final sign-off.",
        promptVi: "Hôm qua mình đã chốt bản nháp, và hôm nay đang chờ duyệt cuối.",
        audioTextEn: "Yesterday I wrapped up the draft, and today I'm waiting on final sign-off.",
        expectedAnswer: "Yesterday I wrapped up the draft, and today I'm waiting on final sign-off.",
        explanationVi: "Bật rõ âm /t/ ở 'wrapped' và 'draft'."
      },
      {
        id: "ex_l3_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt tình huống sau sang tiếng Anh công sở tự nhiên:",
        difficulty: 3,
        promptVi: "Cho mình xác nhận lại chút: mình nên gửi bản báo cáo này vào cuối ngày hôm nay hay sáng mai?",
        expectedAnswer: "Just to clarify, should I send this report by the end of today or tomorrow morning?",
        alternativeAnswers: [
          "Could I quickly clarify whether you need this report by EOD today or tomorrow morning?",
          "Just checking—do you want me to send the report today or tomorrow morning?"
        ],
        requiredKeywordGroups: [["clarify", "checking", "check"], ["send", "report"], ["today", "tomorrow"]],
        mechanicalVietlishExample: "Let me clear again: I must send report end today or morning tomorrow?",
        explanationVi: "Dùng 'Just to clarify, should I...?' gọn và lịch sự hơn 'Let me clear again'."
      },
      {
        id: "ex_l3_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu hỏi của trưởng nhóm và báo cáo tiến độ 3 phần (đã làm, đang làm, blocker):",
        difficulty: 3,
        promptEn: "What's your status update today, and do you have any blockers?",
        promptVi: "Tiến độ hôm nay của bạn thế nào và có vướng mắc gì không?",
        audioTextEn: "What's your status update today, and do you have any blockers?",
        expectedAnswer: "Yesterday I finished the initial review, and today I'm updating the final document. No major blockers on my end, though I'm waiting on feedback from design.",
        alternativeAnswers: [
          "I wrapped up my main task yesterday and today I'm testing everything. No blockers right now!"
        ],
        requiredKeywordGroups: [["yesterday", "finished", "wrapped", "completed"], ["today", "working", "focusing", "review"], ["blocker", "waiting", "no", "end"]],
        explanationVi: "Ghi nhớ công thức 3 câu: Yesterday... / Today... / Blockers..."
      },
      {
        id: "ex_l3_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai nhờ đồng nghiệp hỗ trợ một công việc đang bị kẹt:",
        difficulty: 3,
        rolePlayRoleVi: "Thành viên nhóm dự án",
        rolePlayPartnerVi: "Sarah (Senior colleague)",
        rolePlayObjectiveVi: "Hỏi xem Sarah có 1 phút không, trình bày điểm bị kẹt và nhờ xem giúp.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hey! You look busy—everything alright over there?",
            partnerLineVi: "Này! Trông bạn có vẻ bận — mọi thứ ổn cả chứ?",
            learnerGoalVi: "Hỏi xem Sarah có rảnh 1 phút không và nêu nhẹ bạn đang bị kẹt ở đâu.",
            suggestedEn: "Hey Sarah, do you have a quick minute? I'm a bit stuck on the Q3 spreadsheet figures.",
            expectedKeywords: ["minute", "sec", "stuck", "help", "blocked", "question", "clarify"]
          },
          {
            partnerLineEn: "Sure, I have five minutes! What do you need me to check?",
            partnerLineVi: "Được chứ, mình có 5 phút! Bạn cần mình kiểm tra phần nào?",
            learnerGoalVi: "Nhờ Sarah kiểm tra giúp (a second pair of eyes) và làm rõ 1 yêu cầu.",
            suggestedEn: "I'd love a second pair of eyes on the totals, and just to clarify, should we include tax in this column?",
            expectedKeywords: ["eyes", "check", "clarify", "review", "look", "include", "should"]
          }
        ],
        expectedAnswer: "Do you have a quick minute? I'm a bit stuck and would love a second pair of eyes on this.",
        requiredKeywordGroups: [["minute", "stuck", "help"], ["eyes", "clarify", "check", "review"]]
      },
      {
        id: "ex_l3_u2_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Thực hành báo cáo Daily Standup 45 giây cho công việc hiện tại của bạn.",
        difficulty: 3,
        promptEn: "Give a realistic 45-second daily update: what you completed yesterday, what you're doing today, and one small blocker or clarification you need.",
        promptVi: "Nói 45 giây báo cáo tiến độ công việc hằng ngày của chính bạn: hôm qua làm gì, hôm nay làm gì và 1 vướng mắc/câu hỏi cần làm rõ.",
        suggestedStructureVi: [
          "1. Đã xong: Yesterday I wrapped up...",
          "2. Hôm nay: Today I'm focusing on...",
          "3. Vướng mắc / Làm rõ: One small blocker is... / Just to clarify..."
        ],
        targetDurationSec: 45,
        expectedAnswer: "Morning team! Yesterday I wrapped up the vendor comparison sheet and shared it with our lead. Today I'm preparing the final quotation summary for Friday's review. One small blocker on my end is that I'm still waiting on the shipping quote—just to clarify, should I use last month's estimate if it doesn't arrive by noon?",
        requiredKeywordGroups: [["yesterday", "wrapped", "finished"], ["today", "working", "focusing", "preparing"], ["blocker", "blocked", "waiting", "clarify"]],
        scoringCriteriaVi: [
          "Đầy đủ 3 phần: Yesterday / Today / Blocker",
          "Ngắn gọn, đi thẳng trọng tâm",
          "Không đổ lỗi cảm tính"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l3_u2_1",
        categoryVi: "Hỏi lại quá thẳng hoặc thiếu tự tin khi nghe không kịp",
        incorrectEn: "I don't understand. Please say again.",
        correctEn: "Sorry, I didn't catch that. Could you say it again?",
        naturalEn: "Sorry, just to clarify—did you say Friday at three?",
        explanationVi: "Nói 'I don't understand' dễ làm người nghe nghĩ bạn không hiểu gì cả. Hãy dùng 'I didn't catch that' hoặc hỏi xác nhận lại ý chính.",
        fixExercise: {
          id: "ex_l3_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Đổi câu nhờ nhắc lại thiếu tự nhiên sau sang cách nói công sở:",
          promptEn: "I don't understand what you mean. Say again please.",
          expectedAnswer: "Sorry, I didn't quite catch that—could you clarify what you meant?",
          alternativeAnswers: ["Just to clarify, could you repeat that last part?"],
          requiredKeywordGroups: [["catch", "clarify", "repeat", "missed"]],
          mechanicalVietlishExample: "I don't understand what you mean. Say again please.",
          explanationVi: "Dùng 'didn't quite catch that' hoặc 'just to clarify'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l3_u2_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ hợp ngữ cảnh nhất:",
        promptEn: "Before I send this proposal to the client, could you be _____ on it?",
        options: ["a second pair of eyes", "two eyes more", "a looking partner", "a double check eye"],
        expectedAnswer: "a second pair of eyes",
        explanationVi: "Thành ngữ 'a second pair of eyes' = người rà soát giúp."
      },
      {
        id: "ex_l3_u2_qr2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 động từ phù hợp (quá khứ):",
        promptEn: "Yesterday I _____ up the monthly report and emailed the team.",
        expectedAnswer: "wrapped",
        alternativeAnswers: ["finished"],
        explanationVi: "'wrap up' = hoàn tất gọn gàng."
      },
      {
        id: "ex_l3_u2_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu hỏi xác nhận lại thông tin:",
        orderingItems: ["Just to", "clarify,", "are we aiming", "for Friday?"],
        expectedAnswer: "Just to clarify, are we aiming for Friday?",
        explanationVi: "Mẫu câu xác nhận deadline cực chuẩn."
      },
      {
        id: "ex_l3_u2_qr4",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn câu báo cáo vướng mắc chuyên nghiệp nhất:",
        promptEn: "You can't finish because Finance hasn't approved the budget yet:",
        options: [
          "Everything else is ready, though I'm currently blocked waiting on finance sign-off.",
          "Finance is very slow so I cannot work.",
          "Not my fault, finance didn't do their job.",
          "I stop working because finance no reply."
        ],
        expectedAnswer: "Everything else is ready, though I'm currently blocked waiting on finance sign-off.",
        explanationVi: "Trình bày sự việc khách quan ('blocked waiting on...'), không chỉ trích đồng nghiệp."
      }
    ],
    finalChallenge: {
      id: "fc_l3_u2",
      scenarioVi: "Bạn tham gia họp Daily Sync 15 phút cùng trưởng nhóm nước ngoài. Bạn cần báo cáo tiến độ, hỏi làm rõ một chi tiết và nhờ đồng nghiệp xem giúp file.",
      promptEn: "Deliver your status update (yesterday, today, blocker), ask one clarifying question, and ask a teammate for a second pair of eyes.",
      promptVi: "Báo cáo tiến độ 3 phần (hôm qua, hôm nay, vướng mắc), đặt 1 câu hỏi làm rõ và nhờ đồng nghiệp rà soát giúp tài liệu.",
      targetDurationSec: 45,
      requiredCheckpointsVi: [
        "Đã làm hôm qua (wrapped up)",
        "Đang làm hôm nay + vướng mắc (blocked / waiting on)",
        "Câu hỏi làm rõ (Just to clarify...)",
        "Nhờ xem giúp (a second pair of eyes)"
      ],
      requiredKeywordGroups: [["yesterday", "wrapped", "finished"], ["today", "blocked", "waiting", "blocker"], ["clarify", "confirm", "check"], ["eyes", "minute", "review", "look"]],
      recommendedExpressions: [
        "I wrapped up ... yesterday, and today I'm...",
        "I'm currently blocked by...",
        "Just to clarify, ...",
        "I'd love a second pair of eyes on..."
      ],
      sampleAnswerEn: "Morning everyone! Yesterday I wrapped up the initial budget sheet, and today I'm finalizing the Q3 summary. I'm currently blocked by a missing sign-off from procurement. Just to clarify, should we keep the current deadline or push it to Monday? Also, if anyone has a quick minute after this call, I'd love a second pair of eyes on slide three.",
      sampleAnswerVi: "Chào buổi sáng mọi người! Hôm qua mình đã làm xong bảng ngân sách ban đầu, hôm nay đang chốt tóm tắt Q3. Hiện mình đang vướng chưa có duyệt từ bộ phận thu mua. Cho mình làm rõ chút: mình vẫn giữ deadline cũ hay dời sang thứ Hai ạ? Ngoài ra nếu ai rảnh 1 phút sau cuộc gọi, mình rất muốn nhờ xem giúp slide 3.",
      selfCheckCriteriaVi: [
        "Đủ 4 ý trong dưới 45–50 giây",
        "Âm đuôi rõ ở wrapped, blocked, clarification",
        "Không dùng 'I don't understand'"
      ]
    }
  },

  // 7. INTERMEDIATE (651-750) — L4_U1_PROBLEMS_SOLUTIONS
  {
    id: "L4_U1_PROBLEMS_SOLUTIONS",
    topicId: "T_PROBLEMS_SOLUTIONS",
    pillarId: "WORKPLACE_ENGLISH",
    levelId: "INTERMEDIATE",
    difficulty: 4,
    estimatedMinutes: 11,
    title: "Explaining Work Problems & Proposing Solutions",
    subtitleVi: "Báo cáo sự cố bình tĩnh và đề xuất phương án xử lý cụ thể",
    learningObjectivesVi: [
      "Trình bày vấn đề phát sinh rõ nguyên nhân + mức độ ảnh hưởng mà không gây hoảng loạn",
      "Luôn đi kèm 1–2 giải pháp đề xuất (A hoặc B) khi báo cáo sếp hoặc khách hàng",
      "Sử dụng từ nối mạch lạc ('To prevent this...', 'Our best option is...')"
    ],
    realLifeScenarioVi: "Một hạng mục trong dự án gặp lỗi kỹ thuật hoặc chậm nguồn cung khiến tiến độ có nguy cơ trễ 2 ngày.",
    expectedSpeakingOutcomeVi: "Nói mạch lạc 60 giây theo khung: Vấn đề -> Nguyên nhân -> Tác động -> 2 Giải pháp đề xuất.",
    warmUp: {
      situationVi: "Một báo cáo quan trọng bị thiếu dữ liệu từ đối tác ngay trước hạn nộp. Bạn mở lời báo sếp thế nào để vừa trung thực vừa thể hiện tính chủ động?",
      openQuestionEn: "Hey, I heard we ran into an issue with this week's deliverable. What happened, and how can we fix it?",
      openQuestionVi: "Này, mình nghe nói tuần này hạng mục bàn giao gặp trục trặc. Chuyện gì xảy ra và tụi mình xử lý thế nào?",
      sampleAnswerEn: "We ran into a slight delay because the partner's data feed broke, so the safest workaround is to export the backup report today.",
      sampleAnswerVi: "Tụi mình gặp trễ nhẹ do luồng dữ liệu đối tác bị lỗi, nên phương án chữa cháy an toàn nhất là xuất báo cáo dự phòng ngay hôm nay.",
      activationPromptsEn: [
        "We ran into an issue with...",
        "The root cause seems to be...",
        "To keep things moving, I suggest..."
      ],
      miniDialogue: [
        { speaker: "Huy", english: "Heads up—we hit a snag with the vendor shipment.", vietnamese: "Báo trước nhé — tụi mình gặp chút trục trặc với lô hàng nhà cung cấp." },
        { speaker: "Claire", english: "Thanks for flagging it early. What are our options?", vietnamese: "Cảm ơn đã báo sớm. Mình có các phương án nào?" }
      ]
    },
    expressions: [
      {
        id: "exp_l4_u1_1",
        english: "Just a quick heads-up: we ran into an unexpected snag with the data.",
        ipa: "/dʒʌst ə kwɪk hedz ʌp wi ræn ˈɪntə ən ˌʌnɪkˈspektɪd snæɡ wɪð ðə ˈdeɪtə/",
        vietnamese: "Báo trước nhanh nhé: tụi mình gặp một trục trặc ngoài dự kiến với phần dữ liệu.",
        contextVi: "Cụm 'heads-up' và 'run into a snag' (vướng trục trặc nhỏ) giúp báo tin xấu rất chuyên nghiệp, không gây sốc.",
        exampleEn: "Heads-up: we ran into a snag on the server setup, so testing will start an hour later.",
        exampleVi: "Báo trước nhé: tụi mình gặp chút trục trặc khi cài server nên phần test sẽ bắt đầu muộn 1 tiếng.",
        alternatives: [
          "I wanted to flag an issue early before it affects our timeline.",
          "We've hit a minor bottleneck on the data import."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nối 'heads-up' (/hedzʌp/) và 'ran into' (/rænˈɪntə/)."
      },
      {
        id: "exp_l4_u1_2",
        english: "It looks like the root cause is a configuration mismatch.",
        ipa: "/ɪt lʊks laɪk ðə ruːt kɔːz ɪz ə kənˌfɪɡjəˈreɪʃən ˈmɪsmætʃ/",
        vietnamese: "Có vẻ nguyên nhân gốc là do lệch cấu hình.",
        contextVi: "Giải thích nguyên nhân một cách khách quan dựa trên dữ kiện.",
        exampleEn: "After checking the logs, it looks like the root cause is an expired token.",
        exampleVi: "Sau khi kiểm tra log, có vẻ nguyên nhân gốc là token đã hết hạn.",
        alternatives: [
          "The main reason this happened is that...",
          "We traced the issue back to..."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Dùng 'It looks like...' (hedge nhẹ) khi vừa điều tra xong."
      },
      {
        id: "exp_l4_u1_3",
        english: "In the meantime, a quick workaround would be to split the batch.",
        ipa: "/ɪn ðə ˈmiːntaɪm ə kwɪk ˈwɜːrkəraʊnd wʊd bi tə splɪt ðə bætʃ/",
        vietnamese: "Trong lúc chờ đợi, một giải pháp tạm thời nhanh là tách lô hàng ra.",
        contextVi: "'workaround' = giải pháp tạm thời để công việc không bị đứng lại trong khi chờ sửa dứt điểm.",
        exampleEn: "In the meantime, a simple workaround is to upload the CSV manually.",
        exampleVi: "Trong lúc chờ, cách xử lý tạm đơn giản là tải file CSV lên thủ công.",
        alternatives: [
          "As a temporary fix, we can...",
          "To keep the team unblocked right now, we could..."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nhấn âm 1 ở 'WORK-around' (/ˈwɜːrkəraʊnd/)."
      },
      {
        id: "exp_l4_u1_4",
        english: "Long-term, we can prevent this by automating the daily check.",
        ipa: "/lɔːŋ tɜːrm wi kæn prɪˈvent ðɪs baɪ ˈɔːtəmeɪtɪŋ ðə ˈdeɪli tʃek/",
        vietnamese: "Về dài hạn, chúng ta có thể ngăn lỗi này bằng cách tự động hóa kiểm tra hằng ngày.",
        contextVi: "Thể hiện tư duy hệ thống: phân biệt giải pháp tạm thời (workaround) và phòng ngừa dài hạn.",
        exampleEn: "Long-term, we can prevent delays by keeping two weeks of safety stock.",
        exampleVi: "Về dài hạn, ta có thể phòng tránh trễ hàng bằng cách giữ 2 tuần tồn kho an toàn.",
        alternatives: [
          "To make sure this doesn't happen again, I recommend...",
          "Going forward, we should add an automated check."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Cấu trúc 'prevent this by + V-ing' (/prɪˈvent ðɪs baɪ ˈɔːtəmeɪtɪŋ/)."
      }
    ],
    vocabulary: [
      {
        id: "voc_l4_u1_1",
        phrase: "heads-up",
        ipa: "/ˈhedz ʌp/",
        meaningVi: "lời báo trước / cảnh báo sớm",
        exampleEn: "Thanks for the heads-up about tomorrow's maintenance.",
        exampleVi: "Cảm ơn đã báo trước về lịch bảo trì ngày mai nhé.",
        collocations: ["give someone a heads-up", "just a quick heads-up", "thanks for the heads-up"],
        vietnameseMistakeVi: "Hay nói 'inform before'; trong nói chuyện hằng ngày, 'give a heads-up' tự nhiên gấp bội."
      },
      {
        id: "voc_l4_u1_2",
        phrase: "workaround",
        ipa: "/ˈwɜːrkəraʊnd/",
        meaningVi: "giải pháp tạm thời / cách lách để chạy tiếp",
        exampleEn: "We don't have a permanent fix yet, but there's an easy workaround.",
        exampleVi: "Mình chưa có bản sửa vĩnh viễn nhưng có cách xử lý tạm khá dễ.",
        collocations: ["a temporary workaround", "find a workaround"],
        vietnameseMistakeVi: "Phân biệt 'workaround' (chữa cháy tạm) với 'permanent fix' (sửa dứt điểm)."
      },
      {
        id: "voc_l4_u1_3",
        phrase: "flag an issue",
        ipa: "/flæɡ ən ˈɪʃuː/",
        meaningVi: "báo sớm / đánh dấu một vấn đề cần chú ý",
        exampleEn: "I wanted to flag a potential risk in the schedule.",
        exampleVi: "Tôi muốn báo sớm một rủi ro tiềm ẩn trong lịch trình.",
        collocations: ["flag early", "flag a risk", "flag for review"],
        vietnameseMistakeVi: "Đọc 'issue' là /ˈɪʃuː/ (không đọc /ɪs-juː/)."
      },
      {
        id: "voc_l4_u1_4",
        phrase: "trace back to",
        ipa: "/treɪs bæk tuː/",
        meaningVi: "truy ngược nguyên nhân về",
        exampleEn: "We traced the error back to a typo in the spreadsheet.",
        exampleVi: "Tụi mình truy ra lỗi do một lỗi gõ nhầm trong bảng tính.",
        collocations: ["trace the root cause back to", "trace an issue"],
        vietnameseMistakeVi: "Cụm động từ cực hay thay cho 'find the reason is'."
      }
    ],
    modelDialogue: {
      contextVi: "Huy gọi nhanh cho quản lý dự án (Claire) để báo cáo sự cố chậm giao hàng từ nhà cung cấp và đề xuất hướng xử lý.",
      characters: ["Huy", "Claire"],
      lines: [
        { speaker: "Huy", english: "Hey Claire, do you have two minutes? Just a quick heads-up: we ran into a snag with the packaging vendor.", vietnamese: "Chào Claire, bạn có 2 phút không? Báo trước nhanh nhé: tụi mình gặp trục trặc với nhà cung cấp bao bì." },
        { speaker: "Claire", english: "Thanks for flagging it early, Huy. What's the impact on Friday's launch?", vietnamese: "Cảm ơn đã báo sớm, Huy. Mức ảnh hưởng tới lịch ra mắt thứ Sáu sao rồi?" },
        { speaker: "Huy", english: "We traced the delay back to a customs hold at the port, so the full batch won't arrive until Monday.", vietnamese: "Tụi mình truy ra nguyên nhân trễ do kẹt hải quan ở cảng, nên cả lô hàng phải tới thứ Hai mới về." },
        { speaker: "Claire", english: "Oof, Monday cuts it really close. Do we have any workaround?", vietnamese: "Ồ, thứ Hai thì sát giờ quá. Tụi mình có phương án tạm thời nào không?" },
        { speaker: "Huy", english: "Yes! In the meantime, a quick workaround is to air-freight twenty percent of the boxes by Thursday to cover our launch day.", vietnamese: "Có! Trong lúc chờ, phương án nhanh là chuyển 20% hộp bằng đường bay về trước thứ Năm để kịp ngày ra mắt." },
        { speaker: "Claire", english: "Smart! What about preventing this next quarter?", vietnamese: "Thông minh đấy! Thế còn cách phòng tránh cho quý sau thì sao?" },
        { speaker: "Huy", english: "Long-term, we can prevent this by qualifying a local backup supplier and keeping one week of safety stock.", vietnamese: "Về dài hạn, mình có thể ngăn việc này bằng cách đánh giá thêm một nhà cung cấp dự phòng trong nước và giữ 1 tuần tồn kho an toàn." }
      ],
      importantExpressions: [
        "Just a quick heads-up: we ran into a snag...",
        "We traced the delay back to...",
        "In the meantime, a quick workaround is..."
      ],
      naturalAlternatives: [
        "Thanks for flagging it early -> Appreciate the early heads-up",
        "cuts it really close -> is pretty tight"
      ],
      naturalnessNotesVi: [
        "Khi báo cáo vấn đề cho cấp trên, cấu trúc 4 bước (Heads-up -> Tác động -> Workaround -> Long-term fix) luôn tạo sự tin cậy tuyệt đối."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l4_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe báo cáo và xác định đâu là giải pháp tạm thời (workaround):",
        difficulty: 4,
        promptEn: "What is the speaker's short-term workaround?",
        audioTextEn: "We ran into a snag with the automated sync. In the meantime, a quick workaround is to export the daily report manually until engineering pushes the fix.",
        options: [
          "Export the daily report manually for now",
          "Cancel the report for the entire month",
          "Fire the engineering team",
          "Wait without sending any data"
        ],
        expectedAnswer: "Export the daily report manually for now",
        explanationVi: "Chú ý từ khóa 'workaround' đi với 'export the daily report manually'."
      },
      {
        id: "ex_l4_u1_lis2",
        type: "CONVERSATION_COMPLETION",
        instructionVi: "Chọn câu nối tự nhiên nhất sau khi trình bày nguyên nhân sự cố:",
        promptEn: "We traced the error back to a broken link. _____",
        options: [
          "In the meantime, a quick workaround would be to share the direct PDF.",
          "So I cannot do anything until you solve it.",
          "Explain me why it is broken.",
          "It is not my responsibility."
        ],
        expectedAnswer: "In the meantime, a quick workaround would be to share the direct PDF.",
        explanationVi: "Luôn đi kèm giải pháp ngay sau khi nêu nguyên nhân."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l4_u1_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Shadowing: đọc mượt nhịp báo cáo sự cố không bị gãy câu.",
        difficulty: 4,
        promptEn: "Just a quick heads-up: we ran into an unexpected snag, so I'd like to propose a workaround.",
        promptVi: "Báo trước nhanh nhé: tụi mình gặp một trục trặc ngoài dự kiến, nên mình muốn đề xuất giải pháp tạm.",
        audioTextEn: "Just a quick heads-up: we ran into an unexpected snag, so I'd like to propose a workaround.",
        expectedAnswer: "Just a quick heads-up: we ran into an unexpected snag, so I'd like to propose a workaround.",
        explanationVi: "Nối 'heads-up' và 'ran into an'."
      },
      {
        id: "ex_l4_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu nêu nguyên nhân và giải pháp dài hạn:",
        difficulty: 4,
        promptEn: "We traced the issue back to a configuration mismatch, and long-term we can prevent it by automating checks.",
        promptVi: "Chúng tôi truy ra lỗi từ việc lệch cấu hình, và về dài hạn có thể ngăn ngừa bằng cách tự động kiểm tra.",
        audioTextEn: "We traced the issue back to a configuration mismatch, and long-term we can prevent it by automating checks.",
        expectedAnswer: "We traced the issue back to a configuration mismatch, and long-term we can prevent it by automating checks.",
        explanationVi: "Nhấn ở 'traced', 'mismatch', 'automating'."
      },
      {
        id: "ex_l4_u1_spk_c",
        type: "SITUATION_RESPONSE",
        practiceTag: "Practice C",
        instructionVi: "Xử lý tình huống bằng tiếng Anh tự nhiên:",
        difficulty: 4,
        promptVi: "File báo cáo tự động bị lỗi công thức 2 tiếng trước giờ họp. Hãy báo trước cho sếp và đưa ra 1 giải pháp chữa cháy ngay.",
        expectedAnswer: "Just a quick heads-up: we ran into a formula issue in the auto-report. In the meantime, a quick workaround is to pull the numbers manually so we stay on schedule for the meeting.",
        alternativeAnswers: [
          "I wanted to flag an issue early—the auto-report broke, so as a temporary fix I'm pulling the core metrics manually for today's meeting."
        ],
        requiredKeywordGroups: [["heads-up", "flag", "issue", "snag", "problem"], ["workaround", "temporary", "fix", "manually", "option", "suggest"]],
        mechanicalVietlishExample: "Boss, report is broken, I don't know how to fix before meeting.",
        explanationVi: "Không báo tin xấu trống không — luôn kèm từ khóa workaround/fix."
      },
      {
        id: "ex_l4_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu hỏi của quản lý và trả lời có cấu trúc (Nguyên nhân -> Tác động -> Giải pháp):",
        difficulty: 4,
        promptEn: "Why did the client delivery get delayed, and what are we doing to recover?",
        promptVi: "Tại sao việc giao cho khách hàng bị trễ và chúng ta đang làm gì để khắc phục?",
        audioTextEn: "Why did the client delivery get delayed, and what are we doing to recover?",
        expectedAnswer: "We traced the delay back to missing specs from the vendor. In the meantime, we're splitting the delivery so the client gets the core items by Friday, and long-term we'll add an earlier check-in.",
        alternativeAnswers: [
          "The root cause was an unexpected testing bug. As a workaround, we rolled back the faulty piece and we're releasing the rest tomorrow."
        ],
        requiredKeywordGroups: [["cause", "traced", "because", "due"], ["workaround", "fix", "splitting", "recover", "prevent", "long-term"]],
        explanationVi: "Tách bạch ngắn gọn 3 ý để câu trả lời đầy sức nặng."
      },
      {
        id: "ex_l4_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai báo cáo sự cố cho khách hàng hoặc trưởng dự án:",
        difficulty: 4,
        rolePlayRoleVi: "Trưởng nhóm thực thi",
        rolePlayPartnerVi: "David (Trưởng dự án)",
        rolePlayObjectiveVi: "Báo sớm sự cố, giải thích nguyên nhân gốc và chốt giải pháp tạm thời + dài hạn.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hey, thanks for hopping on a quick call. What's the issue you wanted to flag?",
            partnerLineVi: "Chào bạn, cảm ơn đã gọi nhanh. Vấn đề bạn muốn báo sớm là gì thế?",
            learnerGoalVi: "Báo sự cố ('heads-up' / 'ran into a snag') và nêu nguyên nhân.",
            suggestedEn: "Just a quick heads-up: we ran into a snag on the staging server. We traced it back to a configuration mismatch after yesterday's update.",
            expectedKeywords: ["heads-up", "snag", "issue", "traced", "cause", "mismatch", "problem", "delay"]
          },
          {
            partnerLineEn: "Got it. Does this block today's demo, and how do we stop it from happening again?",
            partnerLineVi: "Hiểu rồi. Việc này có làm kẹt buổi demo hôm nay không và làm sao tránh lặp lại?",
            learnerGoalVi: "Nêu giải pháp tạm (workaround) cho hôm nay và giải pháp phòng ngừa dài hạn.",
            suggestedEn: "As a workaround, we can run the demo on our backup environment today, and long-term we'll prevent this by adding an automated check before deployments.",
            expectedKeywords: ["workaround", "backup", "fix", "long-term", "prevent", "automated", "check"]
          }
        ],
        expectedAnswer: "We ran into a snag traced to a config mismatch. As a workaround we'll use our backup today, and long-term we'll add automated checks.",
        requiredKeywordGroups: [["snag", "issue", "traced", "cause"], ["workaround", "backup", "prevent", "long-term"]]
      },
      {
        id: "ex_l4_u1_spk_f",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Thử thách 60 giây: Trình bày một sự cố công việc thực tế và cách xử lý.",
        difficulty: 4,
        promptEn: "In 60 seconds, explain a real or realistic work problem you faced: what happened, the root cause, your immediate workaround, and how you prevented it long-term.",
        promptVi: "Nói 60 giây về một sự cố công việc: chuyện gì xảy ra, nguyên nhân gốc, cách xử lý tạm và biện pháp ngăn lặp lại.",
        suggestedStructureVi: [
          "1. Mở đầu: Recently we ran into an unexpected snag with...",
          "2. Nguyên nhân: We traced the issue back to...",
          "3. Chữa cháy: In the meantime, our workaround was...",
          "4. Dài hạn: Long-term, we prevented this by..."
        ],
        targetDurationSec: 60,
        expectedAnswer: "Last month we ran into a snag when a key supplier delayed our shipment by four days. We traced the issue back to a customs paperwork error. In the meantime, our workaround was to pull from our safety stock and split a small air shipment for urgent orders. Long-term, we prevented repeat delays by creating a pre-shipment compliance checklist.",
        requiredKeywordGroups: [["snag", "issue", "problem", "delay"], ["traced", "cause", "because"], ["workaround", "fix", "meantime"], ["prevent", "long-term", "future"]],
        scoringCriteriaVi: [
          "Trình bày mạch lạc đủ 4 bước",
          "Có từ nối chuyển đoạn tự nhiên",
          "Tốc độ 110–140 WPM, ít ậm ừ"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l4_u1_1",
        categoryVi: "Dùng sai 'explain me' hoặc 'discuss about'",
        incorrectEn: "Let me explain you the problem and discuss about the solution.",
        correctEn: "Let me explain the problem to you and discuss the solution.",
        naturalEn: "Let me walk you through the issue and propose a solution.",
        explanationVi: "Không nói 'explain me' (phải là 'explain to me') và không dùng 'discuss about' (chỉ dùng 'discuss + danh từ').",
        fixExercise: {
          id: "ex_l4_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa 2 lỗi giới từ kinh điển trong câu sau:",
          promptEn: "Please explain me why we need to discuss about this delay.",
          expectedAnswer: "Please explain to me why we need to discuss this delay.",
          alternativeAnswers: ["Could you walk me through why we need to discuss this delay?"],
          requiredKeywordGroups: [["explain to me", "walk me through"], ["discuss this delay"]],
          mechanicalVietlishExample: "Please explain me why we need to discuss about this delay.",
          explanationVi: "Sửa thành 'explain to me' và bỏ 'about' sau 'discuss'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l4_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng cho 'giải pháp chữa cháy tạm thời':",
        promptEn: "Until engineering patches the bug, our best _____ is to restart the service daily.",
        options: ["workaround", "workplace", "workload", "workshop"],
        expectedAnswer: "workaround",
        explanationVi: "'workaround' = cách xử lý tạm thời."
      },
      {
        id: "ex_l4_u1_qr2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền cụm báo trước sớm (2 từ nối bằng gạch ngang):",
        promptEn: "Thanks for giving us an early _____ about the delay!",
        expectedAnswer: "heads-up",
        alternativeAnswers: ["heads up"],
        explanationVi: "'give a heads-up' = báo trước sớm."
      },
      {
        id: "ex_l4_u1_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu trình bày nguyên nhân gốc:",
        orderingItems: ["We traced", "the issue", "back to", "a config mismatch."],
        expectedAnswer: "We traced the issue back to a config mismatch.",
        explanationVi: "Cấu trúc 'trace [issue] back to [cause]'."
      },
      {
        id: "ex_l4_u1_qr4",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn câu mở đầu chuyên nghiệp nhất khi báo sếp về rủi ro trễ hạn:",
        promptEn: "You realize a vendor delay might affect Friday's release:",
        options: [
          "Just a quick heads-up: we ran into a snag, and here's a workaround I'd suggest.",
          "We are going to fail Friday because the vendor is terrible.",
          "Explain me what I should do now.",
          "I didn't know anything, sorry."
        ],
        expectedAnswer: "Just a quick heads-up: we ran into a snag, and here's a workaround I'd suggest.",
        explanationVi: "Luôn đi thẳng vào vấn đề + phương án giải quyết."
      }
    ],
    finalChallenge: {
      id: "fc_l4_u1",
      scenarioVi: "Hệ thống thanh toán / giao hàng vừa gặp lỗi trước 3 tiếng khi khách hàng lớn kiểm tra. Bạn phải gọi báo nhanh cho quản lý.",
      promptEn: "Flag the issue clearly, explain the root cause, propose a short-term workaround to protect the client demo, and state one long-term prevention step.",
      promptVi: "Báo sự cố, nêu nguyên nhân gốc, đề xuất giải pháp tạm bảo vệ buổi demo với khách hàng và 1 bước phòng ngừa dài hạn.",
      targetDurationSec: 60,
      requiredCheckpointsVi: [
        "Báo trước sớm (heads-up / flag an issue)",
        "Nguyên nhân gốc (root cause / traced back to)",
        "Giải pháp tạm (workaround)",
        "Giải pháp dài hạn (long-term / prevent)"
      ],
      requiredKeywordGroups: [["heads-up", "flag", "snag", "issue"], ["cause", "traced", "because"], ["workaround", "temporary", "meantime"], ["long-term", "prevent", "future"]],
      recommendedExpressions: [
        "Just a quick heads-up: we ran into a snag...",
        "We traced the issue back to...",
        "In the meantime, a quick workaround is...",
        "Long-term, we can prevent this by..."
      ],
      sampleAnswerEn: "Hey, just a quick heads-up: we ran into an unexpected snag on the checkout page three hours before the client review. We traced the root cause back to a broken API key after last night's update. In the meantime, a quick workaround is to switch to our backup key so the demo runs smoothly. Long-term, we can prevent this by adding an automated pre-flight check to our deployment pipeline.",
      sampleAnswerVi: "Chào anh/chị, báo trước nhanh chút: tụi mình vừa gặp trục trặc ngoài dự kiến ở trang thanh toán 3 tiếng trước buổi review với khách. Tụi mình truy ra nguyên nhân gốc do khóa API bị lỗi sau bản cập nhật tối qua. Trong lúc chờ, cách chữa cháy nhanh là chuyển sang khóa dự phòng để demo chạy mượt. Về dài hạn, tụi mình sẽ thêm bước kiểm tra tự động trước mỗi lần triển khai.",
      selfCheckCriteriaVi: [
        "Giọng bình tĩnh, tập trung giải pháp",
        "Không dùng 'explain me' hay 'discuss about'",
        "Đủ cả workaround và phòng ngừa dài hạn"
      ]
    }
  },

  // 8. INTERMEDIATE (651-750) — L4_U2_MEETINGS_OPINIONS
  {
    id: "L4_U2_MEETINGS_OPINIONS",
    topicId: "T_MEETINGS",
    pillarId: "WORKPLACE_ENGLISH",
    levelId: "INTERMEDIATE",
    difficulty: 4,
    estimatedMinutes: 11,
    title: "Participating in Meetings: Opinions & Disagreement",
    subtitleVi: "Xin phát biểu, nêu quan điểm và phản biện lịch sự trong họp",
    learningObjectivesVi: [
      "Biết cách chen lời lịch sự trong cuộc họp online (Zoom/Google Meet) mà không thô lỗ",
      "Nêu quan điểm thuyết phục và tiếp nối ý của đồng nghiệp",
      "Bất đồng quan điểm mềm mại ('I see where you're coming from, though...')"
    ],
    realLifeScenarioVi: "Cuộc họp nhóm thảo luận về hướng triển khai sản phẩm hoặc kế hoạch ra mắt chiến dịch mới.",
    expectedSpeakingOutcomeVi: "Tự tin phát biểu ý kiến, phản biện lịch sự một đề xuất chưa hợp lý và đề xuất phương án tốt hơn.",
    warmUp: {
      situationVi: "Trong cuộc họp, đồng nghiệp đề xuất bỏ qua bước kiểm thử để ra mắt sớm, nhưng bạn thấy rủi ro cao. Bạn sẽ mở lời phản biện thế nào?",
      openQuestionEn: "We're thinking of skipping the pilot test and launching next Monday. What's your take on that?",
      openQuestionVi: "Mình đang tính bỏ qua bước chạy thử nghiệm và ra mắt luôn thứ Hai tới. Quan điểm của bạn thế nào?",
      sampleAnswerEn: "I see the benefit of launching early, though skipping the pilot might expose customers to avoidable bugs.",
      sampleAnswerVi: "Mình hiểu lợi ích của việc ra mắt sớm, nhưng bỏ qua bước chạy thử có thể khiến khách hàng gặp những lỗi đáng lẽ tránh được.",
      activationPromptsEn: [
        "Sorry to jump in, could I add a quick point?",
        "From my perspective...",
        "I see where you're coming from, though..."
      ],
      miniDialogue: [
        { speaker: "Kevin", english: "I think we should cut the training session to save time.", vietnamese: "Mình nghĩ nên cắt buổi hướng dẫn để tiết kiệm thời gian." },
        { speaker: "Linh", english: "Sorry to jump in—I get that we're short on time, though skipping training might slow the team down later.", vietnamese: "Xin lỗi ngắt lời chút — mình hiểu tụi mình thiếu thời gian, nhưng bỏ hướng dẫn có thể làm cả nhóm chậm lại sau này đấy." }
      ]
    },
    expressions: [
      {
        id: "exp_l4_u2_1",
        english: "Sorry to jump in—could I quickly add one point before we move on?",
        ipa: "/ˈsɑːri tə dʒʌmp ɪn kʊd aɪ ˈkwɪkli æd wʌn pɔɪnt bɪˈfɔːr wi muːv ɑːn/",
        vietnamese: "Xin lỗi vì ngắt lời — mình bổ sung nhanh một ý trước khi qua mục mới được không?",
        contextVi: "Cực kỳ hữu ích trong họp online khi mọi người nói liên tục và bạn cần cơ hội phát biểu.",
        exampleEn: "Sorry to jump in, Kevin—can I clarify one detail on that timeline?",
        exampleVi: "Xin lỗi cắt ngang Kevin chút — mình làm rõ một chi tiết ở mốc thời gian đó được không?",
        alternatives: [
          "Mind if I chime in for a second?",
          "Before we wrap up this topic, I'd like to add one thing."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nối 'jump in' (/dʒʌmpɪn/) và 'move on' (/muːvɑːn/)."
      },
      {
        id: "exp_l4_u2_2",
        english: "Building on what Anna said, we should prioritize user feedback first.",
        ipa: "/ˈbɪldɪŋ ɑːn wʌt ˈænə sed wi ʃʊd praɪˈɔːrətaɪz ˈjuːzər ˈfiːdbæk fɜːrst/",
        vietnamese: "Tiếp nối ý của Anna, chúng ta nên ưu tiên phản hồi người dùng trước.",
        contextVi: "Kỹ thuật giao tiếp thông minh: ghi nhận đồng nghiệp rồi mới nối sang đề xuất của bạn.",
        exampleEn: "Building on David's point, splitting the budget into two phases makes a lot of sense.",
        exampleVi: "Tiếp nối ý của David, chia ngân sách làm hai giai đoạn nghe rất hợp lý.",
        alternatives: [
          "To echo Anna's point...",
          "I'm totally aligned with Anna, and I'd also suggest..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nhấn âm 2 ở 'pri-OR-itize' (/praɪˈɔːrətaɪz/)."
      },
      {
        id: "exp_l4_u2_3",
        english: "I see where you're coming from, though I have one concern about the cost.",
        ipa: "/aɪ siː wer jʊr ˈkʌmɪŋ frʌm ðoʊ aɪ hæv wʌn kənˈsɜːrn əˈbaʊt ðə kɔːst/",
        vietnamese: "Mình hiểu góc nhìn của bạn, tuy nhiên mình hơi băn khoăn về phần chi phí.",
        contextVi: "Mẫu câu phản biện vàng nơi công sở: công nhận đối phương trước, nêu phản đối bằng 'though' sau.",
        exampleEn: "I see where you're coming from, though rushing the release could hurt quality.",
        exampleVi: "Mình hiểu ý bạn, nhưng đẩy vội ngày phát hành có thể ảnh hưởng chất lượng.",
        alternatives: [
          "That's a fair point; however, we also need to consider...",
          "I hear you, though from a practical standpoint..."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Chú ý âm /ð/ ở 'though' và trọng âm 2 ở 'con-CERN'."
      },
      {
        id: "exp_l4_u2_4",
        english: "Just to make sure we're on the same page, who owns the next step?",
        ipa: "/dʒʌst tə meɪk ʃʊr wɪr ɑːn ðə seɪm peɪdʒ huː oʊnz ðə nekst step/",
        vietnamese: "Để chắc chắn tụi mình hiểu thống nhất với nhau, ai sẽ phụ trách bước tiếp theo nhỉ?",
        contextVi: "Câu chốt cuộc họp đẳng cấp giúp mọi người rõ trách nhiệm, tránh họp xong không ai làm.",
        exampleEn: "Before we wrap up, let's make sure we're on the same page on the Friday deadline.",
        exampleVi: "Trước khi kết thúc, mình chốt lại cho chắc chắn thống nhất về deadline thứ Sáu nhé.",
        alternatives: [
          "Just to confirm we're aligned...",
          "Let's quickly recap our action items."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Cụm 'on the same page' = hiểu giống nhau / thống nhất quan điểm."
      }
    ],
    vocabulary: [
      {
        id: "voc_l4_u2_1",
        phrase: "on the same page",
        ipa: "/ɑːn ðə seɪm peɪdʒ/",
        meaningVi: "thống nhất quan điểm / hiểu giống nhau",
        exampleEn: "Let's sync for five minutes so everyone is on the same page.",
        exampleVi: "Họp nhanh 5 phút để mọi người cùng thống nhất nhé.",
        collocations: ["get on the same page", "make sure we're on the same page"],
        vietnameseMistakeVi: "Thay vì nói 'understand the same', dùng 'on the same page' cực kỳ tự nhiên."
      },
      {
        id: "voc_l4_u2_2",
        phrase: "chime in / jump in",
        ipa: "/tʃaɪm ɪn/",
        meaningVi: "xen vào phát biểu (một cách lịch sự)",
        exampleEn: "Feel free to chime in if you have ideas.",
        exampleVi: "Cứ thoải mái góp ý nhé nếu bạn có ý tưởng.",
        collocations: ["sorry to jump in", "chime in with a thought"],
        vietnameseMistakeVi: "Đừng nói 'cut your words'; dùng 'Sorry to jump in' hoặc 'Mind if I chime in?'."
      },
      {
        id: "voc_l4_u2_3",
        phrase: "a fair point",
        ipa: "/ə fer pɔɪnt/",
        meaningVi: "một ý kiến hợp lý, đáng cân nhắc",
        exampleEn: "That's a fair point—let's factor that into the timeline.",
        exampleVi: "Ý đó hợp lý đấy — mình sẽ tính yếu tố đó vào lịch trình.",
        collocations: ["make a fair point", "that's a valid point"],
        vietnameseMistakeVi: "Giúp phản hồi mềm mại ngay cả khi bạn chưa đồng ý 100%."
      },
      {
        id: "voc_l4_u2_4",
        phrase: "action items",
        ipa: "/ˈækʃən ˈaɪtəmz/",
        meaningVi: "các đầu việc cần làm sau cuộc họp",
        exampleEn: "I'll send a summary email with our action items.",
        exampleVi: "Tôi sẽ gửi email tóm tắt kèm các đầu việc cần làm.",
        collocations: ["assign action items", "follow up on action items"],
        vietnameseMistakeVi: "Thay cho 'works need to do after meeting'."
      }
    ],
    modelDialogue: {
      contextVi: "Linh, Kevin và Anna họp thảo luận kế hoạch ra mắt tính năng mới.",
      characters: ["Kevin", "Anna", "Linh"],
      lines: [
        { speaker: "Kevin", english: "Alright everyone, I propose we launch the new dashboard next Monday so we hit our monthly goal.", vietnamese: "Rồi mọi người, mình đề xuất ra mắt dashboard mới thứ Hai tuần sau để đạt mục tiêu tháng." },
        { speaker: "Anna", english: "That's tempting, though QA hasn't tested mobile layouts yet.", vietnamese: "Nghe hấp dẫn đấy, nhưng QA chưa kiểm thử giao diện di động." },
        { speaker: "Linh", english: "Sorry to jump in—could I add one quick point before we decide?", vietnamese: "Xin lỗi ngắt lời chút — mình thêm nhanh một ý trước khi chốt được không?" },
        { speaker: "Kevin", english: "Sure, go ahead, Linh.", vietnamese: "Được chứ, nói đi Linh." },
        { speaker: "Linh", english: "Building on what Anna said, over sixty percent of our users open the app on mobile. I see where you're coming from on hitting the goal, though launching with mobile bugs could hurt user trust.", vietnamese: "Tiếp nối ý của Anna, hơn 60% người dùng mở app trên điện thoại. Mình hiểu góc nhìn của bạn về mục tiêu tháng, nhưng ra mắt khi bản mobile còn lỗi sẽ ảnh hưởng uy tín với người dùng." },
        { speaker: "Kevin", english: "Fair point! What if we push launch to Wednesday so QA gets two full days?", vietnamese: "Ý rất hợp lý! Vậy mình lùi sang thứ Tư để QA có trọn 2 ngày test nhé?" },
        { speaker: "Linh", english: "Wednesday works! Just to make sure we're on the same page, Anna will finalize mobile checks by Tuesday evening, and I'll prep the release notes.", vietnamese: "Thứ Tư ổn đấy! Để chắc chắn thống nhất, Anna sẽ xong phần kiểm tra mobile trước tối thứ Ba, còn mình chuẩn bị thông báo phát hành." }
      ],
      importantExpressions: [
        "Sorry to jump in—could I add one quick point?",
        "Building on what Anna said...",
        "I see where you're coming from, though...",
        "Just to make sure we're on the same page..."
      ],
      naturalAlternatives: [
        "Fair point -> That makes sense",
        "go ahead -> please share"
      ],
      naturalnessNotesVi: [
        "Kết hợp 1 con số thực tế ('over 60% of our users') làm cho lời phản biện vừa khách quan vừa cực kỳ thuyết phục."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l4_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu phát biểu và xác định thái độ của người nói:",
        difficulty: 4,
        promptEn: "What is the speaker doing?",
        audioTextEn: "I see where you're coming from on cutting costs, though removing customer support hours might increase churn.",
        options: [
          "Politely disagreeing by raising a risk",
          "Completely agreeing without any concern",
          "Ending the meeting immediately",
          "Asking about lunch plans"
        ],
        expectedAnswer: "Politely disagreeing by raising a risk",
        explanationVi: "Cấu trúc 'I see where you're coming from, though...' dùng để phản biện lịch sự."
      },
      {
        id: "ex_l4_u2_lis2",
        type: "DIALOGUE_ORDERING",
        instructionVi: "Sắp xếp 4 câu sau theo trình tự họp chuyên nghiệp:",
        difficulty: 4,
        orderingItems: [
          "Sorry to jump in—could I share one quick thought?",
          "Building on what Minh said, customer retention is our priority.",
          "I see your point on speed, though quality matters more here.",
          "Great, let's make sure we're on the same page on next steps."
        ],
        expectedAnswer: "Sorry to jump in—could I share one quick thought? Building on what Minh said, customer retention is our priority. I see your point on speed, though quality matters more here. Great, let's make sure we're on the same page on next steps.",
        explanationVi: "Trình tự: Xin phát biểu -> Nối ý đồng nghiệp -> Phản biện mềm -> Chốt thống nhất."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l4_u2_spk_a",
        type: "LISTEN_AND_REPEAT",
        practiceTag: "Practice A",
        instructionVi: "Nghe và lặp lại câu phản biện mềm mại:",
        difficulty: 4,
        promptEn: "I see where you're coming from, though I have one concern about the timeline.",
        promptVi: "Mình hiểu góc nhìn của bạn, tuy nhiên mình hơi băn khoăn về mốc thời gian.",
        audioTextEn: "I see where you're coming from, though I have one concern about the timeline.",
        expectedAnswer: "I see where you're coming from, though I have one concern about the timeline.",
        explanationVi: "Nhấn nhẹ ở 'coming from' và 'concern'."
      },
      {
        id: "ex_l4_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu xin phép phát biểu trong cuộc họp:",
        difficulty: 4,
        promptEn: "Sorry to jump in—building on what Sarah said, could we align on the scope first?",
        promptVi: "Xin lỗi ngắt lời chút — tiếp nối ý Sarah, mình thống nhất phạm vi trước được không?",
        audioTextEn: "Sorry to jump in—building on what Sarah said, could we align on the scope first?",
        expectedAnswer: "Sorry to jump in—building on what Sarah said, could we align on the scope first?",
        explanationVi: "Chú ý nối âm 'jump in' và nhấn nhẹ tên 'Sarah'."
      },
      {
        id: "ex_l4_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt ý tiếng Việt sau theo văn phong họp quốc tế:",
        difficulty: 4,
        promptVi: "Mình hiểu ý của bạn về việc tiết kiệm chi phí, nhưng giảm chất lượng sản phẩm sẽ làm mất khách hàng đấy.",
        expectedAnswer: "I see where you're coming from on saving costs, though lowering product quality could lose us customers.",
        alternativeAnswers: [
          "That's a fair point about saving money, however cutting quality might hurt customer trust."
        ],
        requiredKeywordGroups: [["coming from", "point", "understand", "hear"], ["cost", "costs", "saving", "money"], ["though", "however", "but"], ["quality", "customers", "trust"]],
        mechanicalVietlishExample: "I understand you want save money, but low quality will make customer go away.",
        explanationVi: "Dùng 'I see where you're coming from, though...' nghe mềm mại và thuyết phục hơn 'I understand..., but...'."
      },
      {
        id: "ex_l4_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe đề xuất trong họp và nêu ý kiến đồng ý hoặc phản biện có lý do:",
        difficulty: 4,
        promptEn: "Should our team switch to daily 30-minute status meetings instead of quick 10-minute standups?",
        promptVi: "Đội mình có nên đổi sang họp báo cáo 30 phút mỗi ngày thay vì họp nhanh 10 phút không?",
        audioTextEn: "Should our team switch to daily 30-minute status meetings instead of quick 10-minute standups?",
        expectedAnswer: "I see why longer syncs could help, though thirty minutes every day might eat into deep work time. Keeping it at ten minutes and using chat for details works better in my opinion.",
        alternativeAnswers: [
          "From my perspective, a quick ten-minute standup is much more efficient, and we can hold deeper discussions only when needed."
        ],
        requiredKeywordGroups: [["minute", "standup", "time", "focus", "efficient"], ["though", "opinion", "perspective", "prefer", "think"]],
        explanationVi: "Luôn nêu 1 lý do thực tế ('eat into deep work time' / 'more efficient')."
      },
      {
        id: "ex_l4_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai tham gia họp chốt kế hoạch với trưởng nhóm:",
        difficulty: 4,
        rolePlayRoleVi: "Thành viên chủ chốt trong nhóm",
        rolePlayPartnerVi: "Alex (Trưởng nhóm)",
        rolePlayObjectiveVi: "Xin phép góp ý, phản biện khéo việc cắt bước kiểm tra và chốt đầu việc.",
        rolePlayTurns: [
          {
            partnerLineEn: "Okay, since we're tight on time, let's skip the final review and send the proposal straight to the client. Any objections?",
            partnerLineVi: "Ok, vì gấp thời gian nên mình bỏ qua bước duyệt cuối và gửi thẳng bản đề xuất cho khách luôn nhé. Ai phản đối không?",
            learnerGoalVi: "Xin chen lời lịch sự và phản biện khéo rủi ro nếu gửi mà không duyệt.",
            suggestedEn: "Sorry to jump in—I see where you're coming from on saving time, though skipping the review could leave pricing typos that hurt our credibility.",
            expectedKeywords: ["jump", "chime", "coming", "point", "though", "however", "review", "risk", "credibility", "quality"]
          },
          {
            partnerLineEn: "Fair point. What's a fast compromise so we stay on schedule, and who owns what?",
            partnerLineVi: "Ý hợp lý đấy. Thế phương án dung hòa nhanh để vẫn kịp lịch là gì, và ai làm phần nào?",
            learnerGoalVi: "Đề xuất giải pháp dung hòa và chốt action items ('on the same page').",
            suggestedEn: "Let's do a quick 15-minute review at 2 PM. Just to make sure we're on the same page, I'll check the pricing table and you can review the executive summary.",
            expectedKeywords: ["same page", "check", "review", "i'll", "action", "minutes", "aligned"]
          }
        ],
        expectedAnswer: "Sorry to jump in—I see where you're coming from, though skipping review is risky. Let's make sure we're on the same page on a quick 15-minute check.",
        requiredKeywordGroups: [["coming", "point", "though", "risk", "review"], ["same page", "check", "i'll", "aligned"]]
      },
      {
        id: "ex_l4_u2_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói 60 giây trình bày quan điểm về làm việc từ xa vs làm tại văn phòng như trong một cuộc họp công ty.",
        difficulty: 4,
        promptEn: "Speak for 60 seconds in a team meeting sharing your opinion on hybrid work vs full-time office: acknowledge the other side, give two reasons for your view, and propose a clear team rule.",
        promptVi: "Phát biểu 60 giây trong cuộc họp về làm việc kết hợp (hybrid) vs toàn thời gian ở văn phòng: thừa nhận mặt tích cực của ý kiến kia, nêu 2 lý do và đề xuất quy tắc cho nhóm.",
        suggestedStructureVi: [
          "1. Công nhận góc nhìn kia: I see where people are coming from on...",
          "2. Quan điểm & 2 lý do: However, from my perspective... First... On top of that...",
          "3. Chốt đề xuất: To keep everyone on the same page, I suggest..."
        ],
        targetDurationSec: 60,
        expectedAnswer: "I see where people are coming from on being in the office every day—it definitely helps quick collaboration. However, from my perspective, a hybrid setup works best. First, working from home two days a week saves commute time and boosts deep focus. On top of that, employees feel more trusted. To keep everyone on the same page, I suggest having Tuesday and Thursday as core in-office days.",
        requiredKeywordGroups: [["office", "remote", "hybrid"], ["first", "however", "though", "perspective"], ["suggest", "same page", "team", "days"]],
        scoringCriteriaVi: [
          "Có thừa nhận quan điểm đối lập",
          "Dùng ít nhất 2 từ nối mạch lạc",
          "Có đề xuất hành động cụ thể ở cuối"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l4_u2_1",
        categoryVi: "Dùng 'I am agree' hoặc 'According to me'",
        incorrectEn: "According to me, I am agree with your plan, but it very risky.",
        correctEn: "In my opinion, I agree with your plan, though it's quite risky.",
        naturalEn: "From my perspective, that makes sense, though it feels a bit risky.",
        explanationVi: "1) 'agree' là động từ nên không có 'am'; 2) không dùng 'According to me' cho ý kiến của chính mình (chỉ dùng 'According to [người khác/báo cáo]').",
        fixExercise: {
          id: "ex_l4_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa lỗi 'According to me' và 'I am agree' trong câu sau:",
          promptEn: "According to me, I am agree that we need more testing.",
          expectedAnswer: "In my opinion, I agree that we need more testing.",
          alternativeAnswers: ["From my perspective, I completely agree that we need more testing."],
          requiredKeywordGroups: [["opinion", "perspective", "view"], ["i agree", "completely agree"], ["testing"]],
          mechanicalVietlishExample: "According to me, I am agree that we need more testing.",
          explanationVi: "Đổi thành 'In my opinion / From my perspective' và 'I agree'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l4_u2_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn thành ngữ có nghĩa 'hiểu thống nhất với nhau':",
        promptEn: "Let's recap the deliverables so we're all _____.",
        options: ["on the same page", "in the same book", "at the same paper", "with the same idea"],
        expectedAnswer: "on the same page",
        explanationVi: "Cụm chuẩn là 'on the same page'."
      },
      {
        id: "ex_l4_u2_qr2",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn cách xin phát biểu lịch sự nhất khi cuộc họp đang sôi nổi:",
        promptEn: "You want to add an important point in a Zoom call:",
        options: [
          "Sorry to jump in—could I quickly add one point?",
          "Stop talking, my turn now.",
          "Listen to me please.",
          "I want to cut your speech."
        ],
        expectedAnswer: "Sorry to jump in—could I quickly add one point?",
        explanationVi: "Ngắn gọn, lịch sự và hiệu quả ngay lập tức."
      },
      {
        id: "ex_l4_u2_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu phản biện lịch sự:",
        orderingItems: ["I see", "where you're", "coming from,", "though I have", "one concern."],
        expectedAnswer: "I see where you're coming from, though I have one concern.",
        explanationVi: "Cấu trúc giảm nhẹ sự đối đầu khi bất đồng ý kiến."
      },
      {
        id: "ex_l4_u2_qr4",
        type: "SITUATION_RESPONSE",
        instructionVi: "Tiếp nối ý của đồng nghiệp (Tom) trong cuộc họp:",
        promptVi: "Tom vừa nói: 'We should interview five customers before designing.' — Bạn đồng tình và muốn bổ sung thêm ý thu thập bảng khảo sát.",
        expectedAnswer: "Building on what Tom said, we could also send out a quick survey to gather broader data.",
        alternativeAnswers: ["To echo Tom's point, sending a quick survey alongside the interviews would give us great data."],
        requiredKeywordGroups: [["building", "echo", "agree", "tom"], ["survey", "data", "also"]],
        explanationVi: "Dùng 'Building on what [Name] said...' tạo sự kết nối đồng đội rất tốt."
      }
    ],
    finalChallenge: {
      id: "fc_l4_u2",
      scenarioVi: "Trong cuộc họp nhóm, trưởng nhóm đề xuất làm việc cuối tuần này để kịp ra mắt tính năng mới, còn bạn thấy có cách ưu tiên thông minh hơn.",
      promptEn: "Jump in politely, acknowledge the urgency, respectfully disagree with weekend overtime, propose cutting low-priority scope instead, and confirm next action items.",
      promptVi: "Xin phép phát biểu, ghi nhận tính cấp bách, phản biện khéo việc tăng ca cuối tuần, đề xuất cắt bớt phần ít ưu tiên thay thế và chốt đầu việc.",
      targetDurationSec: 60,
      requiredCheckpointsVi: [
        "Xin phát biểu lịch sự (Sorry to jump in)",
        "Phản biện mềm (I see where you're coming from, though...)",
        "Đề xuất phương án thay thế hợp lý",
        "Chốt thống nhất (on the same page)"
      ],
      requiredKeywordGroups: [["jump", "chime", "point"], ["coming from", "understand", "though", "however"], ["scope", "priority", "cut", "focus", "instead"], ["same page", "action", "aligned"]],
      recommendedExpressions: [
        "Sorry to jump in...",
        "I see where you're coming from, though...",
        "Just to make sure we're on the same page..."
      ],
      sampleAnswerEn: "Sorry to jump in—could I add a quick thought before we lock this in? I completely see where you're coming from on hitting Friday's deadline, though asking the team to work all weekend might cause burnout and rushed mistakes. Instead, what if we ship the core workflow on Friday and move the extra analytics charts to next week? Just to make sure we're on the same page, I'll list the core tasks right after this call.",
      sampleAnswerVi: "Xin lỗi ngắt lời chút — mình góp một ý nhanh trước khi chốt nhé? Mình hoàn toàn hiểu góc nhìn của mọi người về việc kịp deadline thứ Sáu, nhưng làm cả cuối tuần có thể khiến team kiệt sức và dễ phát sinh lỗi do vội. Thay vào đó, mình ra mắt luồng chính vào thứ Sáu và dời biểu đồ phụ sang tuần sau thì sao? Để chắc chắn thống nhất, ngay sau cuộc gọi mình sẽ liệt kê các đầu việc cốt lõi.",
      selfCheckCriteriaVi: [
        "Không phản biện đối đầu hay nói 'I am agree'",
        "Có phương án thay thế mang tính xây dựng",
        "Chốt rõ trách nhiệm hành động"
      ]
    }
  }
];
