export const tier3ExpansionLessons = [
  // UPPER_INTERMEDIATE (751-850) — L5_U3_BUSINESS_PROCESS
  {
    id: "L5_U3_BUSINESS_PROCESS",
    topicId: "T_BUSINESS_PROCESS",
    pillarId: "PROFESSIONAL_COMMUNICATION",
    levelId: "UPPER_INTERMEDIATE",
    difficulty: 5,
    estimatedMinutes: 12,
    title: "Walking Stakeholders Through Business Processes & SLAs",
    subtitleVi: "Trình bày luồng quy trình nghiệp vụ, bàn giao và cam kết SLA mạch lạc",
    learningObjectivesVi: [
      "Giải thích trơn tru quy trình từ đầu tới cuối bằng các từ nối tuần tự ('From end to end...', 'Once X clears...', 'That triggers...')",
      "Làm rõ điểm bàn giao (handoff), thời hạn SLA và điều kiện leo thang xử lý (escalation)",
      "Dẫn dắt khách hàng hoặc phòng ban mới hiểu đúng trách nhiệm từng bên để tránh đùn đẩy"
    ],
    realLifeScenarioVi: "Bạn onboarding một đối tác mới hoặc giải thích quy trình phê duyệt PO / triển khai dự án và SLA xử lý sự cố cho khách hàng doanh nghiệp.",
    expectedSpeakingOutcomeVi: "Giải thích gãy gọn một quy trình 4 bước kèm SLA và điều kiện ngoại lệ trong 60 giây.",
    warmUp: {
      situationVi: "Một đối tác hoặc nhân sự mới vừa hỏi quy trình từ lúc chốt yêu cầu đến khi thanh toán / bàn giao chạy như thế nào.",
      openQuestionEn: "Could you walk me through how a typical request moves from intake to final sign-off, and what your SLA is?",
      openQuestionVi: "Bạn có thể hướng dẫn nhanh giúp mình luồng xử lý từ khi tiếp nhận yêu cầu tới lúc nghiệm thu cuối, và cam kết SLA là bao lâu?",
      sampleAnswerEn: "Sure! From end to end, it's a three-stage flow. First, the team submits a ticket with specs; once finance signs off within 24 hours, that triggers vendor onboarding and PO release within two business days.",
      sampleAnswerVi: "Chắc chắn rồi! Từ đầu tới cuối có ba chặng. Trước tiên đội gửi yêu cầu kèm thông số; khi tài chính duyệt trong 24 giờ, hệ thống kích hoạt mở hồ sơ nhà cung cấp và phát hành PO trong 2 ngày làm việc.",
      activationPromptsEn: [
        "From end to end, the process breaks down into...",
        "Once [step A] clears, that automatically triggers [step B].",
        "If anything falls outside our standard SLA, it escalates to..."
      ],
      miniDialogue: [
        { speaker: "Client", english: "What happens if we need an urgent change mid-sprint?", vietnamese: "Nếu bên tôi cần sửa gấp giữa chừng thì quy trình xử lý ra sao?" },
        { speaker: "Lead", english: "In that case, it bypasses the standard queue via a fast-track approval within four hours, provided the lead signs off.", vietnamese: "Trong trường hợp đó, yêu cầu đi qua luồng duyệt nhanh trong 4 giờ thay vì hàng chờ thường, miễn có chữ ký của trưởng nhóm." }
      ]
    },
    expressions: [
      {
        id: "exp_l5_u3_1",
        english: "From end to end, the approval cycle breaks down into three clear stages.",
        ipa: "/frʌm end tə end ði əˈpruːvəl ˈsaɪkəl breɪks daʊn ˈɪntə θriː klɪr ˈsteɪdʒɪz/",
        vietnamese: "Từ đầu đến cuối, chu trình phê duyệt chia thành ba giai đoạn rõ ràng.",
        contextVi: "Đặt khung tổng quan trước khi mô tả chi tiết từng bước giúp người nghe không bị lạc.",
        exampleEn: "From end to end, supplier onboarding breaks down into vetting, contract review, and ERP setup.",
        exampleVi: "Từ đầu tới cuối, quy trình tiếp nhận nhà cung cấp gồm thẩm định, rà hợp đồng và cài đặt ERP.",
        alternatives: [
          "To walk you through the flow at a high level, ...",
          "The end-to-end workflow consists of three gates."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'end to end' nối nhẹ thành /end tu wend/ tự nhiên."
      },
      {
        id: "exp_l5_u3_2",
        english: "Once compliance clears the paperwork, that triggers PO issuance within 24 hours.",
        ipa: "/wʌns kəmˈplaɪəns klɪrz ðə ˈpeɪpərwɜːrk ðæt ˈtrɪɡərz piː oʊ ˈɪʃuəns/",
        vietnamese: "Ngay khi bộ phận tuân thủ duyệt hồ sơ, hệ thống sẽ kích hoạt phát hành đơn đặt hàng trong 24 giờ.",
        contextVi: "Nối bước trước với bước sau bằng điều kiện kích hoạt ('Once... that triggers...').",
        exampleEn: "Once QA signs off on staging, that triggers our production release window.",
        exampleVi: "Khi QA ký duyệt bản staging, cửa sổ phát hành production sẽ được mở.",
        alternatives: [
          "As soon as step one wraps up, it hands off directly to...",
          "The moment finance signs off, purchasing releases the order."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'issuance' đọc /ˈɪʃuəns/, nhấn âm đầu IS-suance."
      },
      {
        id: "exp_l5_u3_3",
        english: "Our standard SLA is two business days, though urgent P1 cases escalate immediately.",
        ipa: "/ˈaʊər ˈstændərd es el eɪ ɪz tuː ˈbɪznəs deɪz/",
        vietnamese: "Cam kết SLA chuẩn là hai ngày làm việc, nhưng các ca khẩn cấp mức 1 sẽ được đẩy lên xử lý ngay.",
        contextVi: "Làm rõ ngưỡng chuẩn và ngoại lệ khẩn cấp để quản trị kỳ vọng khách hàng.",
        exampleEn: "Our SLA guarantees a first response within four hours and full resolution inside two business days.",
        exampleVi: "SLA của tụi mình cam kết phản hồi đầu tiên trong 4 giờ và xử lý dứt điểm trong 2 ngày làm việc.",
        alternatives: [
          "Under normal turnaround, expect 48 hours; anything mission-critical goes straight to escalation.",
          "Our baseline turnaround time is two working days."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Đọc rõ từng chữ viết tắt 'S-L-A' (/es el eɪ/)."
      },
      {
        id: "exp_l5_u3_4",
        english: "To avoid any handoff gaps, every ticket needs a single owner before moving forward.",
        ipa: "/tu əˈvɔɪd ˈeni ˈhændɔːf ɡæps/",
        vietnamese: "Để tránh đứt gãy lúc bàn giao, mỗi đầu việc cần một người chịu trách nhiệm chính trước khi chuyển bước.",
        contextVi: "Nhấn mạnh kỷ luật phối hợp giữa các phòng ban.",
        exampleEn: "To prevent handoff delays, procurement attaches the spec sheet before routing to legal.",
        exampleVi: "Để tránh trễ khi bàn giao, thu mua đính kèm bảng thông số trước khi chuyển sang pháp chế.",
        alternatives: [
          "Before handing off to operations, we run a quick completeness check.",
          "Clear ownership at each handoff keeps things from slipping through the cracks."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'slip through the cracks' = bị bỏ sót giữa các khâu."
      }
    ],
    vocabulary: [
      {
        id: "voc_l5_u3_1",
        phrase: "handoff",
        ipa: "/ˈhændɔːf/",
        meaningVi: "bước bàn giao giữa hai đội/hai công đoạn",
        exampleEn: "Most delays happen during the handoff between sales and implementation.",
        exampleVi: "Phần lớn độ trễ xảy ra ở khâu bàn giao giữa kinh doanh và triển khai.",
        collocations: ["smooth handoff", "handoff checklist", "cross-team handoff"],
        vietnameseMistakeVi: "Thay vì nói 'give the work to another department', dùng 'handoff' vừa ngắn vừa chuẩn nghiệp vụ."
      },
      {
        id: "voc_l5_u3_2",
        phrase: "sign-off",
        ipa: "/ˈsaɪn ɔːf/",
        meaningVi: "sự phê duyệt chính thức",
        exampleEn: "We can't ship the batch without final sign-off from quality control.",
        exampleVi: "Tụi mình không thể giao lô hàng nếu chưa có phê duyệt cuối từ kiểm soát chất lượng.",
        collocations: ["final sign-off", "get sign-off from", "sign off on"],
        vietnameseMistakeVi: "Danh từ viết 'sign-off'; động từ tách đi với 'on': 'sign off on the budget'."
      },
      {
        id: "voc_l5_u3_3",
        phrase: "turnaround time",
        ipa: "/ˈtɜːrnəraʊnd taɪm/",
        meaningVi: "thời gian hoàn tất một lượt xử lý",
        exampleEn: "What's your typical turnaround time for custom hardware quotes?",
        exampleVi: "Thời gian phản hồi báo giá phần cứng tùy chỉnh thông thường bên bạn là bao lâu?",
        collocations: ["quick turnaround", "standard turnaround time", "turnaround SLA"],
        vietnameseMistakeVi: "Hay bị viết nhầm thành 'turnover time' (turnover là doanh thu hoặc tỷ lệ nghỉ việc!)."
      },
      {
        id: "voc_l5_u3_4",
        phrase: "escalate",
        ipa: "/ˈeskəleɪt/",
        meaningVi: "đẩy lên cấp cao hơn để xử lý khẩn",
        exampleEn: "If a vendor misses two milestones, escalate it to the category manager immediately.",
        exampleVi: "Nếu nhà cung cấp trễ hai mốc liên tiếp, đẩy lên quản lý ngành hàng ngay.",
        collocations: ["escalate an issue", "escalation path", "escalate promptly"],
        vietnameseMistakeVi: "Nhấn âm đầu: ES-ca-late (/ˈeskəleɪt/)."
      }
    ],
    modelDialogue: {
      contextVi: "Châu (Procurement/Ops Lead) giải thích quy trình phê duyệt hợp đồng và SLA cho trưởng nhóm sản phẩm mới gia nhập.",
      characters: ["Alex", "Chau"],
      lines: [
        { speaker: "Alex", english: "Chau, we need a new cloud vendor next week. Could you walk me through the approval flow?", vietnamese: "Châu ơi, tuần tới tụi mình cần thêm một nhà cung cấp cloud mới. Bạn hướng dẫn nhanh luồng phê duyệt giúp mình được không?" },
        { speaker: "Chau", english: "Of course! From end to end, it breaks down into three stages: intake check, security & legal review, and PO release.", vietnamese: "Tất nhiên rồi! Từ đầu tới cuối chia làm 3 bước: kiểm tra đầu vào, rà soát bảo mật & pháp lý, và phát hành PO." },
        { speaker: "Alex", english: "Got it. What's the typical turnaround time?", vietnamese: "Hiểu rồi. Thời gian xử lý thông thường mất bao lâu?" },
        { speaker: "Chau", english: "Our standard SLA is three business days once you submit the vendor form with scope and budget. As soon as legal signs off, that triggers vendor setup within 24 hours.", vietnamese: "SLA chuẩn là 3 ngày làm việc kể từ lúc bạn nộp đủ biểu mẫu gồm phạm vi và ngân sách. Ngay khi pháp chế duyệt, bộ phận sẽ kích hoạt mã nhà cung cấp trong 24 giờ.", naturalTipVi: "Dùng 'once you submit...' gắn rõ điều kiện đầu vào vào cam kết SLA." },
        { speaker: "Alex", english: "What if security flags an issue or we hit a tight launch deadline?", vietnamese: "Nếu bên bảo mật cảnh báo vấn đề hoặc tụi mình vướng hạn ra mắt gấp thì sao?" },
        { speaker: "Chau", english: "Good question. To avoid handoff gaps, every ticket needs a clear technical owner. If launch risk is critical, ping me and we can escalate it onto the fast-track queue.", vietnamese: "Câu hỏi hay đấy. Để tránh hở khâu bàn giao, mỗi ticket cần một người phụ trách kỹ thuật rõ ràng. Nếu rủi ro ra mắt cao, nhắn mình để đẩy sang luồng duyệt gấp nhé." }
      ],
      importantExpressions: [
        "From end to end, it breaks down into three stages...",
        "Our standard SLA is three business days once you submit...",
        "As soon as legal signs off, that triggers..."
      ],
      naturalAlternatives: [
        "Processing time -> Turnaround time",
        "Send to boss -> Escalate onto the fast-track queue"
      ],
      naturalnessNotesVi: [
        "Cấu trúc 'Once + điều kiện, that triggers + kết quả trong X giờ' là vũ khí sắc bén nhất khi nói về SLA."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l5_u3_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe phần mô tả quy trình và chọn ý đúng với cam kết SLA được nhắc tới:",
        difficulty: 5,
        promptEn: "Nghe kỹ thông số SLA và điều kiện bàn giao:",
        audioTextEn: "Once engineering attaches the final spec sheet, our procurement SLA is 48 hours for PO approval, unless contract value exceeds 50K, which escalates to finance.",
        options: [
          "Standard PO approval takes 48 hours after specs are attached, but orders over 50K escalate to finance.",
          "All POs take 50 hours regardless of value.",
          "Engineering approves POs without procurement.",
          "Finance reviews every request before specs exist."
        ],
        expectedAnswer: "Standard PO approval takes 48 hours after specs are attached, but orders over 50K escalate to finance.",
        explanationVi: "Chú ý điều kiện kích hoạt (once specs are attached) và ngưỡng ngoại lệ (>50K -> escalate to finance)."
      },
      {
        id: "ex_l5_u3_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe và điền cụm danh từ chỉ thời gian xử lý một chu kỳ (2 từ):",
        difficulty: 5,
        promptEn: "Automating the intake form cut our average _____ _____ from five days to 36 hours.",
        audioTextEn: "Automating the intake form cut our average turnaround time from five days to 36 hours.",
        expectedAnswer: "turnaround time",
        alternativeAnswers: ["processing time"],
        explanationVi: "'turnaround time' là thuật ngữ chuẩn chỉ thời gian từ lúc nhận yêu cầu đến khi trả kết quả."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l5_u3_spk_a",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to, rõ nhấn vào từ chuyển ý và điều kiện kích hoạt.",
        difficulty: 5,
        promptEn: "Once legal signs off on the MSA, that automatically triggers vendor onboarding and billing setup within two business days.",
        promptVi: "Ngay khi pháp chế duyệt hợp đồng khung, hệ thống tự động kích hoạt tạo hồ sơ nhà cung cấp và thiết lập thanh toán trong hai ngày làm việc.",
        audioTextEn: "Once legal signs off on the MSA, that automatically triggers vendor onboarding and billing setup within two business days.",
        expectedAnswer: "Once legal signs off on the MSA, that automatically triggers vendor onboarding and billing setup within two business days.",
        explanationVi: "Ngắt nhịp nhẹ ngay sau 'MSA'."
      },
      {
        id: "ex_l5_u3_spk_b",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt đoạn giải thích quy trình & ngoại lệ sang tiếng Anh chuyên nghiệp.",
        difficulty: 5,
        promptVi: "Từ đầu đến cuối quy trình gồm ba bước. Thời gian xử lý chuẩn là 2 ngày làm việc, nhưng nếu có ca khẩn cấp sẽ được đẩy lên xử lý ngay.",
        expectedAnswer: "From end to end, the process breaks down into three stages. Our standard turnaround time is two business days, though urgent cases escalate immediately.",
        alternativeAnswers: [
          "The end-to-end flow has three steps. Standard SLA is two business days, while urgent tickets escalate right away."
        ],
        requiredKeywordGroups: [["end to end", "end-to-end", "three"], ["standard", "sla", "turnaround", "two"], ["escalate", "urgent", "immediately"]],
        mechanicalVietlishExample: "Start to finish process have three step. Normal time two day, urgent give manager now.",
        explanationVi: "Dùng 'breaks down into', 'turnaround time / SLA', và 'escalate'."
      },
      {
        id: "ex_l5_u3_spk_c",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai trình bày quy trình nghiệp vụ và SLA cho đối tác / quản lý dự án mới.",
        difficulty: 5,
        rolePlayRoleVi: "Trưởng bộ phận Vận hành / Thu mua",
        rolePlayPartnerVi: "David (Project Manager mới)",
        rolePlayObjectiveVi: "Giải thích đủ luồng 3 bước, điểm handoff cần lưu ý và ngưỡng escalation.",
        rolePlayTurns: [
          {
            partnerLineEn: "How does your team handle new software license requests from start to finish?",
            partnerLineVi: "Đội bạn xử lý yêu cầu mua bản quyền phần mềm mới từ đầu đến cuối thế nào?",
            learnerGoalVi: "Nêu khung 3 bước tổng quan và điều kiện kích hoạt.",
            suggestedEn: "From end to end, it breaks down into intake check, security sign-off, and PO release. Once security clears, that triggers purchasing within 24 hours.",
            expectedKeywords: ["end", "stage", "step", "sign", "trigger", "once", "sla"]
          },
          {
            partnerLineEn: "And what usually causes bottlenecks so we make sure our requests don't stall?",
            partnerLineVi: "Và điều gì hay gây nghẽn để tụi mình tránh khiến yêu cầu bị treo?",
            learnerGoalVi: "Chỉ ra lỗi thiếu owner/thông số ở khâu handoff và SLA ngoại lệ.",
            suggestedEn: "Good question—handoff delays happen if budget codes are missing. Include a single owner upfront, and our 48-hour SLA holds cleanly.",
            expectedKeywords: ["handoff", "owner", "sla", "escalate", "missing", "delay", "hours", "days"]
          }
        ],
        expectedAnswer: "From end to end it has three stages. Once security signs off, that triggers PO release. To avoid handoff gaps, assign a single owner.",
        requiredKeywordGroups: [["end", "sign", "trigger", "sla"], ["handoff", "owner", "escalate", "delay"]]
      },
      {
        id: "ex_l5_u3_spk_d",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Trình bày 60 giây hoàn chỉnh một quy trình nghiệp vụ tại nơi bạn làm việc kèm SLA và quy tắc ngoại lệ.",
        difficulty: 5,
        promptEn: "Walk a new stakeholder through one end-to-end business process you handle (procurement, sprint release, onboarding, or support): cover stages, handoff ownership, standard SLA, and escalation triggers.",
        promptVi: "Giải thích cho đối tác mới 1 quy trình nghiệp vụ bạn phụ trách trong 60 giây: các chặng, người phụ trách bàn giao, SLA chuẩn và khi nào cần escalate.",
        targetDurationSec: 60,
        expectedAnswer: "From end to end, our bug-to-release workflow breaks down into four clear stages: triage, implementation, QA sign-off, and rollout. When support logs an issue, the engineering lead assigns a single owner during morning triage so nothing slips through handoff gaps. Once engineering submits the fix, QA verifies it inside our standard 24-hour SLA, which triggers the scheduled evening release. If a critical outage affects checkout, it bypasses that cycle and escalates immediately to our on-call lead.",
        requiredKeywordGroups: [["end", "stage", "step", "flow"], ["handoff", "owner", "sign"], ["sla", "turnaround", "hour", "day"], ["escalate", "urgent", "critical"]],
        scoringCriteriaVi: [
          "Mở khung rõ ràng bằng 'From end to end'",
          "Nêu rõ điểm handoff và trách nhiệm sở hữu",
          "Đầy đủ SLA chuẩn + điều kiện escalate ngoại lệ"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l5_u3_1",
        categoryVi: "Nhầm 'turnover time' với 'turnaround time'",
        incorrectEn: "Our turnover time for approving contracts is three days.",
        correctEn: "Our turnaround time for approving contracts is three days.",
        naturalEn: "Our standard turnaround time on contract review is three business days.",
        explanationVi: "'turnover' là doanh thu hoặc tỷ lệ nhân viên nghỉ việc; thời gian xử lý quy trình phải là 'turnaround time' (TAT).",
        fixExercise: {
          id: "ex_l5_u3_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa lỗi dùng sai từ 'turnover' trong câu SLA sau:",
          promptEn: "What is your turnover time to issue a final quote?",
          expectedAnswer: "What is your standard turnaround time to issue a final quote?",
          alternativeAnswers: ["What's your turnaround time for issuing a final quote?"],
          requiredKeywordGroups: [["turnaround"], ["quote", "issue"]],
          mechanicalVietlishExample: "What is your turnover time to issue a final quote?",
          explanationVi: "Đổi 'turnover time' -> 'turnaround time'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l5_u3_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng nói về khâu chuyển giao công việc giữa hai đội:",
        promptEn: "Let's formalize the _____ between pre-sales and delivery so client requirements aren't lost.",
        options: ["handoff", "handout", "handicap", "handshake"],
        expectedAnswer: "handoff",
        explanationVi: "'handoff' là bước bàn giao từ đội này sang đội kia."
      },
      {
        id: "ex_l5_u3_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu nối điều kiện kích hoạt quy trình:",
        orderingItems: ["Once finance", "signs off,", "that triggers", "PO release", "within 24 hours."],
        expectedAnswer: "Once finance signs off, that triggers PO release within 24 hours.",
        explanationVi: "Cấu trúc 'Once + [điều kiện], that triggers + [kết quả] + within [SLA]'."
      },
      {
        id: "ex_l5_u3_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Cụm nào chuẩn nhất khi một ca nghiêm trọng vượt SLA cần đưa lên cấp trên?",
        promptEn: "When a Tier-1 outage crosses 30 minutes without root cause, we _____ it to the VP of Engineering.",
        options: ["escalate", "climb", "elevator", "uphold"],
        expectedAnswer: "escalate",
        explanationVi: "'escalate [issue] to [role]' = đẩy sự cố lên cấp cao hơn."
      }
    ],
    finalChallenge: {
      id: "fc_l5_u3",
      scenarioVi: "Bạn đang họp onboarding cho quản lý dự án từ văn phòng nước ngoài, cần nắm toàn bộ quy trình vận hành và SLA của đội bạn.",
      promptEn: "Walk them through your end-to-end process in 60 seconds: stages, triggers between steps, handoff safeguard, baseline SLA, and escalation path.",
      promptVi: "Thuyết trình 60 giây hoàn chỉnh luồng quy trình từ đầu tới cuối: các bước, điều kiện kích hoạt, bảo đảm bàn giao, SLA và đường đẩy sự cố khẩn.",
      targetDurationSec: 60,
      requiredCheckpointsVi: [
        "Tổng quan luồng đầu-cuối (From end to end / breaks down into...)",
        "Có mốc chuyển bước ('Once... that triggers...')",
        "Nêu rõ trách nhiệm handoff và sign-off",
        "Nêu SLA chuẩn + quy tắc escalate"
      ],
      requiredKeywordGroups: [["end", "stage", "break"], ["once", "trigger", "sign"], ["handoff", "owner"], ["sla", "turnaround", "escalate"]],
      recommendedExpressions: [
        "From end to end, it breaks down into...",
        "Once X signs off, that triggers...",
        "To avoid handoff gaps...",
        "Our standard SLA is..., though urgent cases escalate..."
      ],
      sampleAnswerEn: "From end to end, our supplier procurement flow breaks down into three clear stages: requisition intake, compliance review, and PO execution. Once a department manager submits verified specs, that enters our intake queue with a 48-hour SLA. To avoid handoff gaps, every request needs one named owner before legal and finance sign off. As soon as both teams approve, ERP triggers automated PO issuance within one business day, while emergency production blockers escalate directly for same-day approval.",
      sampleAnswerVi: "Từ đầu đến cuối, quy trình thu mua của tụi mình gồm ba chặng: tiếp nhận yêu cầu, rà soát tuân thủ và thực thi PO. Khi trưởng bộ phận gửi đủ thông số xác thực, yêu cầu vào hàng chờ với SLA 48 giờ. Để tránh đứt gãy bàn giao, mỗi đơn đều có một người chịu trách nhiệm trước khi pháp chế và tài chính ký duyệt. Ngay khi cả hai đội duyệt, ERP phát hành PO tự động trong một ngày làm việc, còn các ca nghẽn sản xuất khẩn sẽ được đẩy duyệt ngay trong ngày.",
      selfCheckCriteriaVi: [
        "Không nhầm 'turnover time' với 'turnaround time'",
        "Mạch nói logic, không nhảy cóc giai đoạn",
        "Đủ 60 giây với tốc độ tự tin ~125 WPM"
      ]
    }
  },

  // UPPER_INTERMEDIATE (751-850) — L5_U4_STRENGTHS_SKILLS
  {
    id: "L5_U4_STRENGTHS_SKILLS",
    topicId: "T_STRENGTHS_SKILLS",
    pillarId: "CAREER_DEVELOPMENT",
    levelId: "UPPER_INTERMEDIATE",
    difficulty: 5,
    estimatedMinutes: 12,
    title: "Articulating Technical Skills, Strengths & Growth Areas",
    subtitleVi: "Diễn đạt năng lực chuyên môn sắc bén và trả lời câu hỏi điểm mạnh/điểm yếu khôn khéo",
    learningObjectivesVi: [
      "Biến danh sách kỹ năng khô khan thành câu chuyện năng lực gắn với tác động thực tế ('Hands-on experience with...')",
      "Trả lời câu hỏi điểm mạnh không khoe khoang sáo rỗng ('My greatest strength' -> minh họa ngay bằng 1 kết quả thật)",
      "Xử lý câu hỏi điểm yếu ('What's your biggest weakness?') trung thực mà an toàn: chọn kỹ năng có thể cải thiện + nêu hành động đang làm"
    ],
    realLifeScenarioVi: "Phỏng vấn vị trí Senior/Lead hoặc buổi đánh giá năng lực định kỳ với sếp nước ngoài.",
    expectedSpeakingOutcomeVi: "Nêu bật 2 thế mạnh chuyên môn kèm minh chứng thật và trả lời trọn vẹn câu hỏi điểm yếu trong 60 giây.",
    warmUp: {
      situationVi: "Nhà tuyển dụng vừa xem CV và hỏi sâu về kỹ năng cốt lõi cũng như điểm bạn đang muốn cải thiện.",
      openQuestionEn: "What would you say is your strongest professional asset, and what's an area you're actively working to improve?",
      openQuestionVi: "Bạn đánh giá đâu là thế mạnh nghề nghiệp nổi bật nhất của mình, và đâu là khía cạnh bạn đang tích cực cải thiện?",
      sampleAnswerEn: "My core strength is translating messy cross-team requests into repeatable workflows. On the growth side, I used to spend too much time perfecting minor details before sharing drafts, so now I use a time-boxed checklist to ship early.",
      sampleAnswerVi: "Thế mạnh cốt lõi của mình là biến những yêu cầu lộn xộn giữa nhiều đội thành quy trình lặp lại được. Về điểm cần phát triển, trước đây mình hay mất nhiều thời gian trau chuốt tiểu tiết trước khi gửi bản nháp, nên giờ mình đặt giới hạn thời gian để chia sẻ sớm hơn.",
      activationPromptsEn: [
        "Where I add the most value is...",
        "I have hands-on experience in..., particularly when...",
        "One growth area I've been working on is..., so recently I started..."
      ],
      miniDialogue: [
        { speaker: "Interviewer", english: "How comfortable are you leading technical reviews with stakeholders?", vietnamese: "Bạn thấy tự tin tới mức nào khi dẫn dắt buổi rà soát kỹ thuật với các bên liên quan?" },
        { speaker: "Candidate", english: "Very comfortable—I've led bi-weekly vendor and architecture reviews for three years, keeping discussions tied to cost and delivery risk.", vietnamese: "Rất tự tin ạ — mình đã dẫn dắt các buổi rà soát hai tuần một lần suốt ba năm qua, luôn bám sát chi phí và rủi ro tiến độ." }
      ]
    },
    expressions: [
      {
        id: "exp_l5_u4_1",
        english: "Where I bring the most value is bridging technical execution and business priorities.",
        ipa: "/wer aɪ brɪŋ ðə moʊst ˈvæljuː ɪz ˈbrɪdʒɪŋ ˈteknɪkəl ˌeksɪˈkjuːʃən/",
        vietnamese: "Nơi mình tạo ra nhiều giá trị nhất là kết nối khâu thực thi kỹ thuật với ưu tiên kinh doanh.",
        contextVi: "Định vị thế mạnh ở tầm chuyên viên cấp cao thay vì chỉ liệt kê 'I am hard-working'.",
        exampleEn: "Where I bring the most value is spotting cost leaks in vendor quotes early.",
        exampleVi: "Điểm mình tạo giá trị rõ nhất là phát hiện sớm các khoản đội chi phí trong báo giá nhà cung cấp.",
        alternatives: [
          "My core strength lies in...",
          "Colleagues usually rely on me when..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'bridging' phát âm /ˈbrɪdʒɪŋ/, bật âm /dʒ/ gọn giữa hai nguyên âm."
      },
      {
        id: "exp_l5_u4_2",
        english: "I have extensive hands-on experience automating reporting pipelines and vendor audits.",
        ipa: "/aɪ hæv ɪkˈstensɪv hændz ɑːn ɪkˈspɪriəns/",
        vietnamese: "Mình có kinh nghiệm thực chiến sâu trong việc tự động hóa báo cáo và kiểm tra nhà cung cấp.",
        contextVi: "Từ khóa vàng 'hands-on experience' khẳng định bạn trực tiếp làm chứ không chỉ biết lý thuyết.",
        exampleEn: "I have hands-on experience negotiating annual SaaS renewals and cutting spend by 15%.",
        exampleVi: "Mình có kinh nghiệm thực chiến đàm phán gia hạn SaaS hằng năm và giảm được 15% chi phí.",
        alternatives: [
          "I've spent the past four years building...",
          "I'm well-versed in..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "Nối âm 'hands-on' (/hændz ɑːn/) nghe dứt khoát."
      },
      {
        id: "exp_l5_u4_3",
        english: "One area I've actively worked to improve is delegating sooner under tight deadlines.",
        ipa: "/wʌn ˈeriə aɪv ˈæktɪvli wɜːrkt tu ɪmˈpruːv ɪz ˈdelɪɡeɪtɪŋ ˈsuːnər/",
        vietnamese: "Một điểm mình đang chủ động cải thiện là giao việc sớm hơn khi lịch gấp.",
        contextVi: "Trả lời câu hỏi điểm yếu thật khôn khéo: nhận diện thật + tập trung vào hành vi đang sửa.",
        exampleEn: "Earlier in my career I hesitated to push back on unclear specs, so now I run a 10-minute alignment check first.",
        exampleVi: "Hồi mới đi làm mình hay ngại hỏi lại khi yêu cầu chưa rõ, nên giờ mình luôn kiểm tra thống nhất 10 phút đầu tiên.",
        alternatives: [
          "A skill I'm currently sharpening is...",
          "I noticed I tended to..., so I put a system in place to..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'delegating' nhấn âm đầu DEL-e-ga-ting (/ˈdelɪɡeɪtɪŋ/)."
      },
      {
        id: "exp_l5_u4_4",
        english: "Rather than guessing in silence, I focus on surfacing trade-offs early.",
        ipa: "/ˈræðər ðæn ˈɡesɪŋ ɪn ˈsaɪləns aɪ ˈfoʊkəs ɑːn ˈsɜːrfɪsɪŋ ˈtreɪd ɔːfs/",
        vietnamese: "Thay vì tự đoán trong im lặng, mình tập trung nêu sớm các đánh đổi cho cả nhóm cùng thấy.",
        contextVi: "Thể hiện tư duy trưởng thành và tinh thần làm việc chủ động.",
        exampleEn: "Rather than over-engineering a quick fix, I confirm scope with product first.",
        exampleVi: "Thay vì làm quá phức tạp một bản sửa nhanh, mình xác nhận phạm vi với team sản phẩm trước.",
        alternatives: [
          "Instead of waiting until review day, I...",
          "My habit is to flag blockers early rather than..."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'trade-offs' nhấn ở 'trade' và giữ /z/ nhẹ cuối 'offs'."
      }
    ],
    vocabulary: [
      {
        id: "voc_l5_u4_1",
        phrase: "hands-on experience",
        ipa: "/hændz ɑːn ɪkˈspɪriəns/",
        meaningVi: "kinh nghiệm thực chiến trực tiếp làm",
        exampleEn: "I bring five years of hands-on experience in backend performance tuning.",
        exampleVi: "Tôi có 5 năm kinh nghiệm thực chiến tối ưu hiệu năng backend.",
        collocations: ["hands-on experience with", "hands-on leader", "get hands-on"],
        vietnameseMistakeVi: "Đừng dịch thô 'I have real experience by my hand' — dùng 'hands-on experience'."
      },
      {
        id: "voc_l5_u4_2",
        phrase: "well-versed in",
        ipa: "/ˌwel ˈvɜːrst ɪn/",
        meaningVi: "am hiểu sâu / thành thạo về",
        exampleEn: "She's well-versed in international shipping compliance and Incoterms.",
        exampleVi: "Cô ấy rất thành thạo các quy định vận chuyển quốc tế và Incoterms.",
        collocations: ["well-versed in + domain/tool"],
        vietnameseMistakeVi: "Nhớ đi với giới từ 'in', không dùng 'about' hay 'for'."
      },
      {
        id: "voc_l5_u4_3",
        phrase: "time-box",
        ipa: "/ˈtaɪm bɑːks/",
        meaningVi: "đặt khung thời gian tối đa cho một việc",
        exampleEn: "To avoid perfectionism, I time-box initial research to two hours.",
        exampleVi: "Để tránh cầu toàn quá mức, mình giới hạn bước nghiên cứu ban đầu trong hai giờ.",
        collocations: ["time-box a task", "strict time-box"],
        vietnameseMistakeVi: "Khi nói sửa điểm yếu cầu toàn, cụm 'time-box my tasks' cực kỳ thuyết phục nhà tuyển dụng."
      },
      {
        id: "voc_l5_u4_4",
        phrase: "blind spot",
        ipa: "/ˈblaɪnd spɑːt/",
        meaningVi: "điểm mù / khía cạnh dễ bỏ sót",
        exampleEn: "Public speaking to large groups used to be a blind spot for me, so I joined weekly toastmasters.",
        exampleVi: "Nói trước đám đông lớn từng là điểm yếu mình hay né, nên mình đã tham gia luyện nói hằng tuần.",
        collocations: ["recognize a blind spot", "address a blind spot"],
        vietnameseMistakeVi: "Dùng 'growth area' hoặc 'blind spot I've addressed' nghe tích cực hơn 'my bad weakness'."
      }
    ],
    modelDialogue: {
      contextVi: "Buổi phỏng vấn vòng cuối cho vị trí Senior Specialist tại một công ty đa quốc gia.",
      characters: ["Hiring Mgr", "Phuong"],
      lines: [
        { speaker: "Hiring Mgr", english: "Your background looks solid, Phuong. Where do you think you add the most value compared to other candidates?", vietnamese: "Hồ sơ của Phương rất chắc đấy. Bạn thấy mình tạo ra nhiều giá trị nhất ở điểm nào so với các ứng viên khác?" },
        { speaker: "Phuong", english: "Where I bring the most value is turning vague requirements into clear execution plans. I have five years of hands-on experience auditing supplier SLAs and cutting repeat delays.", vietnamese: "Nơi em tạo giá trị rõ nhất là biến các yêu cầu còn mơ hồ thành kế hoạch thực thi cụ thể. Em có 5 năm kinh nghiệm thực chiến kiểm tra SLA nhà cung cấp và giảm lỗi trễ lặp lại." },
        { speaker: "Hiring Mgr", english: "That aligns well with our Q3 goals. What about an area you're still working to strengthen?", vietnamese: "Điểm đó rất khớp mục tiêu Q3 của tụi mình. Còn khía cạnh nào bạn vẫn đang cải thiện thêm không?" },
        { speaker: "Phuong", english: "One growth area I noticed last year was trying to solve every edge case myself before asking for input. To fix that, I started running quick 15-minute alignment checks early and delegating sub-tasks faster.", vietnamese: "Một điểm cần phát triển em nhận ra năm ngoái là hay cố tự xử lý mọi trường hợp lẻ trước khi hỏi ý kiến nhóm. Để khắc phục, em tập thói quen chốt nhanh 15 phút từ đầu và chia việc nhỏ sớm hơn.", naturalTipVi: "Tránh câu sáo rỗng 'I work too hard'; hãy nêu thói quen thật + giải pháp hệ thống đã áp dụng." },
        { speaker: "Hiring Mgr", english: "Good self-awareness! How do you stay sharp on new tools in your field?", vietnamese: "Tự nhận thức rất tốt! Bạn cập nhật công cụ mới trong ngành thế nào?" },
        { speaker: "Phuong", english: "Rather than passively reading articles, I time-box two hours every Friday to test one new workflow directly on real test data.", vietnamese: "Thay vì chỉ đọc bài viết thụ động, em dành cố định 2 tiếng mỗi thứ Sáu để thử trực tiếp một quy trình mới trên dữ liệu mẫu thật." }
      ],
      importantExpressions: [
        "Where I bring the most value is...",
        "I have five years of hands-on experience...",
        "One growth area I noticed was..., so I started..."
      ],
      naturalAlternatives: [
        "I am good at... -> Where I bring the most value is...",
        "My biggest weakness is perfectionism -> I noticed I spent too long polishing drafts, so I time-box..."
      ],
      naturalnessNotesVi: [
        "Công thức 3 phần cho câu Điểm yếu: Bối cảnh từng gặp -> Hậu quả nhỏ -> Biện pháp đang làm giúp nó không còn ảnh hưởng công việc."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l5_u4_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu hỏi phỏng vấn về điểm yếu và chọn câu trả lời có tính thuyết phục cao nhất.",
        difficulty: 5,
        promptEn: "Nghe câu hỏi và chọn phương án ứng xử chín chắn nhất:",
        audioTextEn: "Every candidate has areas they're still developing. Tell me about a weakness or growth area in your current role.",
        options: [
          "Earlier on I took too long perfecting slides before getting feedback, so now I share rough outlines at the 30% mark and time-box edits.",
          "Honestly I'm a perfectionist and I just work too hard for the company.",
          "I don't really have any weaknesses in my work.",
          "Sometimes I forget deadlines when I'm tired."
        ],
        expectedAnswer: "Earlier on I took too long perfecting slides before getting feedback, so now I share rough outlines at the 30% mark and time-box edits.",
        explanationVi: "Tránh hai thái cực dở tệ: nói 'không có điểm yếu' hoặc nói sáo rỗng 'quá chăm chỉ', và cũng tránh lộ lỗi nghiêm trọng không có biện pháp sửa (quên deadline)."
      },
      {
        id: "ex_l5_u4_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe và điền cụm tính từ ghép chỉ kinh nghiệm thực tế (2 từ có gạch nối):",
        difficulty: 5,
        promptEn: "I bring four years of _____ experience running cross-border vendor audits.",
        audioTextEn: "I bring four years of hands-on experience running cross-border vendor audits.",
        expectedAnswer: "hands-on",
        alternativeAnswers: ["hands on", "practical"],
        explanationVi: "'hands-on experience' khẳng định năng lực tự tay triển khai."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l5_u4_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Đọc đuổi nhấn đúng trọng âm để toát lên sự tự tin chuyên nghiệp.",
        difficulty: 5,
        promptEn: "Where I bring the most value is translating messy operational pain points into repeatable workflows.",
        promptVi: "Nơi mình tạo ra nhiều giá trị nhất là biến những điểm đau vận hành rối rắm thành quy trình lặp lại được.",
        audioTextEn: "Where I bring the most value is translating messy operational pain points into repeatable workflows.",
        expectedAnswer: "Where I bring the most value is translating messy operational pain points into repeatable workflows.",
        explanationVi: "Nhấn nhẹ ở 'most value' và 'repeatable workflows'."
      },
      {
        id: "ex_l5_u4_spk_b",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt câu trả lời điểm yếu sang tiếng Anh khéo léo.",
        difficulty: 5,
        promptVi: "Một điểm cần cải thiện trước đây của mình là hay ôm đồm tự làm hết khi deadline gấp. Giờ mình chia nhỏ việc và giao sớm hơn cho đồng đội.",
        expectedAnswer: "One growth area I noticed before was trying to handle everything myself under tight deadlines. Now I break tasks down and delegate earlier to teammates.",
        alternativeAnswers: [
          "An area I've worked to improve is delegating sooner when deadlines get tight instead of doing everything myself."
        ],
        requiredKeywordGroups: [["growth", "improve", "area"], ["myself", "tight", "deadline"], ["delegate", "delegating", "break", "teammates"]],
        mechanicalVietlishExample: "My weak point before is I do all myself when deadline near. Now I give work early.",
        explanationVi: "Dùng 'One growth area...' + 'under tight deadlines' + 'delegate earlier'."
      },
      {
        id: "ex_l5_u4_spk_c",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai ứng viên trả lời 2 câu hỏi liên tiếp về thế mạnh chuyên môn và điểm cần cải thiện.",
        difficulty: 5,
        rolePlayRoleVi: "Ứng viên Senior / Chuyên viên",
        rolePlayPartnerVi: "Hiring Manager",
        rolePlayObjectiveVi: "Trình bày thế mạnh gắn với số liệu/kết quả và nêu điểm yếu kèm hành động khắc phục cụ thể.",
        rolePlayTurns: [
          {
            partnerLineEn: "Tell me about one technical or domain skill where you're noticeably stronger than average.",
            partnerLineVi: "Hãy kể về một kỹ năng chuyên môn mà bạn tự tin mình vượt trội hơn mặt bằng chung.",
            learnerGoalVi: "Dùng 'Where I bring the most value...' + 'hands-on experience' kèm ví dụ thật.",
            suggestedEn: "Where I bring the most value is cost-and-risk analysis. With four years of hands-on experience in supplier audits, I cut recurring delivery misses by 20%.",
            expectedKeywords: ["value", "hands-on", "well-versed", "experience", "cut", "built", "improved"]
          },
          {
            partnerLineEn: "And what's one skill you're consciously working to sharpen over the next six months?",
            partnerLineVi: "Và đâu là một kỹ năng bạn đang chủ động rèn thêm trong sáu tháng tới?",
            learnerGoalVi: "Nêu growth area thật (VD thuyết trình cấp cao / delegate / nói súc tích hơn) + cách đang tập.",
            suggestedEn: "I'm actively sharpening concise executive storytelling—specifically keeping updates under two minutes before diving into technical details.",
            expectedKeywords: ["sharpen", "improve", "growth", "time-box", "started", "practice", "delegate"]
          }
        ],
        expectedAnswer: "Where I bring the most value is bridging technical work and business impact. One area I'm sharpening is delegating sooner.",
        requiredKeywordGroups: [["value", "hands-on", "experience", "strength"], ["sharpen", "improve", "growth", "started", "time-box"]]
      },
      {
        id: "ex_l5_u4_spk_d",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói 60 giây giới thiệu thế mạnh chuyên môn + kỹ năng thực chiến + 1 điểm đang phát triển.",
        difficulty: 5,
        promptEn: "Deliver a 60-second response covering your core professional strength with proof, one technical skill you're well-versed in, and one growth area you're actively improving.",
        promptVi: "Trả lời 60 giây gồm: Thế mạnh cốt lõi có dẫn chứng, 1 kỹ năng chuyên sâu bạn thành thạo và 1 điểm yếu bạn đang chủ động khắc phục.",
        targetDurationSec: 60,
        expectedAnswer: "Where I bring the most value is turning complex technical problems into clear decisions for non-technical teams. I'm well-versed in API architecture and have five years of hands-on experience scaling payment integrations that cut checkout errors by 30%. As for a growth area, I used to hesitate before delegating critical modules under tight deadlines. Over the past year, I've addressed that by setting clearer handoff checklists and time-boxing my own reviews so the whole team ships faster.",
        requiredKeywordGroups: [["value", "strength", "well-versed", "hands-on"], ["experience", "cut", "built", "led", "%"], ["growth", "area", "improve", "time-box", "delegate", "started"]],
        scoringCriteriaVi: [
          "Nêu thế mạnh cụ thể, có dẫn chứng tác động",
          "Dùng chuẩn cụm 'hands-on experience' / 'well-versed in'",
          "Điểm yếu trung thực nhưng có giải pháp hành động rõ ràng"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l5_u4_1",
        categoryVi: "Liệt kê tính từ chung chung và trả lời điểm yếu sáo rỗng",
        incorrectEn: "My strength is I am very hard-working and friendly. My weakness is I work too hard.",
        correctEn: "My strength is process automation that reduced manual errors by 25%. A growth area I'm working on is delegating earlier.",
        naturalEn: "Where I bring the most value is streamlining manual workflows—I cut weekly reporting time by 25%. One area I'm sharpening is delegating sooner under tight timelines.",
        explanationVi: "Nhà tuyển dụng nghe 100 người đều nói 'hard-working' và 'I work too hard'. Hãy thay bằng kỹ năng có dẫn chứng kết quả + một hành vi thực tế bạn đang tối ưu.",
        fixExercise: {
          id: "ex_l5_u4_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Nâng cấp câu trả lời chung chung sau thành câu trả lời có dẫn chứng chuyên môn:",
          promptEn: "I am well-versed about Excel and my weakness is I am too perfectionist.",
          expectedAnswer: "I'm well-versed in financial modeling in Excel, and one growth area I've addressed by time-boxing is polishing minor formatting too long.",
          alternativeAnswers: ["I'm well-versed in Excel modeling, and to counter perfectionism, I now time-box drafts before sharing."],
          requiredKeywordGroups: [["well-versed in", "hands-on"], ["growth", "time-box", "area", "share", "started"]],
          mechanicalVietlishExample: "I am well-versed about Excel and my weakness is I am too perfectionist.",
          explanationVi: "Sửa 'well-versed about' thành 'well-versed in' và biến 'perfectionist' thành hành động time-box cụ thể."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l5_u4_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn giới từ đúng đi với 'well-versed':",
        promptEn: "Our lead buyer is well-versed _____ Asian electronics supply chains.",
        options: ["in", "about", "for", "at"],
        expectedAnswer: "in",
        explanationVi: "Cấu trúc cố định: be well-versed in + danh từ/V-ing."
      },
      {
        id: "ex_l5_u4_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu mở đầu nêu thế mạnh ấn tượng:",
        orderingItems: ["Where I bring", "the most value", "is bridging", "technical teams", "and clients."],
        expectedAnswer: "Where I bring the most value is bridging technical teams and clients.",
        explanationVi: "Cấu trúc nhấn mạnh 'Where I bring the most value is...'."
      },
      {
        id: "ex_l5_u4_qr3",
        type: "SITUATION_RESPONSE",
        instructionVi: "Ứng xử khi bị hỏi về một công cụ mới bạn chưa dùng nhiều ở công ty cũ:",
        promptVi: "Nhà tuyển dụng hỏi bạn có kinh nghiệm với công cụ X chưa (bạn mới tự học chứ chưa làm dự án lớn).",
        expectedAnswer: "While I haven't deployed X at enterprise scale yet, I have hands-on experience with similar tools and built a working pilot in a week—so ramping up won't take long.",
        alternativeAnswers: ["I haven't used X in production yet, though I'm well-versed in Y and already started a hands-on lab with X."],
        requiredKeywordGroups: [["haven't", "yet", "while"], ["hands-on", "similar", "well-versed", "fast", "ramp"]],
        explanationVi: "Trung thực chưa dùng ở quy mô lớn + liên hệ kỹ năng tương đồng + chứng minh tốc độ học nhanh."
      }
    ],
    finalChallenge: {
      id: "fc_l5_u4",
      scenarioVi: "Bạn đang trong buổi phỏng vấn hoặc annual performance review bằng tiếng Anh với quản lý cấp cao nước ngoài.",
      promptEn: "Present your core strengths with measurable proof, highlight a domain you're well-versed in, and frame one genuine growth area plus how you're actively fixing it (60s).",
      promptVi: "Nói 60 giây trình bày thế mạnh cốt lõi kèm dẫn chứng số liệu, lĩnh vực bạn thành thạo và một điểm cần phát triển kèm hành động khắc phục thực tế.",
      targetDurationSec: 60,
      requiredCheckpointsVi: [
        "Định vị giá trị cốt lõi (Where I bring the most value is...)",
        "Kinh nghiệm thực chiến (hands-on experience / well-versed in) + kết quả",
        "Điểm yếu/cần cải thiện chân thành kèm hệ thống khắc phục (time-box / checklist / delegate)"
      ],
      requiredKeywordGroups: [["value", "strength", "well-versed", "hands-on"], ["%", "cut", "saved", "improved", "built", "led"], ["growth", "area", "improve", "started", "time-box", "delegate"]],
      recommendedExpressions: [
        "Where I bring the most value is...",
        "I bring [X] years of hands-on experience in...",
        "One growth area I've addressed is..., so I started..."
      ],
      sampleAnswerEn: "Where I bring the most value is combining analytical rigor with fast cross-team alignment. I'm well-versed in supplier cost modeling and bring four years of hands-on experience negotiating logistics contracts—last year I restructured three regional routes and cut landed costs by 14%. As for a growth area, I used to hold onto detailed analysis too long before looping in stakeholders. To fix that, I now time-box initial exploration to one day and share a quick one-page summary early so decisions move twice as fast.",
      sampleAnswerVi: "Nơi mình tạo ra giá trị lớn nhất là kết hợp phân tích chặt chẽ với khả năng điều phối nhanh giữa các nhóm. Mình thành thạo mô hình hóa chi phí nhà cung cấp và có 4 năm kinh nghiệm thực chiến đàm phán hợp đồng logistics — năm ngoái mình tái cấu trúc 3 tuyến khu vực giúp giảm 14% chi phí về kho. Về điểm cần phát triển, trước đây mình hay giữ bản phân tích chi tiết quá lâu mới gửi các bên. Để khắc phục, giờ mình giới hạn bước phân tích đầu trong một ngày và gửi tóm tắt một trang sớm để cả nhóm chốt nhanh gấp đôi.",
      selfCheckCriteriaVi: [
        "Tuyệt đối không trả lời sáo rỗng 'work too hard'",
        "Dùng đúng 'well-versed in' và 'hands-on experience'",
        "Giọng tự tin, khiêm tốn nhưng sắc sảo"
      ]
    }
  },

  // ADVANCED (851-920) — L6_U3_DECISION_CONFLICT
  {
    id: "L6_U3_DECISION_CONFLICT",
    topicId: "T_DECISION_CONFLICT",
    pillarId: "PROFESSIONAL_COMMUNICATION",
    levelId: "ADVANCED",
    difficulty: 6,
    estimatedMinutes: 12,
    title: "Cross-Team Decision Making & Conflict Resolution",
    subtitleVi: "Dung hòa mâu thuẫn giữa các phòng ban và dẫn dắt chốt quyết định đồng thuận",
    learningObjectivesVi: [
      "Tách con người khỏi vấn đề khi bất đồng gay gắt giữa các phòng ban ('We're both optimizing for the same launch, just weighting risks differently')",
      "Sử dụng khung 'Common ground -> Trade-off comparison -> Disagree and commit'",
      "Chủ động khép lại tranh luận dài dòng bằng câu chốt hành động rõ người chịu trách nhiệm"
    ],
    realLifeScenarioVi: "Hai phòng ban (ví dụ Engineering vs. Sales, hoặc Procurement vs. Production) tranh cãi gay gắt về tốc độ ra hàng hay tiêu chuẩn kiểm định; bạn đóng vai điều phối chốt phương án.",
    expectedSpeakingOutcomeVi: "Hạ nhiệt căng thẳng trong cuộc họp, tóm tắt hai luồng quan điểm công bằng và đề xuất quyết định trung dung kèm bước tiếp theo trong 75 giây.",
    warmUp: {
      situationVi: "Trong cuộc họp liên phòng ban, Kinh doanh đòi giao gấp thứ Sáu nhưng Vận hành/Kỹ thuật phản đối vì chưa đủ kiểm thử an toàn.",
      openQuestionEn: "Sales wants to ship on Friday to win the deal, while Ops insists we wait a week. Both teams are pushing back hard—how do you step in?",
      openQuestionVi: "Kinh doanh muốn giao gấp thứ Sáu để chốt hợp đồng, còn Vận hành nhất quyết đòi hoãn một tuần. Hai bên đang căng thẳng — bạn điều phối thế nào?",
      sampleAnswerEn: "Let's pause and zoom out—both sides want a happy client without post-launch fires. Instead of all-or-nothing, what if we deliver core items Friday for onboarding and ship the secondary batch next Wednesday with full QA?",
      sampleAnswerVi: "Mọi người dừng lại nhìn tổng thể chút nhé — cả hai bên đều muốn khách hài lòng mà không phát sinh sự cố sau khi giao. Thay vì chọn tất cả hoặc hoãn hết, hay là thứ Sáu giao phần lõi để khách dùng trước và thứ Tư tuần sau giao phần phụ kèm QA đầy đủ?",
      activationPromptsEn: [
        "Let's step back—we're actually aligned on the end goal, just weighing two different risks.",
        "To bridge both concerns, what if we test a middle-ground option?",
        "Let's make the call now and review the data in two weeks."
      ],
      miniDialogue: [
        { speaker: "Sales Lead", english: "If we miss Friday, procurement at the client side might freeze the budget!", vietnamese: "Nếu lỡ thứ Sáu, bên thu mua của khách có thể đóng băng ngân sách mất!" },
        { speaker: "Facilitator", english: "That urgency makes total sense, and Ops's reliability concern is equally valid. Here's how we protect both...", vietnamese: "Sự cấp bách đó hoàn toàn hợp lý, và lo ngại độ ổn định của Vận hành cũng xác đáng không kém. Đây là cách tụi mình bảo vệ cả hai..." }
      ]
    },
    expressions: [
      {
        id: "exp_l6_u3_1",
        english: "Let's step back for a second—we share the same end goal, we're just weighing different risks.",
        ipa: "/lets step bæk fɔːr ə ˈsekənd wi ʃer ðə seɪm end ɡoʊl/",
        vietnamese: "Tụi mình lùi lại một nhịp nhé — chúng ta có chung mục tiêu cuối cùng, chỉ đang cân nhắc các rủi ro khác nhau thôi.",
        contextVi: "Câu hạ nhiệt kinh điển giúp hai phe đang tranh cãi nhìn thấy điểm chung tức thì.",
        exampleEn: "Before debating details, let's remember we all want zero customer churn—we're just balancing speed versus stability.",
        exampleVi: "Trước khi tranh chi tiết, nhớ rằng ai cũng muốn giữ khách — tụi mình chỉ đang cân bằng tốc độ và độ ổn định.",
        alternatives: [
          "To find common ground first, both teams want...",
          "Let's reframe this around the client outcome rather than team preferences."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'weighing' (/ˈweɪɪŋ/) mang nghĩa cân nhắc, gh câm."
      },
      {
        id: "exp_l6_u3_2",
        english: "Both arguments carry weight. Let's lay out the trade-offs side by side before deciding.",
        ipa: "/boʊθ ˈɑːrɡjumənts ˈkæri weɪt lets leɪ aʊt ðə ˈtreɪd ɔːfs/",
        vietnamese: "Cả hai lập luận đều có trọng lượng. Hãy đặt các đánh đổi cạnh nhau trước khi quyết định.",
        contextVi: "Chuyển cuộc cãi vã cảm tính sang so sánh chi phí - lợi ích khách quan.",
        exampleEn: "Engineering's latency risk and Marketing's launch window both carry weight—let's compare the two paths objectively.",
        exampleVi: "Rủi ro độ trễ của Kỹ thuật và khung thời gian ra mắt của Marketing đều đáng cân nhắc — hãy so hai phương án khách quan.",
        alternatives: [
          "There's merit on both sides; let's look at the reversible vs. irreversible risks.",
          "Rather than choosing sides, let's weigh the downside of each option."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'carry weight' = có sức nặng / có lý."
      },
      {
        id: "exp_l6_u3_3",
        english: "To bridge both priorities, I recommend a two-phase compromise with clear guardrails.",
        ipa: "/tə brɪdʒ boʊθ praɪˈɔːrətiz aɪ ˌrekəˈmend ə tuː feɪz ˈkɑːmprəmaɪz/",
        vietnamese: "Để dung hòa cả hai ưu tiên, mình đề xuất phương án chia hai pha kèm rào chắn an toàn rõ ràng.",
        contextVi: "Đưa giải pháp trung dung thiết thực thay vì thắng-thua.",
        exampleEn: "With clear rollback guardrails in place, Ops stays protected while Sales hits Friday's demo.",
        exampleVi: "Khi có sẵn phương án rollback bảo vệ, Vận hành an tâm mà Kinh doanh vẫn kịp demo thứ Sáu.",
        alternatives: [
          "A middle path that addresses both teams is...",
          "We can mitigate Ops's risk without stalling the deal by..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'guardrails' (/ˈɡɑːrdreɪlz/) = rào chắn / giới hạn an toàn."
      },
      {
        id: "exp_l6_u3_4",
        english: "Even if it's not everyone's first choice, can we disagree and commit to testing this for two weeks?",
        ipa: "/ˈiːvən ɪf ɪts nɑːt ˈevriwʌnz fɜːrst tʃɔɪs kæn wi ˌdɪsəˈɡriː ænd kəˈmɪt/",
        vietnamese: "Dù chưa phải lựa chọn số một của tất cả mọi người, tụi mình có thể giữ quan điểm khác biệt nhưng cùng cam kết chạy thử hai tuần không?",
        contextVi: "Chốt quyết định chuẩn văn hóa doanh nghiệp hiện đại để không họp vòng vo mãi không xong.",
        exampleEn: "Let's make the call, disagree and commit for this sprint, and revisit the metrics on the 15th.",
        exampleVi: "Chốt phương án nhé, cùng cam kết chạy thử sprint này rồi ngày 15 nhìn số liệu đánh giá lại.",
        alternatives: [
          "Are we aligned enough to move forward and revisit with real data?",
          "Let's lock this decision in as a reversible experiment."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'disagree and commit' nhấn vào cuối hai động từ chính."
      }
    ],
    vocabulary: [
      {
        id: "voc_l6_u3_1",
        phrase: "common ground",
        ipa: "/ˈkɑːmən ɡraʊnd/",
        meaningVi: "điểm chung giữa các bên bất đồng",
        exampleEn: "Once we found common ground on quality standards, the price negotiation went smoothly.",
        exampleVi: "Khi tìm được điểm chung về chuẩn chất lượng, phần đàm phán giá trôi chảy ngay.",
        collocations: ["find common ground", "build on common ground"],
        vietnameseMistakeVi: "'ground' trong thành ngữ này là danh từ không đếm được (không dùng 'grounds')."
      },
      {
        id: "voc_l6_u3_2",
        phrase: "guardrail",
        ipa: "/ˈɡɑːrdreɪl/",
        meaningVi: "ngưỡng bảo vệ / biện pháp ngăn rủi ro vượt tầm kiểm soát",
        exampleEn: "Let's ship faster with clear guardrails: a 5% rollout cap and instant rollback.",
        exampleVi: "Hãy ra mắt nhanh hơn kèm rào chắn rõ: giới hạn 5% người dùng và rollback tức thì.",
        collocations: ["put guardrails in place", "clear guardrails", "safety guardrails"],
        vietnameseMistakeVi: "Từ rất hay dùng trong ra quyết định công nghệ và tài chính hiện đại."
      },
      {
        id: "voc_l6_u3_3",
        phrase: "reversible decision",
        ipa: "/rɪˈvɜːrsəbəl dɪˈsɪʒən/",
        meaningVi: "quyết định có thể đảo ngược / điều chỉnh lại nếu sai",
        exampleEn: "This UI change is a reversible two-way door decision, so we shouldn't over-debate it for weeks.",
        exampleVi: "Thay đổi giao diện này là quyết định có thể hoàn tác được, đừng họp kéo dài hàng tuần.",
        collocations: ["two-way door decision", "reversible choice", "irreversible commitment"],
        vietnameseMistakeVi: "Phân biệt 'reversible' (đảo ngược được) giúp thúc đẩy tốc độ ra quyết định."
      },
      {
        id: "voc_l6_u3_4",
        phrase: "impasse",
        ipa: "/ˈɪmpæs/",
        meaningVi: "thế bế tắc không bên nào chịu nhượng bộ",
        exampleEn: "To break the impasse between procurement and legal, we brought in real vendor benchmarks.",
        exampleVi: "Để phá thế bế tắc giữa thu mua và pháp chế, tụi mình đưa số liệu đối chuẩn nhà cung cấp thật vào.",
        collocations: ["break the impasse", "reach an impasse", "resolve an impasse"],
        vietnameseMistakeVi: "Đọc /ˈɪmpæs/, âm cuối /s/ như 'pass'."
      }
    ],
    modelDialogue: {
      contextVi: "Cuộc họp điều phối giữa Trưởng nhóm Kỹ thuật (Linh) và Trưởng phòng Thu mua/Kinh doanh (Marcus) do Minh chủ trì.",
      characters: ["Marcus", "Minh"],
      lines: [
        { speaker: "Marcus", english: "Look, if we don't sign off on this new vendor by Friday, our Q4 cost-saving target is dead in the water.", vietnamese: "Nghe này, nếu thứ Sáu không duyệt nhà cung cấp mới này thì mục tiêu giảm chi phí Q4 coi như phá sản." },
        { speaker: "Minh", english: "Let's step back for a second—we all want to hit that Q4 savings goal, and Security just wants to make sure we don't expose customer data. Both concerns carry weight.", vietnamese: "Mọi người lùi lại một nhịp nhé — ai cũng muốn đạt mục tiêu tiết kiệm Q4, còn An ninh mạng chỉ muốn chắc chắn không lộ dữ liệu khách. Cả hai lo ngại đều rất xác đáng.", naturalTipVi: "Công nhận thẳng sự hợp lý của cả hai phía trước khi đề xuất giải pháp." },
        { speaker: "Marcus", english: "True, I get Security's point, I'm just worried legal review will drag out for another month.", vietnamese: "Đúng là mình hiểu ý bên An ninh, chỉ sợ rà soát pháp lý kéo dài thêm cả tháng nữa." },
        { speaker: "Minh", english: "Let's break the impasse with clear guardrails: what if we sign a limited 60-day pilot contract using only masked test data? That lets Marcus lock in pricing Friday while keeping production data isolated.", vietnamese: "Hãy phá thế bế tắc bằng rào chắn rõ ràng: nếu mình ký hợp đồng thử nghiệm 60 ngày chỉ dùng dữ liệu giả lập thì sao? Cách này giúp Marcus chốt được giá ngay thứ Sáu mà dữ liệu thật vẫn hoàn toàn tách biệt." },
        { speaker: "Marcus", english: "Oh, a limited pilot with masked data works for pricing! What if Security still wants a full audit later?", vietnamese: "Ồ, bản thử nghiệm dữ liệu ẩn vẫn chốt được giá đấy! Còn nếu sau này An ninh vẫn đòi kiểm tra toàn diện thì sao?" },
        { speaker: "Minh", english: "We'll make full security certification a condition before scaling past 60 days. Can we disagree on the timeline pressure and commit to this two-phase plan today?", vietnamese: "Mình đặt chứng nhận an ninh đầy đủ làm điều kiện tiên quyết trước khi mở rộng sau 60 ngày. Hôm nay cả nhóm cùng chốt cam kết phương án hai bước này nhé?" }
      ],
      importantExpressions: [
        "Let's step back—we share the same end goal, we're just weighing different risks.",
        "Both concerns carry weight.",
        "Can we disagree and commit to this two-phase plan?"
      ],
      naturalAlternatives: [
        "Stop arguing -> Let's step back and find common ground",
        "Let's vote -> Can we commit to a reversible pilot with guardrails?"
      ],
      naturalnessNotesVi: [
        "Không bao giờ đứng về một phe bằng cách chê phe kia; luôn tóm tắt lại mối bận tâm cốt lõi của mỗi bên."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l6_u3_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu nói điều phối xung đột và chọn đánh giá đúng nhất về chiến lược được dùng:",
        difficulty: 6,
        promptEn: "Nghe nhận định của người điều phối trong cuộc họp căng thẳng:",
        audioTextEn: "Engineering's concern over uptime and Marketing's urgency around Friday's campaign both carry weight. Let's make this a reversible two-way door by launching to 10% traffic with an instant rollback guardrail.",
        options: [
          "Validates both teams objectively and proposes a low-risk staged launch with rollback protection.",
          "Takes Engineering's side and cancels the Friday campaign completely.",
          "Ignores uptime risks and forces 100% immediate launch.",
          "Postpones the decision for two months without action."
        ],
        expectedAnswer: "Validates both teams objectively and proposes a low-risk staged launch with rollback protection.",
        explanationVi: "Ghi nhận cả hai phía + biến quyết định thành thử nghiệm có rào chắn rollback."
      },
      {
        id: "ex_l6_u3_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe và điền danh từ chỉ tình trạng bế tắc khi hai bên không nhượng bộ (1 từ):",
        difficulty: 6,
        promptEn: "Bringing real customer usage data to the table finally helped us break the _____.",
        audioTextEn: "Bringing real customer usage data to the table finally helped us break the impasse.",
        expectedAnswer: "impasse",
        alternativeAnswers: ["deadlock"],
        explanationVi: "'break the impasse' = phá vỡ thế bế tắc."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l6_u3_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Đọc đuổi với nhịp chậm, trầm ổn như một người điều phối cuộc họp chuyên nghiệp.",
        difficulty: 6,
        promptEn: "Let's step back for a second—we share the same end goal, we're just weighing two different risks.",
        promptVi: "Tụi mình lùi lại một nhịp nhé — chúng ta có chung mục tiêu cuối cùng, chỉ đang cân nhắc hai rủi ro khác nhau thôi.",
        audioTextEn: "Let's step back for a second—we share the same end goal, we're just weighing two different risks.",
        expectedAnswer: "Let's step back for a second—we share the same end goal, we're just weighing two different risks.",
        explanationVi: "Hạ cao độ giọng một chút để tạo cảm giác bình tĩnh, khách quan."
      },
      {
        id: "ex_l6_u3_spk_b",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai điều phối cuộc họp khi hai bộ phận đang bế tắc giữa tốc độ và chất lượng.",
        difficulty: 6,
        rolePlayRoleVi: "Người chủ trì cuộc họp (PM / Manager)",
        rolePlayPartnerVi: "Trưởng nhóm Kinh doanh (muốn chạy sớm) & QA Lead",
        rolePlayObjectiveVi: "Hạ nhiệt bằng common ground, đề xuất phương án chia pha có guardrail và chốt cam kết hành động.",
        rolePlayTurns: [
          {
            partnerLineEn: "Product wants to push this checkout update tonight, and QA refuses to sign off without another full regression cycle. We're at a complete impasse!",
            partnerLineVi: "Bên Sản phẩm muốn đẩy bản cập nhật thanh toán tối nay, còn QA kiên quyết không duyệt nếu chưa chạy lại toàn bộ kiểm thử. Đang bế tắc hoàn toàn rồi!",
            learnerGoalVi: "Ghi nhận cả hai phía và chuyển hướng sang giải pháp có rào chắn (guardrail / pilot / partial scope).",
            suggestedEn: "Both concerns carry weight—we need launch momentum without risking checkout reliability. To break the impasse, what if we ship tonight only with a 5% rollout guardrail and automated rollback triggers?",
            expectedKeywords: ["weight", "common ground", "step back", "guardrail", "impasse", "pilot", "rollback", "phase"]
          },
          {
            partnerLineEn: "QA can live with 5% if monitoring alerts go straight to the on-call engineer. Still, what if conversion drops?",
            partnerLineVi: "QA chấp nhận mức 5% nếu cảnh báo gửi thẳng tới kỹ sư trực. Nhưng lỡ tỷ lệ chốt đơn giảm thì sao?",
            learnerGoalVi: "Đưa tiêu chí hoàn tác rõ ràng và chốt tinh thần 'disagree and commit'.",
            suggestedEn: "If conversion dips even 1%, we roll back immediately—making this a completely reversible call. Can both teams align and commit to this 48-hour check?",
            expectedKeywords: ["reversible", "roll back", "rollback", "commit", "disagree", "metrics", "data", "align"]
          }
        ],
        expectedAnswer: "Both concerns carry weight. Let's put a 5% guardrail with instant rollback in place so it's reversible, and commit to reviewing the data in 48 hours.",
        requiredKeywordGroups: [["weight", "step back", "common", "guardrail"], ["reversible", "commit", "rollback", "data"]]
      },
      {
        id: "ex_l6_u3_spk_c",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Nói 75 giây dẫn dắt giải quyết xung đột giữa hai phòng ban và chốt quyết định.",
        difficulty: 6,
        promptEn: "Resolve a cross-team conflict in 75 seconds: find common ground between two competing priorities, compare trade-offs objectively, propose a guarded middle path, and secure 'disagree and commit' alignment.",
        promptVi: "Giải quyết một xung đột giữa hai đội trong 75 giây: tìm điểm chung, đặt các đánh đổi cạnh nhau, đề xuất giải pháp trung dung có rào chắn và chốt cam kết thực thi.",
        targetDurationSec: 75,
        expectedAnswer: "Let's pause and step back for a second—Procurement wants to consolidate onto one cheaper supplier this quarter, while Manufacturing worries single-sourcing puts our peak-season line at risk. Both arguments carry serious weight because we share the same end goal: reliable output at sustainable cost. Rather than hitting an impasse with an all-or-nothing choice, let's weigh the trade-offs and bridge both needs with clear guardrails. What if we shift 70% of non-critical volume to the new vendor now to lock in savings, while keeping our backup supplier warm on 30% allocation for Q4? That keeps supply risk reversible while delivering immediate margin relief. Even if it's a compromise for both teams, let's disagree and commit to this split for 90 days and review defect rates together.",
        requiredKeywordGroups: [["step back", "common ground", "same", "goal"], ["weight", "trade-off", "impasse"], ["guardrail", "compromise", "bridge", "reversible"], ["commit", "review", "days"]],
        scoringCriteriaVi: [
          "Trung lập, tôn trọng lập luận của cả hai phía",
          "Biến tranh cãi nhị phân thành giải pháp chia tỷ lệ / pha có guardrail",
          "Kết thúc bằng câu chốt hành động và mốc đánh giá lại"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l6_u3_1",
        categoryVi: "Phủ nhận cảm xúc/lý do của một phe khiến tranh luận leo thang",
        incorrectEn: "Sales is wrong and unrealistic. Only Ops is right, so we will wait one month.",
        correctEn: "While Sales's timeline is aggressive, waiting protects quality. Let's look for a phased option.",
        naturalEn: "Sales's urgency around Q4 revenue and Ops's quality concerns both carry weight—let's design a phased rollout with guardrails so neither side takes an uncalculated risk.",
        explanationVi: "Trong giao tiếp cấp quản lý, đừng phán xét 'Team X is wrong'. Công nhận rủi ro mỗi bên đang bảo vệ rồi tìm giải pháp chia pha.",
        fixExercise: {
          id: "ex_l6_u3_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Chuyển câu phán xét một chiều sau thành phát biểu điều phối trung lập:",
          promptEn: "Your idea is too risky and wrong, we have to reject everything.",
          expectedAnswer: "I see the upside your team is aiming for, though the downside risk is high—let's put clear guardrails around a smaller reversible pilot.",
          alternativeAnswers: ["That goal makes sense, though the full risk carries heavy downside; let's explore a phased middle path."],
          requiredKeywordGroups: [["understand", "see", "weight", "sense"], ["risk", "downside", "guardrail", "phased", "pilot"]],
          mechanicalVietlishExample: "Your idea is too risky and wrong, we have to reject everything.",
          explanationVi: "Thừa nhận mục tiêu hợp lý trước khi đề xuất rào chắn giảm rủi ro."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l6_u3_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng nói về rào chắn an toàn giúp thử nghiệm nhanh mà ít rủi ro:",
        promptEn: "Automated spend alerts act as an essential _____ before self-serve budgets go live.",
        options: ["guardrail", "impasse", "headline", "gap"],
        expectedAnswer: "guardrail",
        explanationVi: "'guardrail' = rào chắn bảo vệ an toàn."
      },
      {
        id: "ex_l6_u3_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu hạ nhiệt xung đột chuyên nghiệp:",
        orderingItems: ["We share", "the same", "end goal—", "we're just weighing", "different risks."],
        expectedAnswer: "We share the same end goal—we're just weighing different risks.",
        explanationVi: "Giúp hai bên nhận ra cùng chung mục tiêu, chỉ khác góc nhìn rủi ro."
      },
      {
        id: "ex_l6_u3_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Cụm 'disagree and commit' mang ý nghĩa gì trong họp ra quyết định?",
        promptEn: "What does 'Can we disagree and commit to this 30-day trial?' ask the team to do?",
        options: [
          "Respect differing opinions while uniting to execute the chosen trial seriously",
          "Continue arguing until everyone 100% agrees",
          "Cancel the project because someone disagreed",
          "Hide disagreement and avoid measuring results"
        ],
        expectedAnswer: "Respect differing opinions while uniting to execute the chosen trial seriously",
        explanationVi: "Giữ quyền bảo lưu ý kiến cá nhân nhưng đồng lòng thực thi hết mình rồi đánh giá bằng số liệu."
      }
    ],
    finalChallenge: {
      id: "fc_l6_u3",
      scenarioVi: "Bạn chủ trì một cuộc họp căng thẳng giữa bộ phận Kinh doanh (đòi giữ giá thấp/giao nhanh) và Vận hành/Kỹ thuật (đòi giữ biên lợi nhuận/kiểm thử kỹ).",
      promptEn: "Lead a 75-second conflict-resolution closing: frame common ground, validate both risks, lay out trade-offs, propose a guarded reversible compromise, and ask everyone to disagree and commit.",
      promptVi: "Nói 75 giây chốt điều phối xung đột liên phòng ban: tìm điểm chung, công nhận rủi ro cả hai bên, so sánh đánh đổi, đề xuất giải pháp trung dung có guardrail và chốt cam kết hành động.",
      targetDurationSec: 75,
      requiredCheckpointsVi: [
        "Tìm điểm chung để hạ nhiệt ('We share the same end goal...')",
        "Công nhận sức nặng lập luận cả hai phía ('Both carry weight')",
        "Đề xuất giải pháp trung dung có guardrail & tính đảo ngược (reversible)",
        "Chốt cam kết thực thi kèm mốc rà soát số liệu"
      ],
      requiredKeywordGroups: [["step back", "common ground", "same", "goal"], ["weight", "trade-off", "impasse"], ["guardrail", "reversible", "phase", "middle", "pilot"], ["commit", "disagree", "review", "days", "weeks"]],
      recommendedExpressions: [
        "Let's step back—we share the same end goal...",
        "Both arguments carry weight.",
        "To bridge both priorities with clear guardrails...",
        "Let's disagree and commit for [X] weeks and review the metrics."
      ],
      sampleAnswerEn: "Let's pause and zoom out—Sales wants to close this enterprise deal before quarter-end, while Delivery wants to protect team capacity and service SLAs. Both arguments carry real weight because we share the same end goal: profitable, long-term client retention. Rather than staying at an impasse, let's weigh our trade-offs objectively and bridge both priorities with clear guardrails. I propose we greenlight Friday's commitment for Phase 1 core deliverables only, while locking Phase 2 custom add-ons into next month's schedule with dedicated buffer. Because Phase 1 stays strictly scoped, the delivery risk remains completely reversible. Even if everyone compromised slightly, let's disagree and commit to this rollout and review SLA metrics together in two weeks.",
      sampleAnswerVi: "Tụi mình dừng lại nhìn bức tranh lớn chút nhé — Kinh doanh muốn chốt hợp đồng lớn trước cuối quý, còn Triển khai muốn bảo vệ công suất đội ngũ và SLA dịch vụ. Cả hai lập luận đều có trọng lượng vì chúng ta chung mục tiêu cuối: giữ khách hàng dài hạn và có lợi nhuận. Thay vì kẹt trong thế bế tắc, hãy cân nhắc đánh đổi khách quan và dung hòa bằng rào chắn rõ ràng. Mình đề xuất bật đèn xanh giao phần lõi Giai đoạn 1 vào thứ Sáu, đồng thời chốt các hạng mục tùy biến Giai đoạn 2 sang lịch tháng sau có thời gian đệm. Vì phạm vi Giai đoạn 1 được khóa chặt nên rủi ro vận hành vẫn kiểm soát được. Dù mỗi bên đều nhượng bộ một chút, hãy cùng đồng thuận thực thi và rà soát chỉ số SLA sau hai tuần nữa.",
      selfCheckCriteriaVi: [
        "Giữ giọng trung lập, không thiên vị phe nào",
        "Nêu giải pháp dung hòa có điều kiện bảo vệ rõ ràng",
        "Nói trôi chảy 75 giây ở tốc độ ~135 WPM"
      ]
    }
  },

  // ADVANCED (851-920) — L6_U4_SALARY_CAREER
  {
    id: "L6_U4_SALARY_CAREER",
    topicId: "T_SALARY_CAREER",
    pillarId: "CAREER_DEVELOPMENT",
    levelId: "ADVANCED",
    difficulty: 6,
    estimatedMinutes: 12,
    title: "Salary Negotiation, Performance Reviews & Career Growth",
    subtitleVi: "Định giá đóng góp, thương lượng đãi ngộ và trao đổi lộ trình thăng tiến tự tin",
    learningObjectivesVi: [
      "Mở đầu thương lượng lương/tăng bậc dựa trên giá trị & chuẩn thị trường thay vì lý do cá nhân ('chi phí sinh hoạt tăng')",
      "Sử dụng câu né neo giá sớm ('I'm flexible on total compensation, though based on market range and scope...')",
      "Thương lượng gói đãi ngộ tổng thể (base + bonus + sign-on + review milestone) khi ngân sách lương cứng bị trần"
    ],
    realLifeScenarioVi: "Bạn nhận offer mới hoặc bước vào buổi đánh giá tăng lương / thăng cấp hằng năm với HR hoặc Giám đốc bộ phận.",
    expectedSpeakingOutcomeVi: "Trình bày lập luận định giá bản thân dựa trên kết quả và đề xuất mức đãi ngộ / lộ trình thăng tiến khéo léo trong 75 giây.",
    warmUp: {
      situationVi: "HR vừa gửi lời mời làm việc hoặc Quản lý mở buổi trao đổi tăng lương năm nay.",
      openQuestionEn: "We'd love to bring you on board at 38 million VND gross. How does that fit with your expectations?",
      openQuestionVi: "Tụi mình rất muốn mời bạn gia nhập ở mức 38 triệu gross. Mức này khớp với kỳ vọng của bạn chứ?",
      sampleAnswerEn: "Thank you—I'm genuinely excited about the team and the scope! Looking at the responsibilities and regional benchmarks for this role, I was targeting closer to 44 to 46 million. Is there room to revisit the base, or bridge the gap with a performance bonus?",
      sampleAnswerVi: "Cảm ơn bạn — mình thực sự hào hứng với đội ngũ và phạm vi công việc này! Xét trên trách nhiệm công việc và mặt bằng thị trường cho vị trí tương đương, mình đang kỳ vọng khoảng 44 đến 46 triệu. Bên mình có thể cân nhắc lại lương cơ bản, hoặc bù khoảng chênh bằng thưởng hiệu suất không?",
      activationPromptsEn: [
        "I'm genuinely excited about the role; looking at market benchmarks and my scope...",
        "Based on the measurable impact I delivered...",
        "If base salary is capped, could we look at total compensation options like...?"
      ],
      miniDialogue: [
        { speaker: "HR", english: "Our base band for this level tops out at 40 million right now.", vietnamese: "Khung lương cơ bản cho bậc này hiện tối đa ở mức 40 triệu." },
        { speaker: "Minh", english: "I appreciate you sharing that transparently. Could we pair 40 million base with a 6-month salary review milestone tied to clear KPIs?", vietnamese: "Cảm ơn bạn đã chia sẻ thẳng thắn. Vậy mình có thể đi kèm mức 40 triệu với mốc rà soát tăng lương sau 6 tháng gắn KPI rõ ràng được không?" }
      ]
    },
    expressions: [
      {
        id: "exp_l6_u4_1",
        english: "I'm genuinely excited about the role, and based on market benchmarks, I'm targeting a range of...",
        ipa: "/aɪm ˈdʒenjuɪnli ɪkˈsaɪtɪd əˈbaʊt ðə roʊl ænd beɪst ɑːn ˈmɑːrkɪt ˈbentʃmɑːrks/",
        vietnamese: "Mình thực sự hào hứng với vai trò này, và dựa trên mặt bằng thị trường, mình đang nhắm tới khung lương...",
        contextVi: "Luôn bày tỏ thiện chí làm việc trước khi đưa con số mong muốn dựa trên dữ liệu khách quan.",
        exampleEn: "I'm really excited to join. Based on the regional scope and market benchmarks, I'm targeting 45 to 48 million.",
        exampleVi: "Mình rất hào hứng gia nhập. Dựa trên phạm vi khu vực và chuẩn thị trường, mình hướng tới mức 45 đến 48 triệu.",
        alternatives: [
          "Given the scope of the role and my background, I was expecting closer to...",
          "Is there flexibility within the compensation band to move toward...?"
        ],
        register: "FORMAL",
        pronunciationTipVi: "'genuinely' (/ˈdʒenjuɪnli/) nghe chân thành; 'benchmarks' bật /ks/ cuối."
      },
      {
        id: "exp_l6_u4_2",
        english: "Over the past year, my contributions expanded well beyond my original scope.",
        ipa: "/ˈoʊvər ðə pæst jɪr maɪ ˌkɑːntrɪˈbjuːʃənz ɪkˈspændɪd wel biˈjɑːnd/",
        vietnamese: "Trong năm qua, đóng góp của mình đã mở rộng vượt xa phạm vi vai trò ban đầu.",
        contextVi: "Mở đầu buổi xin tăng lương / thăng chức nội bộ bằng giá trị tăng thêm thay vì kêu ca vất vả.",
        exampleEn: "Over the past year, my scope expanded to owning two key vendor contracts that saved 18%.",
        exampleVi: "Trong năm vừa rồi, phạm vi của em mở rộng sang phụ trách hai hợp đồng nhà cung cấp lớn giúp tiết kiệm 18%.",
        alternatives: [
          "I've consistently operated at the next level by...",
          "Looking at the measurable outcomes from the last two quarters, ..."
        ],
        register: "FORMAL",
        pronunciationTipVi: "'contributions' nhấn âm 3: con-tri-BU-tions."
      },
      {
        id: "exp_l6_u4_3",
        english: "If base salary is capped right now, could we explore a sign-on bonus or an early performance review?",
        ipa: "/ɪf beɪs ˈsæləri ɪz kæpt raɪt naʊ kʊd wi ɪkˈsplɔːr/",
        vietnamese: "Nếu lương cơ bản hiện đang chạm trần, tụi mình có thể cân nhắc thưởng gia nhập hoặc kỳ rà soát hiệu suất sớm hơn không?",
        contextVi: "Mở rộng bàn đàm phán sang 'tổng đãi ngộ' (total compensation) khi HR báo hết room lương cứng.",
        exampleEn: "Since the base band is fixed, would a 6-month milestone review be workable?",
        exampleVi: "Vì khung lương cứng đã cố định, mốc đánh giá lại sau 6 tháng có khả thi không?",
        alternatives: [
          "Are there other levers in the package, such as annual bonus or learning allowance?",
          "Could we tie a step-up to clear 90-day deliverables?"
        ],
        register: "FORMAL",
        pronunciationTipVi: "'salary is capped' (/kæpt/) = lương bị giới hạn trần."
      },
      {
        id: "exp_l6_u4_4",
        english: "What specific milestones would position me for a Senior promotion in the next cycle?",
        ipa: "/wʌt spəˈsɪfɪk ˈmaɪlstoʊnz wʊd pəˈzɪʃən mi fɔːr ə ˈsiːnjər prəˈmoʊʃən/",
        vietnamese: "Những cột mốc cụ thể nào sẽ giúp em đủ điều kiện lên bậc Senior ở kỳ đánh giá tiếp theo?",
        contextVi: "Chuyển cuộc trao đổi sự nghiệp thành lộ trình đo được rõ ràng thay vì lời hứa chung chung.",
        exampleEn: "I'd love to grow toward a Lead role—what gaps or milestones should I prioritize over the next six months?",
        exampleVi: "Em rất muốn tiến lên vai trò Lead — em nên ưu tiên lấp khoảng trống hay đạt cột mốc nào trong 6 tháng tới?",
        alternatives: [
          "How will readiness for the next band be evaluated?",
          "Can we map out a concrete 6-month growth plan?"
        ],
        register: "FORMAL",
        pronunciationTipVi: "'milestones' có /s/ ở cuối và nhấn âm đầu."
      }
    ],
    vocabulary: [
      {
        id: "voc_l6_u4_1",
        phrase: "total compensation",
        ipa: "/ˈtoʊtəl ˌkɑːmpənˈseɪʃən/",
        meaningVi: "tổng gói thu nhập & đãi ngộ (lương cứng, thưởng, cổ phiếu, phụ cấp)",
        exampleEn: "When evaluating an offer, look at total compensation rather than base salary alone.",
        exampleVi: "Khi cân nhắc offer, hãy nhìn tổng gói đãi ngộ thay vì chỉ nhìn lương cơ bản.",
        collocations: ["total compensation package", "compensation band", "equity and bonus"],
        vietnameseMistakeVi: "Thay vì nói 'salary money and bonus money', dùng 'total compensation'."
      },
      {
        id: "voc_l6_u4_2",
        phrase: "market benchmark",
        ipa: "/ˈmɑːrkɪt ˈbentʃmɑːrk/",
        meaningVi: "mặt bằng chuẩn thị trường",
        exampleEn: "Our adjustment request is aligned with current market benchmarks for Staff engineers.",
        exampleVi: "Đề xuất điều chỉnh của tụi mình bám sát mặt bằng thị trường hiện tại cho vị trí Staff engineer.",
        collocations: ["market benchmark", "industry benchmark", "competitive with the market"],
        vietnameseMistakeVi: "Dùng chuẩn thị trường làm căn cứ đàm phán luôn chuyên nghiệp hơn nêu chi phí cá nhân."
      },
      {
        id: "voc_l6_u4_3",
        phrase: "band / ceiling",
        ipa: "/bænd / ˈsiːlɪŋ/",
        meaningVi: "khung bậc lương / mức trần của bậc",
        exampleEn: "If I'm near the top of the current band, let's discuss criteria to move to the next level.",
        exampleVi: "Nếu mức hiện tại đã sát trần bậc này, hãy trao đổi tiêu chí lên bậc kế tiếp.",
        collocations: ["salary band", "top of the band", "hit a ceiling"],
        vietnameseMistakeVi: "'band' trong HR là khung bậc lương (pay band / salary band)."
      },
      {
        id: "voc_l6_u4_4",
        phrase: "sign-on bonus",
        ipa: "/ˈsaɪn ɑːn ˈboʊnəs/",
        meaningVi: "khoản thưởng ký hợp đồng gia nhập một lần",
        exampleEn: "They couldn't raise base pay, so they offered a sign-on bonus to bridge the gap.",
        exampleVi: "Họ không nâng lương cơ bản được nên đề nghị khoản thưởng gia nhập một lần để bù chênh lệch.",
        collocations: ["one-time sign-on bonus", "bridge the gap"],
        vietnameseMistakeVi: "Rất hiệu quả khi công ty bị cứng khung lương tháng."
      }
    ],
    modelDialogue: {
      contextVi: "Anh Khoa trao đổi đánh giá năm và đề xuất thăng cấp / điều chỉnh lương với Giám đốc bộ phận (Elena).",
      characters: ["Khoa", "Elena"],
      lines: [
        { speaker: "Elena", english: "Thanks for a strong year, Khoa. With Q4 wrapping up, let's talk about your compensation and career path for next year.", vietnamese: "Cảm ơn một năm làm việc tốt nhé Khoa. Cuối Q4 rồi, tụi mình bàn về thu nhập và lộ trình sự nghiệp năm tới của bạn nhé." },
        { speaker: "Khoa", english: "Thank you, Elena—I really enjoy growing with this team. Looking at the past year, my scope expanded well beyond individual tasks: I mentored two new hires and led our vendor consolidation, saving 180K annually.", vietnamese: "Cảm ơn chị Elena — em rất thích phát triển cùng team. Nhìn lại năm qua, phạm vi của em đã vượt xa đầu việc cá nhân: em kèm hai bạn mới và dẫn dắt gộp nhà cung cấp, tiết kiệm 180 nghìn mỗi năm." },
        { speaker: "Elena", english: "Those results definitely stood out. Did you have a specific adjustment in mind?", vietnamese: "Những kết quả đó rất nổi bật đấy. Em đang nghĩ tới mức điều chỉnh cụ thể nào chưa?" },
        { speaker: "Khoa", english: "Based on market benchmarks for a Lead role and the scope I'm already carrying, I was hoping to move toward a 15% adjustment and formal promotion to Lead.", vietnamese: "Dựa trên mặt bằng thị trường cho vai trò Lead và phạm vi công việc em đang gánh, em hy vọng được điều chỉnh khoảng 15% và chính thức lên bậc Lead.", naturalTipVi: "Gắn đề xuất tăng lương với phạm vi vai trò đang đảm nhận + chuẩn thị trường." },
        { speaker: "Elena", english: "Budget is tight this cycle, so 15% upfront might hit our band ceiling—I can realistically approve 10% now.", vietnamese: "Ngân sách đợt này hơi chặt nên tăng ngay 15% có thể chạm trần khung lương — thực tế chị duyệt được 10% ngay lúc này." },
        { speaker: "Khoa", english: "I appreciate your transparency, Elena. If 10% is the ceiling right now, could we map out specific 6-month milestones for the promotion and revisit total compensation at mid-year?", vietnamese: "Em trân trọng sự thẳng thắn của chị ạ. Nếu 10% là trần lúc này, tụi mình có thể chốt các cột mốc 6 tháng cụ thể cho việc thăng cấp và xem lại tổng đãi ngộ vào giữa năm không?" }
      ],
      importantExpressions: [
        "My scope expanded well beyond my original role...",
        "Based on market benchmarks and the scope I'm carrying...",
        "If that's the ceiling right now, could we map out 6-month milestones...?"
      ],
      naturalAlternatives: [
        "Living cost is expensive now -> Based on market benchmarks and expanded scope",
        "Give me 15% or I leave -> Could we bridge the gap with a mid-year review tied to clear milestones?"
      ],
      naturalnessNotesVi: [
        "Không bao giờ thương lượng kiểu tối hậu thư hoặc kể khổ chi tiêu cá nhân; luôn giữ thế đối tác cùng giải bài toán công bằng."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l6_u4_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe nhà tuyển dụng hỏi kỳ vọng lương vòng 1 và chọn chiến lược trả lời khôn khéo nhất:",
        difficulty: 6,
        promptEn: "Nghe câu hỏi HR và chọn phản hồi chuẩn đàm phán:",
        audioTextEn: "Before we schedule the final panel, what are your current salary expectations?",
        options: [
          "I'm open to discussing total compensation once I understand the full scope, though for similar Senior roles my benchmark range is around 42 to 48 million.",
          "Any salary is fine with me, just pay whatever your company wants.",
          "My rent went up a lot so I need at least 50 million to pay bills.",
          "Tell me your budget first—I refuse to share any number."
        ],
        expectedAnswer: "I'm open to discussing total compensation once I understand the full scope, though for similar Senior roles my benchmark range is around 42 to 48 million.",
        explanationVi: "Khẳng định nhìn tổng đãi ngộ + đưa khung dựa trên benchmark thị trường thay vì từ chối gắt hoặc nhận bừa."
      },
      {
        id: "ex_l6_u4_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe và điền cụm danh từ chỉ tổng gói thu nhập & phúc lợi (2 từ):",
        difficulty: 6,
        promptEn: "Although base pay stayed flat, the updated _____ _____ included a 15% performance bonus.",
        audioTextEn: "Although base pay stayed flat, the updated total compensation included a 15% performance bonus.",
        expectedAnswer: "total compensation",
        alternativeAnswers: ["compensation package"],
        explanationVi: "'total compensation' = tổng thu nhập (lương + thưởng + đãi ngộ)."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l6_u4_spk_a",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc tự tin, điềm đạm câu đề xuất lộ trình thăng tiến gắn cột mốc.",
        difficulty: 6,
        promptEn: "What specific milestones would position me for a promotion to Lead in the next review cycle?",
        promptVi: "Những cột mốc cụ thể nào sẽ giúp em đủ điều kiện lên vị trí Lead trong kỳ đánh giá tiếp theo?",
        audioTextEn: "What specific milestones would position me for a promotion to Lead in the next review cycle?",
        expectedAnswer: "What specific milestones would position me for a promotion to Lead in the next review cycle?",
        explanationVi: "Nhấn nhẹ vào 'specific milestones' để thể hiện tư duy hướng kết quả."
      },
      {
        id: "ex_l6_u4_spk_b",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai ứng viên thương lượng offer khi mức lương đề nghị thấp hơn kỳ vọng 15%.",
        difficulty: 6,
        rolePlayRoleVi: "Ứng viên đã pass phỏng vấn",
        rolePlayPartnerVi: "HR Lead",
        rolePlayObjectiveVi: "Thể hiện thiện chí gia nhập, đàm phán tăng lương bằng giá trị/benchmark và đề xuất phương án bù qua total compensation nếu chạm trần.",
        rolePlayTurns: [
          {
            partnerLineEn: "Congrats on passing the final round! Our formal offer is 35 million gross per month. How does that sound?",
            partnerLineVi: "Chúc mừng bạn đã vượt qua vòng cuối! Đề nghị chính thức của tụi mình là 35 triệu gross/tháng. Bạn thấy sao?",
            learnerGoalVi: "Cảm ơn hào hứng, rồi dùng benchmark + kinh nghiệm để đề nghị khung ~40–42 triệu.",
            suggestedEn: "Thank you—I'm genuinely excited about joining the team! Based on market benchmarks and my four years of hands-on experience in this exact domain, I was targeting closer to 40 to 42 million. Is there flexibility in the band?",
            expectedKeywords: ["excited", "thank", "benchmark", "experience", "range", "flexibility", "band", "closer"]
          },
          {
            partnerLineEn: "The monthly base band caps at 37 million for this grade, though we value your background.",
            partnerLineVi: "Khung lương tháng bậc này tối đa 37 triệu thôi, dù tụi mình rất đánh giá cao nền tảng của bạn.",
            learnerGoalVi: "Chốt phương án thay thế trong tổng gói đãi ngộ (sign-on bonus hoặc review 6 tháng).",
            suggestedEn: "I appreciate your flexibility moving up to 37 million. To bridge the rest, could we include a one-time sign-on bonus or schedule a 6-month compensation review tied to clear KPIs?",
            expectedKeywords: ["appreciate", "bonus", "sign-on", "review", "milestone", "compensation", "bridge", "kpi"]
          }
        ],
        expectedAnswer: "Thank you, I'm excited! Based on benchmarks I was targeting closer to 40M. If base caps at 37M, could we explore a sign-on bonus or 6-month milestone review?",
        requiredKeywordGroups: [["excited", "benchmark", "target", "band"], ["sign-on", "bonus", "review", "milestone", "compensation"]]
      },
      {
        id: "ex_l6_u4_spk_c",
        type: "TIMED_SPEAKING_CHALLENGE",
        practiceTag: "Practice F",
        instructionVi: "Trình bày 75 giây mở đầu buổi trao đổi tăng lương / thăng chức hoặc thương lượng offer chuyên nghiệp.",
        difficulty: 6,
        promptEn: "Deliver a confident 75-second compensation & career growth pitch: express enthusiasm, summarize two measurable contributions beyond your scope, cite market benchmarks, and propose total-compensation / milestone alternatives if budget is tight.",
        promptVi: "Trình bày 75 giây đề xuất tăng lương/thăng bậc chuyên nghiệp: thể hiện gắn bó, nêu 2 kết quả vượt phạm vi, viện chuẩn thị trường và gợi ý giải pháp thay thế nếu ngân sách chạm trần.",
        targetDurationSec: 75,
        expectedAnswer: "First, I want to say how excited I am to keep growing with this team over the long term. Looking back at the past 12 months, my scope expanded well beyond my initial role: besides delivering all core sprints on time, I took ownership of our cross-team onboarding playbook and led two vendor renegotiations that cut annual tooling spend by 16%. Given that expanded impact and current market benchmarks for Senior specialists, I'd like to discuss moving into the Senior band with a corresponding compensation adjustment. I also understand quarterly budgets can be tight—so if hitting the full base adjustment immediately runs into a band ceiling, I'm completely open to exploring a phased package, such as a performance bonus or mapping concrete six-month milestones for our next review.",
        requiredKeywordGroups: [["excited", "growing", "team"], ["scope", "expanded", "%", "cut", "led", "saved"], ["benchmark", "band", "adjustment", "compensation"], ["ceiling", "bonus", "milestone", "open", "review"]],
        scoringCriteriaVi: [
          "Lập luận hoàn toàn dựa trên giá trị đóng góp & thị trường",
          "Không kể khổ hay tạo áp lực đối đầu",
          "Linh hoạt mở rộng sang total compensation & lộ trình cột mốc"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l6_u4_1",
        categoryVi: "Lấy lý do chi tiêu cá nhân để xin tăng lương",
        incorrectEn: "Because inflation is high and I just bought a house, I need a 20% raise.",
        correctEn: "Because my role expanded to managing regional accounts and market benchmarks rose, I'd like to discuss a salary review.",
        naturalEn: "Over the past year my scope expanded significantly and I delivered measurable savings; aligned with market benchmarks, I'd like to discuss adjusting my compensation.",
        explanationVi: "Doanh nghiệp trả lương theo giá trị và mặt bằng thị trường, không trả theo chi phí sinh hoạt cá nhân.",
        fixExercise: {
          id: "ex_l6_u4_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Chuyển lý do cá nhân sau thành lập luận dựa trên đóng góp & chuẩn thị trường:",
          promptEn: "Everything is more expensive now, so please give me a 15% raise.",
          expectedAnswer: "Given my expanded scope and measurable results this year, alongside current market benchmarks, I'd like to discuss a 15% compensation adjustment.",
          alternativeAnswers: ["Based on the impact I've delivered and market benchmarks for my role, I'd like to discuss adjusting my compensation by 15%."],
          requiredKeywordGroups: [["scope", "impact", "results", "benchmark"], ["compensation", "adjustment", "discuss", "review"]],
          mechanicalVietlishExample: "Everything is more expensive now, so please give me a 15% raise.",
          explanationVi: "Thay lý do 'đắt đỏ' bằng 'expanded scope / measurable results / market benchmarks'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l6_u4_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ đúng để mở rộng đàm phán ngoài lương tháng:",
        promptEn: "When evaluating an executive offer, look at _____ including equity, bonuses, and health benefits.",
        options: ["total compensation", "base ceiling", "living expenses", "minimum wage"],
        expectedAnswer: "total compensation",
        explanationVi: "'total compensation' bao gồm tất cả thành phần đãi ngộ."
      },
      {
        id: "ex_l6_u4_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu hỏi đặt tiêu chí thăng cấp rõ ràng với sếp:",
        orderingItems: ["What specific", "milestones would", "position me", "for a promotion", "next cycle?"],
        expectedAnswer: "What specific milestones would position me for a promotion next cycle?",
        explanationVi: "Giúp bạn có bản cam kết lộ trình đo lường được."
      },
      {
        id: "ex_l6_u4_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Khi HR nói mức lương đề nghị đã sát trần bậc lương (band ceiling), bước đi tiếp theo tốt nhất là gì?",
        promptEn: "HR says base salary cannot go higher right now. What is your sharpest move?",
        options: [
          "Propose bridging options such as a sign-on bonus, higher variable bonus, or a 6-month milestone review",
          "End the call immediately without thanking them",
          "Argue that their HR band policy is unfair",
          "Say you will work fewer hours to match the pay"
        ],
        expectedAnswer: "Propose bridging options such as a sign-on bonus, higher variable bonus, or a 6-month milestone review",
        explanationVi: "Luôn tìm các đòn bẩy đãi ngộ khác trong gói total compensation."
      }
    ],
    finalChallenge: {
      id: "fc_l6_u4",
      scenarioVi: "Bạn có cuộc trao đổi 1-on-1 rất quan trọng với Giám đốc hoặc HR trưởng để thương lượng gói offer / điều chỉnh bậc lương năm mới.",
      promptEn: "Deliver a polished 75-second negotiation pitch: affirm enthusiasm, anchor on measurable expanded impact + market benchmarks, propose a target range, and pivot smoothly to total-compensation/milestone levers if base pay hits a ceiling.",
      promptVi: "Trình bày 75 giây đàm phán thu nhập & sự nghiệp sắc bén: khẳng định thiện chí, neo bằng tác động đo được + chuẩn thị trường, nêu kỳ vọng và linh hoạt mở phương án thưởng/cột mốc nếu lương cứng chạm trần.",
      targetDurationSec: 75,
      requiredCheckpointsVi: [
        "Mở đầu bằng thiện chí gắn bó phát triển lâu dài",
        "Chứng minh phạm vi mở rộng + tác động có số liệu",
        "Viện chuẩn thị trường (market benchmarks)",
        "Phương án thay thế nếu chạm trần (sign-on / total compensation / milestone review)"
      ],
      requiredKeywordGroups: [["excited", "team", "grow"], ["scope", "expanded", "%", "impact", "delivered"], ["benchmark", "band", "target", "range"], ["ceiling", "bonus", "milestone", "compensation", "review"]],
      recommendedExpressions: [
        "I'm genuinely excited about...",
        "Over the past year, my scope expanded well beyond...",
        "Based on market benchmarks...",
        "If base salary is capped, could we explore...?"
      ],
      sampleAnswerEn: "Thank you for making time to talk through my growth path here. First, I'm genuinely excited about the direction our product group is heading and want to keep contributing long term. Over the past year, my scope expanded well beyond my baseline role: beyond leading core vendor projects, I built our cross-team cost tracker and renegotiated two logistics contracts that reduced annual spend by 14%. Based on that expanded impact and current market benchmarks for Lead specialists, I'd love to discuss moving into the Lead band with a compensation range around 46 to 48 million. If hitting the top of that range immediately hits a budget ceiling, I'm very open to structuring it creatively—such as pairing an initial bump with a clear six-month milestone review tied to Q3 savings targets.",
      sampleAnswerVi: "Cảm ơn chị đã dành thời gian trao đổi lộ trình phát triển của em. Trước hết, em rất hào hứng với định hướng của khối sản phẩm và mong muốn đóng góp lâu dài. Trong năm qua, phạm vi của em đã mở rộng hơn hẳn mô tả ban đầu: ngoài phụ trách dự án nhà cung cấp chính, em xây bộ theo dõi chi phí liên phòng ban và đàm phán lại 2 hợp đồng logistics giúp giảm 14% chi phí năm. Dựa trên tác động đó và mặt bằng thị trường cho bậc Lead, em mong muốn trao đổi việc chuyển lên bậc Lead kèm mức thu nhập khoảng 46–48 triệu. Nếu việc điều chỉnh ngay vướng trần ngân sách đợt này, em hoàn toàn cởi mở với phương án linh hoạt như kết hợp tăng một phần trước và chốt mốc rà soát 6 tháng gắn KPI tiết kiệm Q3.",
      selfCheckCriteriaVi: [
        "Không lấy lý do cá nhân hay giọng điệu đòi hỏi",
        "Đủ cả đàm phán hiện tại lẫn lộ trình milestone tương lai",
        "Ngữ điệu tự tin, lịch thiệp, thuyết phục trong 75 giây"
      ]
    }
  },

  // PROFICIENT (921-990) — L7_U3_SPONTANEOUS_NATIVE
  {
    id: "L7_U3_SPONTANEOUS_NATIVE",
    topicId: "T_SPONTANEOUS_NATIVE",
    pillarId: "ADVANCED_COMMUNICATION",
    levelId: "PROFICIENT",
    difficulty: 7,
    estimatedMinutes: 13,
    title: "Spontaneous Conversation, Idioms & Native Pacing",
    subtitleVi: "Bắt nhịp hội thoại tự phát tốc độ cao, dùng thành ngữ tinh tế và phản xạ như người bản xứ",
    learningObjectivesVi: [
      "Bắt nhịp và duy trì cuộc trò chuyện tự phát không kịch bản bằng kỹ thuật Active Listening + Riffing ('That reminds me...', 'Now that you mention it...')",
      "Sử dụng tự nhiên các cụm động từ & thành ngữ công sở đời thường ('play it by ear', 'ballpark figure', 'on the same page', 'silver lining')",
      "Kiểm soát tốc độ nói bản xứ (135–160 WPM), nối âm, nuốt âm nhẹ và tạo điểm nhấn biểu cảm tự nhiên"
    ],
    realLifeScenarioVi: "Bạn ăn tối hoặc trò chuyện phiếm trước/sau cuộc họp với khách hàng và đồng nghiệp bản xứ nói nhanh, chuyển chủ đề bất ngờ và hay dùng thành ngữ.",
    expectedSpeakingOutcomeVi: "Ứng biến trôi chảy 90 giây qua nhiều lần chuyển chủ đề bất ngờ với ngữ điệu tự nhiên và tối thiểu 3 thành ngữ đúng ngữ cảnh.",
    warmUp: {
      situationVi: "Trước khi buổi họp bắt đầu 5 phút, đối tác người Mỹ bất ngờ hỏi chuyện phiếm về thời tiết thất thường, cà phê hoặc thói quen làm việc của bạn.",
      openQuestionEn: "Man, this rain came out of nowhere! By the way, how's life treating you outside the Q4 crunch—still finding time to unplug?",
      openQuestionVi: "Trời ơi cơn mưa này kéo tới bất ngờ thật! Nhân tiện, ngoài guồng chạy cuối quý ra dạo này cuộc sống sao rồi — vẫn kịp dành thời gian xả hơi chứ?",
      sampleAnswerEn: "Tell me about it—we got caught in that downpour too! Honestly, Q4's been a bit of a whirlwind, though the silver lining is our team's finally hitting its stride so weekends are mine again.",
      sampleAnswerVi: "Đừng nói nữa, tụi mình cũng dính trận mưa đó! Thật lòng thì Q4 hơi quay cuồng thật, nhưng điểm tích cực là team cuối cùng đã vào guồng nên cuối tuần lại là của mình rồi.",
      activationPromptsEn: [
        "Tell me about it! / You're telling me!",
        "The silver lining is...",
        "Speaking of which / Now that you mention it..."
      ],
      miniDialogue: [
        { speaker: "Native Peer", english: "Do you have a strict plan for Friday's dinner with the client, or are we playing it by ear?", vietnamese: "Thứ Sáu ăn tối với khách có lịch cứng chưa hay tụi mình tùy cơ ứng biến?" },
        { speaker: "Tuan", english: "Mostly playing it by ear depending on when their flight lands—though I've got two solid backup spots within walking distance.", vietnamese: "Chủ yếu tùy cơ ứng biến theo giờ máy bay họ hạ cánh — nhưng mình đặt dự phòng sẵn hai quán ổn ngay gần đây để đi bộ tới rồi." }
      ]
    },
    expressions: [
      {
        id: "exp_l7_u3_1",
        english: "Honestly, let's play it by ear—if the workshop wraps early, we can grab coffee nearby.",
        ipa: "/ˈɑːnɪstli lets pleɪ ɪt baɪ ɪr/",
        vietnamese: "Thật ra cứ tùy cơ ứng biến đi — nếu workshop xong sớm thì tụi mình đi uống cà phê gần đây.",
        contextVi: "Thành ngữ bản xứ cực hay dùng khi kế hoạch linh hoạt, đừng dịch máy móc 'depend on situation'.",
        exampleEn: "No need to lock in dinner at 6—let's play it by ear after the keynote.",
        exampleVi: "Không cần chốt cứng ăn tối lúc 6 giờ đâu — xong bài phát biểu chính rồi tính tiếp tùy tình hình.",
        alternatives: [
          "Let's keep the evening flexible and see how the afternoon unfolds.",
          "We'll wing it once we see everyone's energy."
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Nối liền 'play it by ear' nhịp nhàng, nhấn ở 'play' và 'ear'."
      },
      {
        id: "exp_l7_u3_2",
        english: "Now that you mention it, that exact issue came up with our Singapore partner too.",
        ipa: "/naʊ ðæt ju ˈmenʃən ɪt ðæt ɪɡˈzækt ˈɪʃuː keɪm ʌp/",
        vietnamese: "Nhắc mới nhớ, đúng vấn đề đó bên đối tác Singapore cũng mới gặp luôn đấy.",
        contextVi: "Bắt cầu tự phát (spontaneous pivot) mượt mà sang câu chuyện hoặc ý kiến liên quan.",
        exampleEn: "Now that you mention it, I should loop in finance before we finalize those numbers.",
        exampleVi: "Bạn nhắc mình mới nhớ, mình nên đưa tài chính vào trao đổi trước khi chốt mấy con số đó.",
        alternatives: [
          "Funny you should bring that up—we actually saw...",
          "That reminds me, have you checked...?"
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'Now that you' có thể đọc nhẹ thành /naʊ ðətʃə/ ở tốc độ nói tự nhiên."
      },
      {
        id: "exp_l7_u3_3",
        english: "Even with the tight turnaround, the silver lining is we caught the flaw before launch.",
        ipa: "/ˈiːvən wɪð ðə taɪt ˈtɜːrnəraʊnd ðə ˈsɪlvər ˈlaɪnɪŋ ɪz/",
        vietnamese: "Dù thời gian gấp thật, nhưng trong cái rủi có cái may là tụi mình phát hiện lỗi trước khi ra mắt.",
        contextVi: "Biến tình huống tiêu cực thành góc nhìn lạc quan, tinh tế như người bản xứ.",
        exampleEn: "Losing a week wasn't ideal, but the silver lining is our onboarding docs are way cleaner now.",
        exampleVi: "Mất một tuần không vui thật, nhưng điểm tích cực là bộ tài liệu hướng dẫn giờ sạch đẹp hơn hẳn.",
        alternatives: [
          "If there's an upside to the delay, it's that...",
          "Looking on the bright side, ..."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'silver lining' nhấn mạnh âm đầu cả hai từ: SIL-ver LI-ning."
      },
      {
        id: "exp_l7_u3_4",
        english: "Give me a ballpark figure first—we can nail down the exact numbers once everyone's on the same page.",
        ipa: "/ɡɪv mi ə ˈbɔːlpɑːrk ˈfɪɡjər fɜːrst/",
        vietnamese: "Cho mình con số ước lượng khoảng chừng trước đi — tụi mình sẽ chốt số chính xác khi mọi người thống nhất hướng đi.",
        contextVi: "Kết hợp hai thành ngữ công sở phổ biến nhất ở trình độ cao: 'ballpark' & 'on the same page'.",
        exampleEn: "I don't need a final invoice today—just a ballpark estimate so we stay on the same page.",
        exampleVi: "Hôm nay mình chưa cần hóa đơn cuối đâu — chỉ cần con số ước chừng để cả hai bên nắm cùng mạch thôi.",
        alternatives: [
          "Just a rough order of magnitude is plenty for now.",
          "Let's align broadly before diving into the weeds."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "'ballpark' đọc /ˈbɔːlpɑːrk/, bật rõ /k/ nhẹ cuối trước 'figure'."
      }
    ],
    vocabulary: [
      {
        id: "voc_l7_u3_1",
        phrase: "ballpark figure",
        ipa: "/ˈbɔːlpɑːrk ˈfɪɡjər/",
        meaningVi: "con số ước chừng hợp lý (chưa cần chính xác tuyệt đối)",
        exampleEn: "What's a ballpark figure for migrating the warehouse database?",
        exampleVi: "Chi phí ước chừng để chuyển dữ liệu kho khoảng bao nhiêu?",
        collocations: ["in the right ballpark", "ballpark estimate", "ballpark figure"],
        vietnameseMistakeVi: "Đừng nói 'approximately money'; dùng 'a ballpark figure' tự nhiên như bản xứ."
      },
      {
        id: "voc_l7_u3_2",
        phrase: "hit one's stride",
        ipa: "/hɪt wʌnz straɪd/",
        meaningVi: "vào guồng chạy mượt và ổn định phong độ",
        exampleEn: "After two bumpy weeks, the new engineering squad is finally hitting its stride.",
        exampleVi: "Sau hai tuần đầu chệch choạc, đội kỹ sư mới cuối cùng đã vào guồng rồi.",
        collocations: ["hit our stride", "really hitting your stride"],
        vietnameseMistakeVi: "Cụm hình ảnh rất sống động thay cho 'work stably now'."
      },
      {
        id: "voc_l7_u3_3",
        phrase: "in the weeds",
        ipa: "/ɪn ðə wiːdz/",
        meaningVi: "sa đà quá sâu vào chi tiết vụn vặt / ngập đầu việc",
        exampleEn: "Let's zoom out so we don't get stuck in the weeds during an executive briefing.",
        exampleVi: "Mình lùi lại nhìn tổng quan kẻo sa đà vào chi tiết nhỏ trong buổi báo cáo ban giám đốc.",
        collocations: ["deep in the weeds", "get stuck in the weeds", "pull out of the weeds"],
        vietnameseMistakeVi: "Cực hay dùng khi cắt bớt chi tiết để giữ nhịp nói tự nhiên, đúng trọng tâm."
      },
      {
        id: "voc_l7_u3_4",
        phrase: "Tell me about it!",
        ipa: "/tel mi əˈbaʊt ɪt/",
        meaningVi: "Nói gì nữa! / Quá đúng luôn! (cảm thán đồng cảm mạnh)",
        exampleEn: "\"Traffic was crazy this morning.\" — \"Tell me about it! Took me almost an hour.\"",
        exampleVi: "\"Sáng nay kẹt xe kinh khủng.\" — \"Đừng nói nữa! Tôi mất gần một tiếng luôn đây.\"",
        collocations: ["Tell me about it!", "You're telling me!"],
        vietnameseMistakeVi: "Đây KHÔNG phải câu bảo người kia kể thêm mà là câu đồng tình cảm thán ('Tôi hiểu quá rõ luôn!')."
      }
    ],
    modelDialogue: {
      contextVi: "Đoạn trò chuyện tự phát tốc độ tự nhiên trước giờ họp giữa đối tác bản xứ (Ryan) và Linh (Senior Director).",
      characters: ["Ryan", "Linh"],
      lines: [
        { speaker: "Ryan", english: "Whoa, barely made it before that storm hit! How's your week shaping up, Linh?", vietnamese: "Ồ, suýt nữa dính trận bão! Tuần này của bạn thế nào rồi Linh?" },
        { speaker: "Linh", english: "Tell me about it—I sprinted into the lobby five minutes ago! Week's been busy, though the silver lining is our Q3 audit wrapped early so we can finally breathe.", vietnamese: "Đừng nói nữa — năm phút trước mình cũng chạy thục mạng vào sảnh đây! Tuần này hơi bận, nhưng được cái kiểm toán Q3 xong sớm nên cuối cùng cũng dễ thở hơn rồi.", naturalTipVi: "Bắt đầu bằng 'Tell me about it' rồi chuyển mượt qua 'silver lining'." },
        { speaker: "Ryan", english: "Nice! That reminds me—did your team settle on an agency for the Bangkok event, or are you still playing it by ear?", vietnamese: "Tuyệt! Nhắc mới nhớ — team bạn chốt đơn vị tổ chức sự kiện Bangkok chưa hay vẫn đang tùy tình hình?" },
        { speaker: "Linh", english: "Good timing—now that you mention it, we're narrowing down two finalists today. Without getting stuck in the weeds, we just need a ballpark figure on AV gear before we're all on the same page.", vietnamese: "Hỏi đúng lúc ghê — bạn nhắc mình mới nhớ, hôm nay tụi mình đang chốt rút gọn còn 2 bên. Nói gọn đỡ sa đà chi tiết nhé, tụi mình chỉ cần con số ước chừng thiết bị âm thanh ánh sáng trước khi tất cả cùng thống nhất thôi." },
        { speaker: "Ryan", english: "Fair enough—once they hit their stride with the layout, pricing usually falls right into place. Hey, let's jump in before everyone else joins!", vietnamese: "Hợp lý đấy — khi họ vào guồng thiết kế rồi thì giá cả thường khớp ngay thôi. Nào, vô họp trước khi mọi người vào đông nhé!" },
        { speaker: "Linh", english: "Sounds like a plan—lead the way!", vietnamese: "Nhất trí luôn — mời bạn đi trước!" }
      ],
      importantExpressions: [
        "Tell me about it!",
        "The silver lining is...",
        "Now that you mention it...",
        "Without getting stuck in the weeds, we just need a ballpark figure..."
      ],
      naturalAlternatives: [
        "I completely agree with your complaint -> Tell me about it!",
        "Before too many details -> Without getting stuck in the weeds"
      ],
      naturalnessNotesVi: [
        "Nhịp hội thoại bản xứ luôn dùng các cụm nối cảm xúc ngắn ('Tell me about it', 'Good timing', 'Sounds like a plan') thay vì im lặng suy nghĩ cả câu dài ngay."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l7_u3_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu cảm thán của người bản xứ và chọn câu giải nghĩa đúng sắc thái:",
        difficulty: 7,
        promptEn: "Nghe câu sau của đồng nghiệp Mỹ:",
        audioTextEn: "\"Airport security lines were unreal today!\" — \"Tell me about it! I almost missed boarding even though I arrived two hours early.\"",
        options: [
          "The second speaker strongly empathizes because they experienced the exact same hassle.",
          "The second speaker wants the first person to explain how airport security works.",
          "The second speaker disagrees and says the lines were short.",
          "The second speaker is annoyed and telling the first person to stop talking."
        ],
        expectedAnswer: "The second speaker strongly empathizes because they experienced the exact same hassle.",
        explanationVi: "'Tell me about it!' là thán từ đồng cảm sâu sắc ('Quá đúng luôn / Tôi cũng dính y chang')."
      },
      {
        id: "ex_l7_u3_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe và điền 3 từ hoàn thành thành ngữ về mặt tích cực trong sự việc không như ý:",
        difficulty: 7,
        promptEn: "Moving online cut face-to-face energy, though the _____ _____ _____ we tripled global attendance.",
        audioTextEn: "Moving online cut face-to-face energy, though the silver lining is we tripled global attendance.",
        expectedAnswer: "silver lining is",
        alternativeAnswers: ["upside is that"],
        explanationVi: "'the silver lining is...' = điểm tích cực / cái may trong cái rủi là..."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l7_u3_spk_a",
        type: "SHADOWING",
        practiceTag: "Practice A",
        instructionVi: "Đọc đuổi tốc độ tự nhiên (135–150 WPM), giữ liền mạch và nhấn nhá biểu cảm.",
        difficulty: 7,
        promptEn: "Now that you mention it, let's skip getting stuck in the weeds and agree on a ballpark figure so everyone's on the same page.",
        promptVi: "Nhắc mới nhớ, đừng sa đà quá sâu vào tiểu tiết nữa mà hãy chốt một con số ước chừng để mọi người cùng nắm chung mạch.",
        audioTextEn: "Now that you mention it, let's skip getting stuck in the weeds and agree on a ballpark figure so everyone's on the same page.",
        expectedAnswer: "Now that you mention it, let's skip getting stuck in the weeds and agree on a ballpark figure so everyone's on the same page.",
        explanationVi: "Chú ý nhịp lướt tự nhiên ở 'Now that you mention it' và nhấn vào 'weeds', 'ballpark', 'same page'."
      },
      {
        id: "ex_l7_u3_spk_b",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai hội thoại phiếm chuyển chủ đề bất ngờ với đối tác bản xứ trước giờ họp.",
        difficulty: 7,
        rolePlayRoleVi: "Quản lý / Chuyên gia Việt Nam",
        rolePlayPartnerVi: "Ryan (Giám đốc đối tác từ New York)",
        rolePlayObjectiveVi: "Bắt nhịp đồng cảm tức thì, dùng thành ngữ tự nhiên và chuyển mượt sang công việc.",
        rolePlayTurns: [
          {
            partnerLineEn: "Ugh, three back-to-back flights this week and my brain feels fried! Wait—didn't your team just switch logistics vendors too?",
            partnerLineVi: "Trời, bay ba chuyến liền tuần này đầu óc quay cuồng luôn! Khoan — hình như đội bạn cũng vừa đổi đối tác vận chuyển đúng không?",
            learnerGoalVi: "Đồng cảm tự nhiên ('Tell me about it!'), chuyển ý sang việc đổi nhà cung cấp kèm 'silver lining' hoặc 'hit our stride'.",
            suggestedEn: "Tell me about it—jet lag is brutal! Now that you mention it, yeah, the switch was bumpy for two weeks, though the silver lining is we're finally hitting our stride with half the delays.",
            expectedKeywords: ["tell me about it", "mention", "silver lining", "stride", "smooth", "bumpy", "ear"]
          },
          {
            partnerLineEn: "Awesome! Before we walk in, do we need exact Q1 volume commitments today, or are we playing it by ear?",
            partnerLineVi: "Tuyệt! Trước khi bước vào họp, hôm nay có phải chốt cứng sản lượng Q1 không hay tùy tình hình?",
            learnerGoalVi: "Dùng 'ballpark figure' / 'play it by ear' / 'in the weeds' trả lời cực mượt.",
            suggestedEn: "Mostly playing it by ear—we don't need to get stuck in the weeds yet, just a ballpark figure so both sides walk out on the same page.",
            expectedKeywords: ["ear", "ballpark", "same page", "weeds", "rough", "flexible"]
          }
        ],
        expectedAnswer: "Tell me about it! Now that you mention it, the silver lining is we're hitting our stride. Today let's just align on a ballpark figure so we're on the same page.",
        requiredKeywordGroups: [["tell me", "mention", "silver lining", "stride"], ["ballpark", "same page", "ear", "weeds"]]
      },
      {
        id: "ex_l7_u3_spk_c",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Ứng biến 90 giây kể một câu chuyện công việc bất ngờ chuyển sang bàn kế hoạch sắp tới theo phong cách tự nhiên bản xứ.",
        difficulty: 7,
        promptEn: "Speak spontaneously for 90 seconds responding to this prompt: 'What's a messy challenge your team recently turned around, and how are you approaching the next phase?' Naturally weave in at least three idioms from this lesson without sounding rehearsed.",
        promptVi: "Nói ứng biến tự nhiên 90 giây: kể một tình huống rối ren gần đây đội bạn xoay chuyển được và cách tiếp cận giai đoạn tiếp theo — lồng ghép tự nhiên ít nhất 3 thành ngữ trong bài.",
        targetDurationSec: 90,
        expectedAnswer: "Man, tell me about unexpected turns—last quarter our main packaging supplier paused deliveries right before our biggest retail launch. At first everyone was stressed and stuck in the weeds debating who missed what. Once we zoomed out, though, the silver lining was that it forced us to qualify two local backups we'd been putting off for months. Those first ten days were rocky, but by week three the new partners really hit their stride and cut shipping lead times in half. Looking ahead to next quarter, rather than locking rigid forecasts too early, we're going to keep things nimble and play it by ear after Lunar New Year. Today I just want to share a ballpark budget with finance so everyone stays on the same page.",
        requiredKeywordGroups: [["silver lining", "tell me about it", "mention"], ["weeds", "hit", "stride"], ["play it by ear", "ballpark", "same page"]],
        scoringCriteriaVi: [
          "Lồng ghép >= 3 thành ngữ đúng ngữ cảnh tự nhiên",
          "Chuyển tiếp mượt giữa hồi tưởng và kế hoạch tương lai",
          "Tốc độ ổn định 135–160 WPM với ngắt nghỉ biểu cảm"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l7_u3_1",
        categoryVi: "Hiểu sai nghĩa câu cảm thán 'Tell me about it!' hoặc nhồi nhét thành ngữ gượng ép",
        incorrectEn: "Partner: Traffic was awful! Learner: Okay, I listen, please explain me details about your traffic.",
        correctEn: "Partner: Traffic was awful! Learner: Tell me about it! The main bridge was completely jammed.",
        naturalEn: "Tell me about it! It took me twice as long to get in today—thankfully we've got strong coffee waiting.",
        explanationVi: "'Tell me about it!' là phản xạ đồng cảm nhanh chứ không phải lời mời giải thích dài dòng. Ngoài ra, chỉ dùng tối đa 1–2 thành ngữ mỗi lượt để tránh gượng gạo.",
        fixExercise: {
          id: "ex_l7_u3_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa câu trả lời cứng nhắc sau thành phản xạ bản xứ tự nhiên:",
          promptEn: "Depends on the situation, let us decide later without getting into small details.",
          expectedAnswer: "Let's play it by ear for now—no need to get stuck in the weeds just yet.",
          alternativeAnswers: ["Let's play it by ear and stay out of the weeds until we align on a ballpark plan."],
          requiredKeywordGroups: [["play it by ear", "ear"], ["weeds", "ballpark", "same page"]],
          mechanicalVietlishExample: "Depends on the situation, let us decide later without getting into small details.",
          explanationVi: "Thay dịch từng chữ bằng 'play it by ear' và 'in the weeds'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l7_u3_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn thành ngữ đúng khi chưa có số chính xác nhưng cần con số áng chừng hợp lý:",
        promptEn: "We don't need an audited quote yet—could you share a _____ before Friday's call?",
        options: ["ballpark figure", "silver lining", "blind spot", "guardrail"],
        expectedAnswer: "ballpark figure",
        explanationVi: "'ballpark figure' = con số ước lượng khoảng chừng."
      },
      {
        id: "ex_l7_u3_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu chuyển ý tự nhiên bản xứ:",
        orderingItems: ["Now that you", "mention it,", "we saw", "the silver lining", "last week too."],
        expectedAnswer: "Now that you mention it, we saw the silver lining last week too.",
        explanationVi: "Cụm bắt cầu tức thì cực tự nhiên: 'Now that you mention it...'."
      },
      {
        id: "ex_l7_u3_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Khi đồng đội vừa mới ổn định phong độ và chạy mượt mà sau thời gian đầu chệch choạc, câu nào diễn tả hay nhất?",
        promptEn: "After a slow onboarding month, the new team is finally _____.",
        options: [
          "hitting its stride",
          "getting in the weeds",
          "playing it by ear",
          "breaking an impasse"
        ],
        expectedAnswer: "hitting its stride",
        explanationVi: "'hitting its stride' = bắt đầu vào guồng trơn tru."
      }
    ],
    finalChallenge: {
      id: "fc_l7_u3",
      scenarioVi: "Bạn tham gia bữa trưa thân mật nhưng có tính quyết định cao cùng hai đối tác bản xứ; câu chuyện chuyển bất ngờ từ chuyện đi lại sang một khủng hoảng dự án cũ rồi hướng tới hợp tác sắp tới.",
      promptEn: "Deliver a spontaneous, native-paced 90-second response: hook in smoothly, tell a concise turnaround story using at least 3 natural idioms (e.g., silver lining, hit our stride, in the weeds, play it by ear, ballpark, same page), and close effortlessly.",
      promptVi: "Ứng biến tự phát 90 giây với nhịp điệu bản xứ: bắt nhịp tự nhiên, kể ngắn một pha xoay chuyển tình huống có ít nhất 3 thành ngữ chuẩn và chốt hướng hợp tác sắp tới thật nhẹ nhàng.",
      targetDurationSec: 90,
      requiredCheckpointsVi: [
        "Bắt nhịp tự phát ('Now that you mention it / Tell me about it')",
        "Dùng >= 3 thành ngữ tự nhiên (silver lining, hit our stride, in the weeds, ballpark, play it by ear, on the same page)",
        "Không bị khựng, tốc độ 135–160 WPM với ngữ điệu sống động"
      ],
      requiredKeywordGroups: [["mention", "tell me", "silver lining"], ["stride", "weeds"], ["play it by ear", "ballpark", "same page"]],
      recommendedExpressions: [
        "Tell me about it! / Now that you mention it...",
        "The silver lining is...",
        "Without getting stuck in the weeds...",
        "Let's play it by ear once we share a ballpark figure..."
      ],
      sampleAnswerEn: "Tell me about it—travel weeks can really wear you down! Now that you mention tight schedules, that reminds me of our rollout in Q2 when an overseas vendor missed customs by ten days. For the first few mornings everyone was deep in the weeds panicking over spreadsheets. Looking back, though, the silver lining was realizing how capable our local backup partner actually was—once we handed them the urgent batch, they hit their stride immediately and kept our retail launch right on schedule. So heading into this new partnership next month, I'd rather skip getting stuck in minor clauses upfront. Let's align on a realistic ballpark scope today so our teams walk out on the same page, and then play the finer logistics by ear once Q1 demand settles.",
      sampleAnswerVi: "Đừng nói nữa — mấy tuần đi công tác liên tục bào sức thật sự! Nhắc lịch gấp mới nhớ pha triển khai Q2 tụi mình từng dính vụ nhà cung cấp nước ngoài kẹt hải quan tận 10 ngày. Mấy sáng đầu ai cũng sa đà vào bảng tính rối tung lên. Nhưng nhìn lại, điểm tích cực là tụi mình nhận ra đối tác dự phòng nội địa làm việc ổn cỡ nào — vừa giao lô gấp là họ vào guồng ngay và giữ trọn lịch ra mắt bán lẻ. Nên bước vào hợp tác mới tháng tới, mình không muốn sa đà quá sớm vào điều khoản nhỏ. Hôm nay mình thống nhất khung phạm vi ước chừng để hai đội cùng nhìn một hướng, còn khâu vận chuyển chi tiết cứ linh hoạt điều chỉnh theo nhu cầu Q1 nhé.",
      selfCheckCriteriaVi: [
        "Nghe tự nhiên như đang trò chuyện thật, không giống đọc văn bản",
        "Ít nhất 3 thành ngữ khớp mượt vào mạch chuyện",
        "Hoàn thành tròn 90 giây với năng lượng tốt"
      ]
    }
  }
];
