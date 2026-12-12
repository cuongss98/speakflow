export const tier1Lessons = [
  // 1. FOUNDATION (350-450) — L1_U1_INTRO
  {
    id: "L1_U1_INTRO",
    topicId: "T_GREETINGS",
    pillarId: "DAILY_COMMUNICATION",
    levelId: "FOUNDATION",
    difficulty: 1,
    estimatedMinutes: 8,
    title: "Introducing Yourself & Your Job Simply",
    subtitleVi: "Giới thiệu tên, quê quán, công việc bằng câu ngắn tự nhiên",
    learningObjectivesVi: [
      "Giới thiệu tên, nơi sống và công việc hiện tại chỉ trong 3–4 câu gọn",
      "Tránh lỗi 'I am come from' hoặc 'I work as a...' thiếu mạo từ a/an",
      "Chủ động hỏi lại người đối diện một câu thân thiện để giữ nhịp hội thoại"
    ],
    realLifeScenarioVi: "Ngày đầu gặp một đồng nghiệp mới hoặc người bạn nước ngoài ở quán cà phê công ty.",
    expectedSpeakingOutcomeVi: "Nói trôi chảy phần tự giới thiệu 30 giây gồm tên, nơi ở, công việc và câu hỏi kết nối.",
    warmUp: {
      situationVi: "Một đồng nghiệp nước ngoài vừa chào bạn ở sảnh văn phòng. Đừng suy nghĩ ngữ pháp quá lâu — hãy thử nghe câu hỏi và trả lời ngay bằng câu ngắn!",
      openQuestionEn: "Hi! Nice to meet you. What's your name, and what do you do here?",
      openQuestionVi: "Chào bạn! Rất vui được gặp bạn. Bạn tên là gì và bạn làm công việc gì ở đây?",
      sampleAnswerEn: "Hi! I'm Minh. I'm from Hanoi, and I work as a software tester in the product team. Nice to meet you!",
      sampleAnswerVi: "Chào bạn! Mình là Minh. Mình đến từ Hà Nội, và mình làm kiểm thử phần mềm ở đội sản phẩm. Rất vui được gặp bạn!",
      activationPromptsEn: [
        "Hi, I'm [Your Name].",
        "I'm from [City].",
        "I work as a [Job Title]."
      ],
      miniDialogue: [
        { speaker: "Mark", english: "Hi, I'm Mark. Is this your first week here?", vietnamese: "Chào bạn, mình là Mark. Đây là tuần đầu tiên của bạn ở đây à?" },
        { speaker: "Lan", english: "Hi Mark! Yes, it is. I'm Lan, and I'm in the marketing team.", vietnamese: "Chào Mark! Đúng rồi. Mình là Lan, mình ở đội marketing." }
      ]
    },
    expressions: [
      {
        id: "exp_l1_u1_1",
        english: "I'm from Hanoi, and I work as an accountant.",
        ipa: "/aɪm frʌm hæˈnɔɪ ænd aɪ wɜːrk æz ən əˈkaʊntənt/",
        vietnamese: "Tôi đến từ Hà Nội và tôi làm kế toán.",
        contextVi: "Dùng khi giới thiệu nhanh quê quán và nghề nghiệp với người mới quen.",
        exampleEn: "Hi everyone, I'm Linh. I'm from Da Nang, and I work as a designer.",
        exampleVi: "Chào mọi người, mình là Linh. Mình đến từ Đà Nẵng và làm thiết kế.",
        alternatives: [
          "I'm originally from Hanoi, and I'm an accountant.",
          "I come from Hanoi, and I work in accounting."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nhớ nối nhẹ 'work as an' (/wɜːrk æz ən/) và luôn giữ mạo từ 'a/an' trước nghề nghiệp."
      },
      {
        id: "exp_l1_u1_2",
        english: "I work at a tech company downtown.",
        ipa: "/aɪ wɜːrk æt ə tek ˈkʌmpəni ˌdaʊnˈtaʊn/",
        vietnamese: "Tôi làm việc tại một công ty công nghệ ở trung tâm thành phố.",
        contextVi: "Nói về nơi làm việc mà không cần nêu tên công ty quá dài.",
        exampleEn: "I live in District 3, and I work at a logistics company downtown.",
        exampleVi: "Mình sống ở Quận 3 và làm tại một công ty logistics ở trung tâm.",
        alternatives: [
          "I'm working for a tech firm in the city center.",
          "I work in the IT department at ABC Corp."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Bật rõ âm /t/ cuối ở 'at' và /k/ ở cuối 'work'."
      },
      {
        id: "exp_l1_u1_3",
        english: "It's great to finally meet you in person!",
        ipa: "/ɪts ɡreɪt tə ˈfaɪnəli miːt ju ɪn ˈpɜːrsən/",
        vietnamese: "Thật vui cuối cùng cũng được gặp bạn ngoài đời!",
        contextVi: "Cực kỳ tự nhiên khi gặp đồng nghiệp/khách hàng trước đó chỉ nhắn tin qua chat hoặc email.",
        exampleEn: "Hi Tom! We've emailed a lot—it's great to finally meet you in person!",
        exampleVi: "Chào Tom! Tụi mình email cho nhau nhiều rồi — rất vui cuối cùng được gặp trực tiếp!",
        alternatives: [
          "Nice to finally put a face to the name!",
          "So good to meet you!"
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Bật âm /s/ trong 'It's' và nối 'meet you' thành /miːtʃu/ nhẹ."
      },
      {
        id: "exp_l1_u1_4",
        english: "How about you? What team are you on?",
        ipa: "/haʊ əˈbaʊt ju wʌt tiːm ɑːr ju ɑːn/",
        vietnamese: "Còn bạn thì sao? Bạn thuộc đội/nhóm nào?",
        contextVi: "Cách hỏi lại ngay sau khi tự giới thiệu để không làm cuộc trò chuyện bị cụt.",
        exampleEn: "I'm in customer support. How about you? What team are you on?",
        exampleVi: "Mình ở bộ phận chăm sóc khách hàng. Còn bạn thì sao? Bạn ở team nào?",
        alternatives: [
          "And what do you do here?",
          "Which department do you work in?"
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Cụm 'What team are you on?' dùng giới từ 'on' (on a team) hoặc 'in' (in a department)."
      }
    ],
    vocabulary: [
      {
        id: "voc_l1_u1_1",
        phrase: "department",
        ipa: "/dɪˈpɑːrtmənt/",
        meaningVi: "phòng ban",
        exampleEn: "I work in the marketing department.",
        exampleVi: "Tôi làm việc ở phòng marketing.",
        collocations: ["in the sales department", "head of department", "across departments"],
        vietnameseMistakeVi: "Hay đọc sai thành 4 âm tiết rời; trọng âm rơi vào âm thứ hai: de-PART-ment."
      },
      {
        id: "voc_l1_u1_2",
        phrase: "originally from",
        ipa: "/əˈrɪdʒənəli frʌm/",
        meaningVi: "quê gốc ở / xuất thân từ",
        exampleEn: "I'm originally from Hue, but I live in Ho Chi Minh City now.",
        exampleVi: "Quê gốc mình ở Huế, nhưng hiện mình sống ở TP.HCM.",
        collocations: ["be originally from", "born and raised in"],
        vietnameseMistakeVi: "Nhiều bạn nói 'My hometown is...' nghe hơi sách giáo khoa; 'I'm originally from...' tự nhiên hơn nhiều."
      },
      {
        id: "voc_l1_u1_3",
        phrase: "colleague",
        ipa: "/ˈkɑːliːɡ/",
        meaningVi: "đồng nghiệp",
        exampleEn: "Let me introduce you to my colleague, Alex.",
        exampleVi: "Để tôi giới thiệu bạn với đồng nghiệp của tôi, Alex.",
        collocations: ["a close colleague", "colleagues from work", "introduce a colleague"],
        vietnameseMistakeVi: "Đọc là /ˈkɑːliːɡ/ (nhấn âm 1), rất dễ nhầm sang 'college' (/ˈkɑːlɪdʒ/ - trường đại học)."
      },
      {
        id: "voc_l1_u1_4",
        phrase: "in person",
        ipa: "/ɪn ˈpɜːrsən/",
        meaningVi: "gặp trực tiếp / ngoài đời",
        exampleEn: "We usually talk online, so meeting in person is nice.",
        exampleVi: "Tụi mình hay nói chuyện online, nên gặp trực tiếp rất vui.",
        collocations: ["meet in person", "talk in person", "in-person meeting"],
        vietnameseMistakeVi: "Không nói 'meet directly' hoặc 'meet face-to-face outside' khi ý muốn nói gặp ngoài đời."
      }
    ],
    modelDialogue: {
      contextVi: "Minh gặp Anna — một đồng nghiệp mới từ chi nhánh Singapore — tại khu vực cà phê công ty.",
      characters: ["Anna", "Minh"],
      lines: [
        { speaker: "Anna", english: "Hi there! Are you new to this floor? I'm Anna.", vietnamese: "Chào bạn! Bạn mới chuyển lên tầng này à? Mình là Anna." },
        { speaker: "Minh", english: "Hi Anna! Yes, I just joined last week. I'm Minh.", vietnamese: "Chào Anna! Đúng rồi, mình mới vào tuần trước. Mình là Minh." },
        { speaker: "Anna", english: "Nice to meet you, Minh! Where are you from?", vietnamese: "Rất vui được gặp bạn, Minh! Bạn đến từ đâu?" },
        { speaker: "Minh", english: "I'm originally from Hai Phong, and I work in the finance department.", vietnamese: "Quê gốc mình ở Hải Phòng, và mình làm ở phòng tài chính." },
        { speaker: "Anna", english: "Oh, cool! What do you do in finance?", vietnamese: "Ồ hay quá! Bạn làm mảng nào bên tài chính?" },
        { speaker: "Minh", english: "I work as a junior analyst. How about you? What team are you on?", vietnamese: "Mình làm chuyên viên phân tích. Còn bạn? Bạn ở đội nào?" },
        { speaker: "Anna", english: "I'm on the product team! Let's grab lunch together sometime.", vietnamese: "Mình ở đội sản phẩm! Hôm nào đi ăn trưa cùng nhé." },
        { speaker: "Minh", english: "Sounds great! Have a nice day, Anna.", vietnamese: "Nghe tuyệt đấy! Chúc bạn một ngày vui vẻ nhé, Anna." }
      ],
      importantExpressions: [
        "I'm originally from...",
        "I work in the finance department.",
        "How about you? What team are you on?"
      ],
      naturalAlternatives: [
        "Nice to meet you -> Great to meet you",
        "I work as a... -> I'm a..."
      ],
      naturalnessNotesVi: [
        "Trong công sở quốc tế, 'Sounds great!' thay thế cực tự nhiên cho 'Yes, I agree with you'.",
        "Đừng quên hỏi ngược lại 'How about you?' để cuộc nói chuyện tiếp diễn tự nhiên."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l1_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe câu hỏi của Anna và chọn câu trả lời tự nhiên nhất.",
        difficulty: 1,
        promptEn: "Nghe và chọn phản hồi phù hợp:",
        audioTextEn: "Nice to meet you! Where are you from, and what do you do?",
        options: [
          "I'm from Hue, and I work as a software developer.",
          "I am come from Hue, and my job is software developer.",
          "I from Hue, work developer.",
          "Yes, I live in my company."
        ],
        expectedAnswer: "I'm from Hue, and I work as a software developer.",
        explanationVi: "Dùng 'I'm from...' (không có 'am come') và có mạo từ 'a' trước nghề nghiệp."
      },
      {
        id: "ex_l1_u1_lis2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Nghe câu mẫu và điền cụm còn thiếu (2 từ).",
        difficulty: 1,
        promptEn: "I'm _____ _____ Da Nang, and I work in sales.",
        audioTextEn: "I'm originally from Da Nang, and I work in sales.",
        expectedAnswer: "originally from",
        alternativeAnswers: ["coming from"],
        explanationVi: "'originally from' là cách nói quê gốc tự nhiên nhất."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l1_u1_spk_a",
        type: "LISTEN_AND_REPEAT",
        practiceTag: "Practice A",
        instructionVi: "Nghe mẫu và lặp lại theo nhịp, chú ý âm cuối /t/ và /s/.",
        difficulty: 1,
        promptEn: "I'm from Hanoi, and I work as an accountant.",
        promptVi: "Tôi đến từ Hà Nội và tôi làm kế toán.",
        audioTextEn: "I'm from Hanoi, and I work as an accountant.",
        expectedAnswer: "I'm from Hanoi, and I work as an accountant.",
        explanationVi: "Nối nhẹ 'work as an' để câu không bị ngắt cục."
      },
      {
        id: "ex_l1_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu sau bằng giọng tự tin và rõ ràng.",
        difficulty: 1,
        promptEn: "Hi! It's great to finally meet you in person. What team are you on?",
        promptVi: "Chào bạn! Rất vui cuối cùng cũng được gặp trực tiếp. Bạn ở đội nào vậy?",
        audioTextEn: "Hi! It's great to finally meet you in person. What team are you on?",
        expectedAnswer: "Hi! It's great to finally meet you in person. What team are you on?",
        explanationVi: "Lên giọng nhẹ ở cuối câu hỏi 'What team are you on?'."
      },
      {
        id: "ex_l1_u1_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Nhìn tình huống tiếng Việt và nói bằng tiếng Anh theo cách tự nhiên (không dịch từng chữ).",
        difficulty: 1,
        promptVi: "Bạn mới gặp đồng nghiệp tên Tom. Hãy giới thiệu bạn quê ở Cần Thơ, hiện làm nhân viên marketing, và hỏi lại bạn ấy làm ở phòng nào.",
        expectedAnswer: "Hi Tom! I'm originally from Can Tho, and I work as a marketer. How about you? What department are you in?",
        alternativeAnswers: [
          "Hi Tom, I'm from Can Tho and I work in the marketing department. Which team are you on?",
          "Hello Tom, I come from Can Tho. I'm a marketing staff. What about you?"
        ],
        requiredKeywordGroups: [["can tho", "from"], ["marketing", "marketer", "work"], ["you", "team", "department"]],
        mechanicalVietlishExample: "I am come from Can Tho, my work is marketing, you work where?",
        explanationVi: "Dùng 'I'm from...' + 'I work in/as...' + 'How about you?' là công thức chuẩn 3 bước."
      },
      {
        id: "ex_l1_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu hỏi và trả lời nhanh bằng thông tin thật của bạn.",
        difficulty: 1,
        promptEn: "What do you do, and which department do you work in?",
        promptVi: "Bạn làm nghề gì và bạn thuộc phòng ban nào?",
        audioTextEn: "What do you do, and which department do you work in?",
        expectedAnswer: "I work as a project coordinator, and I'm in the operations department.",
        alternativeAnswers: [
          "I'm a software engineer in the IT department.",
          "I work in sales at a manufacturing company."
        ],
        requiredKeywordGroups: [["i'm", "i work", "my job"], ["in", "at", "team", "department", "company"]],
        explanationVi: "Trả lời ngắn gọn trong 1–2 câu, không chỉ đáp mỗi tên nghề."
      },
      {
        id: "ex_l1_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai: Bạn gặp một đồng nghiệp mới từ chi nhánh khác.",
        difficulty: 1,
        rolePlayRoleVi: "Nhân viên công ty tại Việt Nam",
        rolePlayPartnerVi: "Emma (đồng nghiệp mới từ Melbourne)",
        rolePlayObjectiveVi: "Chào hỏi, giới thiệu quê quán + công việc và hỏi lại thông tin của Emma.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hi there! I'm Emma from the Melbourne office. Nice to meet you!",
            partnerLineVi: "Chào bạn! Mình là Emma từ văn phòng Melbourne. Rất vui được gặp bạn!",
            learnerGoalVi: "Chào lại, nói tên bạn, quê quán và cảm thấy vui được gặp trực tiếp.",
            suggestedEn: "Hi Emma! I'm Huy, originally from Da Nang. Great to meet you in person!",
            expectedKeywords: ["hi", "hello", "from", "meet", "nice", "great"]
          },
          {
            partnerLineEn: "What do you do here in the office?",
            partnerLineVi: "Bạn làm công việc gì ở văn phòng này?",
            learnerGoalVi: "Nói nghề nghiệp/phòng ban và hỏi lại Emma làm ở đội nào.",
            suggestedEn: "I work in the IT department as a developer. How about you? What team are you on?",
            expectedKeywords: ["work", "department", "team", "you"]
          }
        ],
        expectedAnswer: "Hi Emma! I'm Huy, originally from Da Nang. I work in the IT department. What team are you on?",
        requiredKeywordGroups: [["hi", "hello", "meet"], ["work", "from", "department", "team"]]
      },
      {
        id: "ex_l1_u1_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói tự do 30 giây giới thiệu bản thân như khi gặp người mới.",
        difficulty: 1,
        promptEn: "Introduce yourself in 30 seconds: your name, hometown, current job, and one short question for the listener.",
        promptVi: "Tự giới thiệu trong 30 giây: tên, quê quán, công việc hiện tại và một câu hỏi kết nối.",
        suggestedStructureVi: [
          "1. Chào + Tên: Hi, I'm...",
          "2. Quê quán: I'm originally from...",
          "3. Nghề nghiệp / Phòng ban: I work as a... in the... department.",
          "4. Hỏi lại: How about you?"
        ],
        targetDurationSec: 30,
        expectedAnswer: "Hi everyone! My name is Trang and I'm originally from Hanoi. Currently I work as an HR specialist in a tech company. How about you—what do you do?",
        requiredKeywordGroups: [["name", "i'm"], ["from", "live"], ["work", "job", "department", "company"]],
        scoringCriteriaVi: [
          "Nêu đủ tên, nơi ở và công việc",
          "Không lặp lỗi 'I am come from'",
          "Nói tròn câu với nhịp ổn định"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l1_u1_1",
        categoryVi: "Dư trợ động từ 'am' trước động từ thường",
        incorrectEn: "I am come from Vietnam and I am work in IT.",
        correctEn: "I come from Vietnam and I work in IT.",
        naturalEn: "I'm from Vietnam, and I work in IT.",
        explanationVi: "Không đặt 'am/is/are' trước động từ nguyên mẫu 'come/work'. Dùng 'I'm from...' là tự nhiên nhất.",
        fixExercise: {
          id: "ex_l1_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa câu sai sau thành tiếng Anh chuẩn và tự nhiên:",
          promptEn: "I am come from Binh Duong and I am work as accountant.",
          expectedAnswer: "I'm from Binh Duong, and I work as an accountant.",
          alternativeAnswers: ["I come from Binh Duong and I work as an accountant."],
          requiredKeywordGroups: [["from", "come from"], ["work"], ["accountant"]],
          mechanicalVietlishExample: "I am come from Binh Duong and I am work as accountant.",
          explanationVi: "Bỏ 'am' trước 'come' và 'work', đồng thời thêm 'an' trước 'accountant'."
        }
      },
      {
        id: "cm_l1_u1_2",
        categoryVi: "Thiếu mạo từ a/an trước nghề nghiệp",
        incorrectEn: "My sister is nurse and I am engineer.",
        correctEn: "My sister is a nurse and I am an engineer.",
        naturalEn: "My sister's a nurse, and I work as an engineer.",
        explanationVi: "Trong tiếng Anh, danh từ nghề nghiệp số ít bắt buộc có 'a' hoặc 'an' đứng trước.",
        fixExercise: {
          id: "ex_l1_u1_cm2",
          type: "MULTIPLE_CHOICE",
          instructionVi: "Chọn câu đúng ngữ pháp và tự nhiên nhất:",
          promptEn: "Which sentence is correct?",
          options: [
            "I work as a marketing specialist.",
            "I work as marketing specialist.",
            "I am work as a marketing specialist.",
            "My job is work marketing."
          ],
          expectedAnswer: "I work as a marketing specialist.",
          explanationVi: "Cần có mạo từ 'a' trước 'marketing specialist'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l1_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn từ đúng nhất điền vào chỗ trống:",
        promptEn: "I'm _____ from Hue, but I've moved to Saigon for work.",
        options: ["originally", "origin", "usually", "already"],
        expectedAnswer: "originally",
        explanationVi: "'be originally from' = quê gốc ở đâu."
      },
      {
        id: "ex_l1_u1_qr2",
        type: "SENTENCE_ORDERING",
        instructionVi: "Chạm các cụm từ theo đúng thứ tự để tạo câu tự nhiên:",
        orderingItems: ["I", "work in", "the sales", "department", "downtown."],
        expectedAnswer: "I work in the sales department downtown.",
        explanationVi: "Cụm chuẩn: work in the [name] department."
      },
      {
        id: "ex_l1_u1_qr3",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn câu hỏi đáp lại tự nhiên nhất sau khi tự giới thiệu:",
        promptEn: "I'm a QA engineer on the mobile team. _____",
        options: [
          "How about you? What team are you on?",
          "You work what job?",
          "Tell me your salary.",
          "Where is your hometown?"
        ],
        expectedAnswer: "How about you? What team are you on?",
        explanationVi: "Hỏi nhẹ nhàng về đội/nhóm công việc là phép lịch sự chuẩn nơi công sở."
      },
      {
        id: "ex_l1_u1_qr4",
        type: "SITUATION_RESPONSE",
        instructionVi: "Đọc tình huống và nói nhanh câu phản hồi bằng tiếng Anh:",
        promptVi: "Một người bạn nước ngoài nói: 'We've only chatted on Slack before!' — Bạn đáp thế nào khi gặp họ lần đầu ở văn phòng?",
        expectedAnswer: "It's great to finally meet you in person!",
        alternativeAnswers: ["So nice to finally meet you in person!", "Great to put a face to the name!"],
        requiredKeywordGroups: [["great", "nice", "good"], ["meet"], ["person", "face"]],
        explanationVi: "Dùng 'meet you in person' để diễn tả gặp trực tiếp ngoài đời."
      }
    ],
    finalChallenge: {
      id: "fc_l1_u1",
      scenarioVi: "Bạn bước vào phòng ăn trưa của công ty và ngồi cùng bàn với một đồng nghiệp người nước ngoài mới sang công tác.",
      promptEn: "Greet your new colleague, introduce your name, hometown, and job role, then ask one friendly question about their team.",
      promptVi: "Chào hỏi đồng nghiệp mới, giới thiệu tên, quê quán, công việc của bạn và hỏi một câu thân thiện về đội/nhóm của họ.",
      targetDurationSec: 30,
      requiredCheckpointsVi: [
        "Chào và nói tên của bạn",
        "Nêu quê quán hoặc nơi đang sống",
        "Nêu nghề nghiệp hoặc phòng ban (có a/an)",
        "Đặt 1 câu hỏi lại cho đồng nghiệp"
      ],
      requiredKeywordGroups: [["hi", "hello", "nice", "great"], ["from", "live"], ["work", "job", "department", "team"], ["you", "what"]],
      recommendedExpressions: [
        "I'm originally from...",
        "I work as a/an...",
        "How about you? What team are you on?"
      ],
      sampleAnswerEn: "Hi! Nice to meet you. I'm Nam, originally from Hanoi, and I work as an IT support engineer in the operations department. How about you? What team are you on?",
      sampleAnswerVi: "Chào bạn! Rất vui được gặp bạn. Mình là Nam, quê ở Hà Nội, mình làm kỹ sư hỗ trợ IT ở phòng vận hành. Còn bạn thì sao? Bạn ở đội nào?",
      selfCheckCriteriaVi: [
        "Đã giới thiệu đủ tên, nơi ở và công việc",
        "Nhớ bật âm cuối ở các từ như meet, work, department",
        "Có hỏi ngược lại người đối diện"
      ]
    }
  },

  // 2. FOUNDATION (350-450) — L1_U2_ROUTINE
  {
    id: "L1_U2_ROUTINE",
    topicId: "T_ROUTINES",
    pillarId: "DAILY_COMMUNICATION",
    levelId: "FOUNDATION",
    difficulty: 1,
    estimatedMinutes: 8,
    title: "Daily Work & After-Work Routines",
    subtitleVi: "Kể về lịch làm việc hằng ngày và hoạt động sau giờ làm",
    learningObjectivesVi: [
      "Kể trôi chảy lịch trình một ngày từ lúc đi làm đến buổi tối",
      "Dùng đúng giới từ chỉ thời gian (at 8 AM, in the morning, on weekdays)",
      "Kết hợp trạng từ tần suất (usually, sometimes) cho câu nói tự nhiên"
    ],
    realLifeScenarioVi: "Trò chuyện với bạn bè hoặc đồng nghiệp về thói quen buổi sáng và việc bạn thường làm sau giờ tan sở.",
    expectedSpeakingOutcomeVi: "Nói liên tục 30–35 giây về lịch trình một ngày làm việc rõ mốc giờ.",
    warmUp: {
      situationVi: "Đồng nghiệp hỏi thăm nhịp sinh hoạt hằng ngày của bạn. Hãy thử trả lời ngay trong 2 câu ngắn!",
      openQuestionEn: "What time do you usually start work, and how do you get to the office?",
      openQuestionVi: "Bạn thường bắt đầu làm việc lúc mấy giờ và đi đến văn phòng bằng gì?",
      sampleAnswerEn: "I usually start work at 8:30 AM, and I ride my motorbike to the office. It takes about twenty minutes.",
      sampleAnswerVi: "Mình thường bắt đầu làm lúc 8 giờ rưỡi sáng và đi xe máy đến văn phòng. Mất khoảng 20 phút.",
      activationPromptsEn: [
        "I usually wake up at...",
        "I get to work by...",
        "After work, I often..."
      ],
      miniDialogue: [
        { speaker: "Sam", english: "What time do you get off work today?", vietnamese: "Hôm nay mấy giờ bạn tan làm?" },
        { speaker: "Vy", english: "Usually at 5:30 PM, then I head straight to the gym.", vietnamese: "Thường là 5 rưỡi chiều, sau đó mình đi thẳng tới phòng tập." }
      ]
    },
    expressions: [
      {
        id: "exp_l1_u2_1",
        english: "My commute takes about twenty-five minutes.",
        ipa: "/maɪ kəˈmjuːt teɪks əˈbaʊt ˈtwenti faɪv ˈmɪnɪts/",
        vietnamese: "Quãng đường đi làm của mình mất khoảng 25 phút.",
        contextVi: "Nói về thời gian di chuyển từ nhà đến công ty (tự nhiên hơn 'I go to work 25 minutes').",
        exampleEn: "Traffic is heavy today, so my commute took forty minutes.",
        exampleVi: "Hôm nay đường đông nên mình mất 40 phút đi làm.",
        alternatives: [
          "It takes me around twenty-five minutes to get to work.",
          "I live pretty close, just fifteen minutes away."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nhấn âm 2 của 'com-MUTE' (/kəˈmjuːt/) và bật đuôi /s/ ở 'takes' và 'minutes'."
      },
      {
        id: "exp_l1_u2_2",
        english: "I usually grab a quick coffee before checking emails.",
        ipa: "/aɪ ˈjuːʒuəli ɡræb ə kwɪk ˈkɔːfi bɪˈfɔːr ˈtʃekɪŋ ˈiːmeɪlz/",
        vietnamese: "Mình thường mua nhanh ly cà phê trước khi kiểm tra email.",
        contextVi: "Dùng 'grab a quick coffee/lunch' thay cho 'drink/eat' nghe rất đời thường.",
        exampleEn: "Once I get in, I grab a quick coffee and plan my day.",
        exampleVi: "Vừa tới văn phòng là mình lấy nhanh ly cà phê rồi lên kế hoạch trong ngày.",
        alternatives: [
          "I like to start my morning with a cup of iced coffee.",
          "First thing in the morning, I check my inbox."
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Sau giới từ 'before' dùng V-ing ('before checking'), âm /tʃ/ tròn môi ở 'checking'."
      },
      {
        id: "exp_l1_u2_3",
        english: "I wrap up work around five-thirty.",
        ipa: "/aɪ ræp ʌp wɜːrk əˈraʊnd faɪv ˈθɜːrti/",
        vietnamese: "Mình kết thúc công việc tầm 5 giờ rưỡi.",
        contextVi: "Cụm 'wrap up work' hoặc 'get off work' tự nhiên hơn 'finish my work every day'.",
        exampleEn: "On Fridays, we usually wrap up work a bit early.",
        exampleVi: "Vào thứ Sáu, tụi mình thường xong việc sớm hơn một chút.",
        alternatives: [
          "I normally get off work at 5:30 PM.",
          "My workday ends at half past five."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Chữ 'w' trong 'wrap' câm (/ræp/), nối nhẹ 'wrap up' (/ræpʌp/)."
      },
      {
        id: "exp_l1_u2_4",
        english: "After work, I like to unwind by going for a walk.",
        ipa: "/ˈæftər wɜːrk aɪ laɪk tə ʌnˈwaɪnd baɪ ˈɡoʊɪŋ fɔːr ə wɔːk/",
        vietnamese: "Sau giờ làm, mình thích thư giãn bằng cách đi dạo.",
        contextVi: "Kể về hoạt động buổi tối giúp giảm căng thẳng.",
        exampleEn: "I cook dinner at home and unwind with some music.",
        exampleVi: "Mình nấu cơm ở nhà rồi thư giãn nghe nhạc.",
        alternatives: [
          "In the evening, I usually hit the gym or watch a movie.",
          "To relax after work, I spend time with my family."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Chú ý 'for a walk' (/wɔːk/, không đọc giống 'work' /wɜːrk/)."
      }
    ],
    vocabulary: [
      {
        id: "voc_l1_u2_1",
        phrase: "commute",
        ipa: "/kəˈmjuːt/",
        meaningVi: "việc đi lại hằng ngày giữa nhà và chỗ làm",
        exampleEn: "Working from home saves me a long commute.",
        exampleVi: "Làm việc tại nhà giúp mình tiết kiệm quãng đường đi làm dài.",
        collocations: ["morning commute", "a short commute", "commute to work"],
        vietnameseMistakeVi: "Hay dùng sai 'travel to work'; khi nói đi làm hằng ngày nên dùng 'commute'."
      },
      {
        id: "voc_l1_u2_2",
        phrase: "get off work",
        ipa: "/ɡet ɔːf wɜːrk/",
        meaningVi: "tan làm",
        exampleEn: "Text me when you get off work!",
        exampleVi: "Khi nào tan làm nhắn cho mình nhé!",
        collocations: ["get off work early", "get off work at six"],
        vietnameseMistakeVi: "Không nói 'out work' hay 'off company'; cụm đúng là 'get off work'."
      },
      {
        id: "voc_l1_u2_3",
        phrase: "grab a bite",
        ipa: "/ɡræb ə baɪt/",
        meaningVi: "ăn nhanh cái gì đó",
        exampleEn: "Let's grab a quick bite around noon.",
        exampleVi: "Trưa nay đi ăn nhanh chút gì đó nhé.",
        collocations: ["grab a bite to eat", "grab lunch", "grab coffee"],
        vietnameseMistakeVi: "Dùng 'grab' tự nhiên hơn 'take a meal' trong giao tiếp bạn bè/đồng nghiệp."
      },
      {
        id: "voc_l1_u2_4",
        phrase: "on weekdays",
        ipa: "/ɑːn ˈwiːkdeɪz/",
        meaningVi: "vào các ngày trong tuần (thứ 2–thứ 6)",
        exampleEn: "I stay up late on weekends, but I sleep early on weekdays.",
        exampleVi: "Cuối tuần mình thức khuya, còn ngày thường mình ngủ sớm.",
        collocations: ["on weekdays", "on weekends", "every weekday"],
        vietnameseMistakeVi: "Hay nhầm giới từ 'in weekdays'; đúng là 'on weekdays' (và 'on weekends' / 'at weekends')."
      }
    ],
    modelDialogue: {
      contextVi: "Sam và Vy trò chuyện khi đợi thang máy buổi sáng về lịch sinh hoạt trong tuần.",
      characters: ["Sam", "Vy"],
      lines: [
        { speaker: "Sam", english: "Morning, Vy! You always look so fresh. How early do you wake up?", vietnamese: "Chào buổi sáng Vy! Bạn lúc nào trông cũng tỉnh táo. Bạn dậy sớm lắm à?" },
        { speaker: "Vy", english: "Thanks! On weekdays I usually get up at 6:30 AM and go for a quick jog.", vietnamese: "Cảm ơn! Ngày thường mình hay dậy lúc 6 giờ rưỡi và chạy bộ nhẹ." },
        { speaker: "Sam", english: "Nice! How long is your commute to the office?", vietnamese: "Tuyệt thế! Bạn đi làm tới văn phòng mất bao lâu?" },
        { speaker: "Vy", english: "My commute takes about twenty minutes by motorbike. I grab an iced coffee on the way.", vietnamese: "Mình đi xe máy mất khoảng 20 phút. Trên đường đi mình ghé mua ly cà phê đá." },
        { speaker: "Sam", english: "Sounds like a great routine. What do you do after you get off work?", vietnamese: "Nghe thói quen hay quá. Tan làm xong bạn thường làm gì?" },
        { speaker: "Vy", english: "I wrap up around 5:30 PM, cook dinner, and spend thirty minutes practicing English.", vietnamese: "Mình xong việc tầm 5 rưỡi, nấu ăn tối và dành 30 phút luyện tiếng Anh." }
      ],
      importantExpressions: [
        "On weekdays I usually get up at...",
        "My commute takes about twenty minutes.",
        "After you get off work"
      ],
      naturalAlternatives: [
        "get up -> wake up",
        "wrap up -> finish up"
      ],
      naturalnessNotesVi: [
        "Nối câu bằng từ chỉ trình tự đơn giản ('on the way', 'after that', 'around 5:30') giúp câu nói trôi chảy rõ rệt."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l1_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe và chọn thông tin đúng về thói quen của nhân vật.",
        difficulty: 1,
        promptEn: "How does the speaker get to the office?",
        audioTextEn: "I live quite close, so my commute takes only fifteen minutes by bus.",
        options: [
          "By bus, taking 15 minutes",
          "By motorbike, taking 50 minutes",
          "By walking, taking 5 minutes",
          "Works from home every day"
        ],
        expectedAnswer: "By bus, taking 15 minutes",
        explanationVi: "Chú ý phân biệt 'fifteen' (15) và 'fifty' (50)."
      },
      {
        id: "ex_l1_u2_lis2",
        type: "CONVERSATION_COMPLETION",
        instructionVi: "Nghe câu hỏi của Sam và chọn câu đáp tự nhiên nhất.",
        difficulty: 1,
        promptEn: "Sam: 'What do you usually do after you get off work?'",
        audioTextEn: "What do you usually do after you get off work?",
        options: [
          "I usually head to the gym and cook dinner at home.",
          "I am go to sleep in office.",
          "Yes, I get off work at morning.",
          "I very like watch TV."
        ],
        expectedAnswer: "I usually head to the gym and cook dinner at home.",
        explanationVi: "Tránh 'I very like...' — dùng 'I usually...' hoặc 'I really like...'."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l1_u2_spk_a",
        type: "LISTEN_AND_REPEAT",
        practiceTag: "Practice A",
        instructionVi: "Nghe và lặp lại câu mẫu, chú ý âm /s/ trong 'takes' và 'minutes'.",
        difficulty: 1,
        promptEn: "My commute takes about twenty minutes.",
        promptVi: "Quãng đường đi làm của mình mất khoảng 20 phút.",
        audioTextEn: "My commute takes about twenty minutes.",
        expectedAnswer: "My commute takes about twenty minutes.",
        explanationVi: "Nhấn ở 'com-MUTE', 'takes', 'twenty'."
      },
      {
        id: "ex_l1_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu sau với ngữ điệu tự nhiên.",
        difficulty: 1,
        promptEn: "On weekdays I grab a quick coffee before checking my emails.",
        promptVi: "Ngày thường mình lấy nhanh ly cà phê trước khi kiểm tra email.",
        audioTextEn: "On weekdays I grab a quick coffee before checking my emails.",
        expectedAnswer: "On weekdays I grab a quick coffee before checking my emails.",
        explanationVi: "Chú ý giới từ 'on weekdays' và V-ing 'checking'."
      },
      {
        id: "ex_l1_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt ý tiếng Việt sang tiếng Anh tự nhiên.",
        difficulty: 1,
        promptVi: "Tôi thường tan làm lúc 6 giờ tối và đi ăn nhanh cùng bạn bè.",
        expectedAnswer: "I usually get off work at 6 PM and grab a quick bite with my friends.",
        alternativeAnswers: [
          "I normally wrap up work around six and grab dinner with friends.",
          "Usually I finish work at 6 PM and eat out with my friends."
        ],
        requiredKeywordGroups: [["get off", "wrap up", "finish"], ["six", "6"], ["grab", "eat", "dinner", "bite"], ["friends"]],
        mechanicalVietlishExample: "I out work at 6 hour evening and go eat fast with friend.",
        explanationVi: "Dùng 'get off work' hoặc 'wrap up work' thay cho 'out work'."
      },
      {
        id: "ex_l1_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu hỏi và trả lời về thói quen thật của bạn.",
        difficulty: 1,
        promptEn: "What do you usually do in the evening to relax after work?",
        promptVi: "Buổi tối sau khi đi làm về bạn thường làm gì để thư giãn?",
        audioTextEn: "What do you usually do in the evening to relax after work?",
        expectedAnswer: "After work, I usually cook dinner, take a walk, and watch a short video before bed.",
        alternativeAnswers: [
          "I like to unwind by listening to music and reading for thirty minutes.",
          "Usually I hit the gym and spend time with my family."
        ],
        requiredKeywordGroups: [["usually", "often", "like", "unwind", "relax"], ["dinner", "gym", "walk", "music", "family", "read", "watch"]],
        explanationVi: "Kể 2 hoạt động nối nhau bằng 'and' hoặc 'then' để câu trả lời đầy đặn."
      },
      {
        id: "ex_l1_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai trò chuyện giờ giải lao với đồng nghiệp về lịch trong ngày.",
        difficulty: 1,
        rolePlayRoleVi: "Nhân viên văn phòng",
        rolePlayPartnerVi: "Chris (đồng nghiệp)",
        rolePlayObjectiveVi: "Kể giờ đi làm, phương tiện di chuyển và kế hoạch sau giờ làm.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hey! How long did your commute take this morning?",
            partnerLineVi: "Này! Sáng nay bạn đi làm mất bao lâu?",
            learnerGoalVi: "Nói thời gian và phương tiện đi làm của bạn.",
            suggestedEn: "It took about twenty-five minutes by motorbike. Traffic wasn't too bad.",
            expectedKeywords: ["minutes", "commute", "took", "takes", "bus", "motorbike", "car", "walk"]
          },
          {
            partnerLineEn: "Nice! Any plans after you get off work today?",
            partnerLineVi: "Ổn quá! Hôm nay tan làm bạn có kế hoạch gì không?",
            learnerGoalVi: "Nói giờ tan làm và 1 hoạt động buổi tối.",
            suggestedEn: "I wrap up at 5:30 PM, then I'm going to grab dinner and practice English.",
            expectedKeywords: ["wrap", "off", "five", "six", "dinner", "gym", "home", "relax", "study"]
          }
        ],
        expectedAnswer: "My commute took twenty-five minutes. I wrap up at 5:30 PM and head home to unwind.",
        requiredKeywordGroups: [["minutes", "commute", "took", "takes"], ["wrap", "off", "home", "dinner", "gym"]]
      },
      {
        id: "ex_l1_u2_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Kể trong 30 giây về một ngày làm việc bình thường của bạn.",
        difficulty: 1,
        promptEn: "Describe your typical workday from morning to evening in 30 seconds.",
        promptVi: "Kể trong 30 giây lịch trình từ sáng tới tối của một ngày đi làm bình thường.",
        suggestedStructureVi: [
          "1. Sáng: Wake up at... & commute takes...",
          "2. Giờ làm: Grab coffee, check emails, start work at...",
          "3. Chiều tối: Get off work at... & unwind by..."
        ],
        targetDurationSec: 30,
        expectedAnswer: "On weekdays I wake up at seven and my commute takes twenty minutes. I grab a quick coffee before checking emails. I wrap up at 5:30 PM and unwind by going for a walk.",
        requiredKeywordGroups: [["wake", "morning", "seven", "six", "eight"], ["commute", "work", "office"], ["after", "wrap", "off", "evening"]],
        scoringCriteriaVi: [
          "Nêu đủ 3 mốc: sáng, trong ngày, sau giờ làm",
          "Dùng đúng giới từ thời gian (at, on weekdays)",
          "Không ngắt quãng quá lâu"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l1_u2_1",
        categoryVi: "Dùng 'I very like' (dịch sát 'Tôi rất thích')",
        incorrectEn: "After work, I very like playing badminton.",
        correctEn: "After work, I really like playing badminton.",
        naturalEn: "After work, I really enjoy playing badminton.",
        explanationVi: "Không đặt 'very' trực tiếp trước động từ 'like/love'. Hãy dùng 'really like' hoặc 'really enjoy'.",
        fixExercise: {
          id: "ex_l1_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Sửa câu 'I very like...' sau sang cách nói tự nhiên:",
          promptEn: "In the evening, I very like watching movies.",
          expectedAnswer: "In the evening, I really like watching movies.",
          alternativeAnswers: ["In the evening, I really enjoy watching movies."],
          requiredKeywordGroups: [["really", "enjoy", "love"], ["watching", "movies"]],
          mechanicalVietlishExample: "In the evening, I very like watching movies.",
          explanationVi: "Thay 'very like' bằng 'really like' hoặc 'really enjoy'."
        }
      },
      {
        id: "cm_l1_u2_2",
        categoryVi: "Sai giới từ thời gian (in/on/at)",
        incorrectEn: "In weekdays I wake up on 7 AM.",
        correctEn: "On weekdays I wake up at 7 AM.",
        naturalEn: "On weekdays I usually get up at seven.",
        explanationVi: "Giờ cụ thể luôn đi với 'at' (at 7 AM); ngày/nhóm ngày đi với 'on' (on weekdays, on Monday).",
        fixExercise: {
          id: "ex_l1_u2_cm2",
          type: "FILL_IN_THE_BLANK",
          instructionVi: "Điền giới từ đúng vào chỗ trống:",
          promptEn: "_____ weekdays, I start work at 8:30 AM.",
          expectedAnswer: "On",
          alternativeAnswers: ["on"],
          explanationVi: "Dùng 'On' trước weekdays / weekends / thứ trong tuần."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l1_u2_qr1",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn cách diễn đạt tự nhiên cho câu 'Tôi đi làm mất 30 phút':",
        promptEn: "Choose the most natural sentence:",
        options: [
          "My commute takes about thirty minutes.",
          "I go to company lose 30 minutes.",
          "It is 30 minutes for me go work.",
          "My travel is thirty minute."
        ],
        expectedAnswer: "My commute takes about thirty minutes.",
        explanationVi: "Cấu trúc 'My commute takes...' rất ngắn gọn và tự nhiên."
      },
      {
        id: "ex_l1_u2_qr2",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ có nghĩa là 'tan làm':",
        promptEn: "Call me as soon as you _____!",
        options: ["get off work", "out of work", "take off job", "close work"],
        expectedAnswer: "get off work",
        explanationVi: "'get off work' = tan làm (còn 'out of work' lại có nghĩa là thất nghiệp!)."
      },
      {
        id: "ex_l1_u2_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp thành câu hoàn chỉnh:",
        orderingItems: ["I", "grab", "a quick coffee", "before", "checking emails."],
        expectedAnswer: "I grab a quick coffee before checking emails.",
        explanationVi: "Chú ý 'before + V-ing'."
      },
      {
        id: "ex_l1_u2_qr4",
        type: "SITUATION_RESPONSE",
        instructionVi: "Phản xạ nhanh bằng tiếng Anh:",
        promptVi: "Đồng nghiệp rủ bạn ăn trưa nhưng bạn chỉ có 20 phút — bạn nói ngắn gọn thế nào là 'Đi ăn nhanh một chút nhé'?",
        expectedAnswer: "Sure, let's grab a quick bite!",
        alternativeAnswers: ["Let's grab something quick to eat!", "Yes, let's grab a quick lunch."],
        requiredKeywordGroups: [["grab", "quick", "bite", "lunch"]],
        explanationVi: "'grab a quick bite' diễn tả ăn nhanh rất tự nhiên."
      }
    ],
    finalChallenge: {
      id: "fc_l1_u2",
      scenarioVi: "Một đồng nghiệp nước ngoài hỏi về thói quen một ngày của bạn để sắp xếp giờ phối hợp làm việc cùng nhau.",
      promptEn: "Share your daily routine: when you wake up, how long your commute takes, what you do first at the office, and when you wrap up.",
      promptVi: "Kể lịch trình một ngày của bạn: mấy giờ dậy, đi làm mất bao lâu, việc đầu tiên ở văn phòng và mấy giờ tan làm.",
      targetDurationSec: 30,
      requiredCheckpointsVi: [
        "Giờ dậy hoặc giờ bắt đầu làm (dùng 'at')",
        "Thời gian đi làm (my commute takes...)",
        "Một việc buổi sáng & giờ tan làm (wrap up / get off work)"
      ],
      requiredKeywordGroups: [["at", "wake", "get up", "start"], ["commute", "minutes", "bus", "motorbike", "home"], ["wrap", "off", "finish", "after"]],
      recommendedExpressions: [
        "My commute takes about...",
        "I grab a quick coffee before...",
        "I wrap up work around..."
      ],
      sampleAnswerEn: "On weekdays I usually wake up at 6:45 AM. My commute takes about twenty minutes by motorbike. When I get to the office, I grab a quick coffee before checking emails, and I wrap up work around 5:30 PM.",
      sampleAnswerVi: "Ngày thường mình hay dậy lúc 6 giờ 45. Đi xe máy mất khoảng 20 phút. Tới văn phòng mình uống nhanh ly cà phê trước khi check mail, và kết thúc làm việc tầm 5 rưỡi chiều.",
      selfCheckCriteriaVi: [
        "Dùng đúng 'on weekdays' và 'at + giờ'",
        "Không mắc lỗi 'I very like'",
        "Nói liền mạch ít ngập ngừng"
      ]
    }
  },

  // 3. ELEMENTARY (451-550) — L2_U1_COLLEAGUES
  {
    id: "L2_U1_COLLEAGUES",
    topicId: "T_WORK_SMALLTALK",
    pillarId: "WORKPLACE_ENGLISH",
    levelId: "ELEMENTARY",
    difficulty: 2,
    estimatedMinutes: 9,
    title: "Meeting New Colleagues & Office Small Talk",
    subtitleVi: "Bắt chuyện thân thiện với đồng nghiệp mới ở công ty",
    learningObjectivesVi: [
      "Chào đón đồng nghiệp mới gia nhập nhóm một cách ấm áp, chuyên nghiệp",
      "Biết đặt câu hỏi mở ngắn (small talk) ở hành lang, thang máy, khu pha cà phê",
      "Chuyển sang giúp đỡ thực tế thay vì chỉ hỏi xã giao"
    ],
    realLifeScenarioVi: "Có thành viên mới gia nhập phòng ban hoặc bạn vừa chuyển sang làm cùng team mới.",
    expectedSpeakingOutcomeVi: "Thực hiện trôi chảy đoạn small talk 4 lượt gồm chào đón, hỏi thăm và đề nghị hỗ trợ.",
    warmUp: {
      situationVi: "Một bạn đồng nghiệp mới vừa ngồi vào bàn cạnh bạn sáng thứ Hai. Bạn mở lời thế nào để bạn ấy thấy thoải mái?",
      openQuestionEn: "Hey! Welcome to the team. How's your first day going so far?",
      openQuestionVi: "Chào bạn! Chào mừng gia nhập đội. Ngày đầu tiên của bạn tới giờ thế nào rồi?",
      sampleAnswerEn: "Hi! Everyone has been super friendly so far. I'm still getting set up, though!",
      sampleAnswerVi: "Chào bạn! Mọi người tới giờ cực kỳ thân thiện. Mình vẫn đang cài đặt máy móc chút thôi!",
      activationPromptsEn: [
        "Welcome to the team!",
        "How are you settling in?",
        "Let me know if you need anything."
      ],
      miniDialogue: [
        { speaker: "Daniel", english: "Welcome aboard, Linh! Settling in okay?", vietnamese: "Chào mừng gia nhập nhé Linh! Bạn ổn định chỗ ngồi ổn chứ?" },
        { speaker: "Linh", english: "Thanks, Daniel! Still learning everyone's names, haha.", vietnamese: "Cảm ơn Daniel! Mình vẫn đang nhớ tên mọi người đây, haha." }
      ]
    },
    expressions: [
      {
        id: "exp_l2_u1_1",
        english: "Welcome to the team! How are you settling in so far?",
        ipa: "/ˈwelkəm tə ðə tiːm haʊ ɑːr ju ˈsetlɪŋ ɪn soʊ fɑːr/",
        vietnamese: "Chào mừng bạn gia nhập nhóm! Bạn làm quen với môi trường tới giờ thế nào rồi?",
        contextVi: "Câu hỏi mở kinh điển dành cho đồng nghiệp mới vào công ty trong 1–2 tuần đầu.",
        exampleEn: "Hey Maya, welcome to the team! How are you settling in so far?",
        exampleVi: "Này Maya, chào mừng vào team! Tới giờ bạn làm quen ổn chứ?",
        alternatives: [
          "Welcome aboard! How's your first week going?",
          "Glad to have you with us! Getting used to everything?"
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nối âm 'settling in' (/ˈsetlɪŋɪn/) và giữ giọng thân thiện lên nhẹ ở 'far'."
      },
      {
        id: "exp_l2_u1_2",
        english: "Feel free to ping me anytime if you have questions.",
        ipa: "/fiːl friː tə pɪŋ mi ˈenitaɪm ɪf ju hæv ˈkwestʃənz/",
        vietnamese: "Cứ thoải mái nhắn mình bất cứ lúc nào nếu bạn có thắc mắc nhé.",
        contextVi: "Trong văn phòng hiện đại (Slack/Teams), 'ping me' tự nhiên hơn nhiều so với 'send a message to me'.",
        exampleEn: "Our tools can be tricky at first—feel free to ping me anytime if you get stuck.",
        exampleVi: "Mấy công cụ bên mình lúc đầu hơi rối — cứ nhắn mình bất cứ lúc nào nếu bị kẹt nhé.",
        alternatives: [
          "Don't hesitate to reach out if you need a hand.",
          "Just message me if anything is unclear."
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Bật âm /z/ cuối ở 'questions' (/ˈkwestʃənz/)."
      },
      {
        id: "exp_l2_u1_3",
        english: "How was your weekend? Did you do anything fun?",
        ipa: "/haʊ wʌz jʊr ˈwiːkend dɪd ju duː ˈeniθɪŋ fʌn/",
        vietnamese: "Cuối tuần của bạn thế nào? Có làm gì vui không?",
        contextVi: "Câu small talk an toàn và tự nhiên nhất vào sáng thứ Hai với đồng nghiệp.",
        exampleEn: "Morning, Jake! How was your weekend? Did you catch that new movie?",
        exampleVi: "Chào buổi sáng Jake! Cuối tuần ổn không? Bạn có đi xem phim mới chưa?",
        alternatives: [
          "Have a good weekend?",
          "Do anything relaxing over the weekend?"
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Nhấn ở 'anything' (âm /θ/) và 'fun'."
      },
      {
        id: "exp_l2_u1_4",
        english: "I'll show you around the office right after this.",
        ipa: "/aɪl ʃoʊ ju əˈraʊnd ði ˈɔːfɪs raɪt ˈæftər ðɪs/",
        vietnamese: "Ngay sau việc này mình sẽ dẫn bạn đi tham quan một vòng văn phòng.",
        contextVi: "Thể hiện sự chu đáo với đồng nghiệp mới hoặc khách tới thăm văn phòng.",
        exampleEn: "Grab some water, and I'll show you around the office in five minutes.",
        exampleVi: "Lấy chút nước đi rồi 5 phút nữa mình dẫn bạn đi xem quanh văn phòng nhé.",
        alternatives: [
          "Want me to give you a quick tour?",
          "Let's walk around so you know where everything is."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Âm /ʃ/ tròn môi trong 'show', dùng 'the' đọc thành /ði/ trước 'office'."
      }
    ],
    vocabulary: [
      {
        id: "voc_l2_u1_1",
        phrase: "settle in",
        ipa: "/ˈsetəl ɪn/",
        meaningVi: "ổn định, làm quen với môi trường mới",
        exampleEn: "It usually takes a couple of weeks to settle into a new job.",
        exampleVi: "Thường mất vài tuần để quen với một công việc mới.",
        collocations: ["settle in nicely", "settle into a new role", "help someone settle in"],
        vietnameseMistakeVi: "Hay dịch từng chữ là 'familiar with new environment'; dùng 'settle in' ngắn và tự nhiên hơn."
      },
      {
        id: "voc_l2_u1_2",
        phrase: "ping",
        ipa: "/pɪŋ/",
        meaningVi: "nhắn tin nhanh (qua Slack / Teams / Zalo)",
        exampleEn: "I'll ping you as soon as the meeting wraps up.",
        exampleVi: "Họp xong mình nhắn bạn ngay nhé.",
        collocations: ["ping someone on Slack", "send a quick ping", "ping me anytime"],
        vietnameseMistakeVi: "Khi nói nhắn tin công việc, 'ping me' hay 'drop me a message' chuẩn công sở quốc tế hơn 'inbox me'."
      },
      {
        id: "voc_l2_u1_3",
        phrase: "get stuck",
        ipa: "/ɡet stʌk/",
        meaningVi: "bị kẹt, bí không làm tiếp được",
        exampleEn: "Let me know if you get stuck on the setup guide.",
        exampleVi: "Báo mình nếu bạn bị kẹt ở bước hướng dẫn cài đặt nhé.",
        collocations: ["get stuck on a task", "stuck in traffic"],
        vietnameseMistakeVi: "Bật cụm phụ âm /st/ và đuôi /k/ ở 'stuck'."
      },
      {
        id: "voc_l2_u1_4",
        phrase: "catch up",
        ipa: "/kætʃ ʌp/",
        meaningVi: "trò chuyện cập nhật tình hình với nhau",
        exampleEn: "Let's grab coffee later and catch up!",
        exampleVi: "Lát đi uống cà phê trò chuyện cập nhật tình hình chút nhé!",
        collocations: ["catch up over coffee", "a quick catch-up", "catch up on work"],
        vietnameseMistakeVi: "Âm /tʃ/ tròn môi ở 'catch', nối với 'up' thành /kætʃʌp/."
      }
    ],
    modelDialogue: {
      contextVi: "Thứ Hai đầu tuần, Khoa gặp Maya — đồng nghiệp mới từ bộ phận thiết kế — ở khu pha cà phê.",
      characters: ["Khoa", "Maya"],
      lines: [
        { speaker: "Khoa", english: "Hey, you're Maya from the design team, right? I'm Khoa.", vietnamese: "Chào bạn, bạn là Maya bên team thiết kế đúng không? Mình là Khoa." },
        { speaker: "Maya", english: "Hi Khoa! Yes, that's me. Nice to meet you!", vietnamese: "Chào Khoa! Đúng mình rồi. Rất vui được gặp bạn!" },
        { speaker: "Khoa", english: "Welcome to the team! How are you settling in so far?", vietnamese: "Chào mừng vào team! Tới giờ bạn làm quen với mọi thứ ổn chứ?" },
        { speaker: "Maya", english: "Pretty well, thanks! Everyone's been super helpful, though I'm still figuring out the coffee machine.", vietnamese: "Khá ổn, cảm ơn bạn! Mọi người nhiệt tình lắm, dù mình vẫn đang loay hoay cái máy pha cà phê." },
        { speaker: "Khoa", english: "Haha, that machine confuses everyone! Here, let me show you.", vietnamese: "Haha, cái máy đó làm ai cũng bối rối! Đây để mình chỉ cho." },
        { speaker: "Maya", english: "Oh, thank you so much! By the way, how was your weekend?", vietnamese: "Ồ cảm ơn nhiều nhé! Nhân tiện, cuối tuần của bạn thế nào?" },
        { speaker: "Khoa", english: "Pretty chill—I visited my parents and watched a football match. Anyway, feel free to ping me anytime if you get stuck with anything.", vietnamese: "Khá thư giãn — mình về thăm bố mẹ rồi xem đá bóng. À, cứ nhắn mình bất cứ lúc nào nếu bạn cần hỏi gì nhé." },
        { speaker: "Maya", english: "I really appreciate that, Khoa. Catch you later!", vietnamese: "Mình rất trân trọng điều đó, Khoa. Gặp lại sau nhé!" }
      ],
      importantExpressions: [
        "How are you settling in so far?",
        "Feel free to ping me anytime",
        "Pretty chill"
      ],
      naturalAlternatives: [
        "Nice to meet you -> Great meeting you",
        "Catch you later -> Talk to you soon"
      ],
      naturalnessNotesVi: [
        "Khi khen hoặc mô tả ngắn gọn, dùng 'Pretty well' hoặc 'Pretty chill' nghe thoải mái hơn 'Very good' lặp đi lặp lại."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l2_u1_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe lời mời và chọn phản hồi phù hợp:",
        difficulty: 2,
        promptEn: "What is Khoa offering to do?",
        audioTextEn: "Feel free to ping me on Slack anytime if you get stuck on the onboarding checklist.",
        options: [
          "He's offering help if she runs into any trouble.",
          "He's asking her to finish the checklist in five minutes.",
          "He's complaining about the Slack app.",
          "He's leaving the office early."
        ],
        expectedAnswer: "He's offering help if she runs into any trouble.",
        explanationVi: "'ping me ... if you get stuck' = nhắn mình nếu gặp vướng mắc."
      },
      {
        id: "ex_l2_u1_lis2",
        type: "DIALOGUE_ORDERING",
        instructionVi: "Sắp xếp 4 câu sau thành một đoạn làm quen hợp lý theo thứ tự từ trên xuống dưới:",
        difficulty: 2,
        orderingItems: [
          "Hi! Welcome to the team. I'm Minh.",
          "Nice to meet you, Minh! I'm Sarah.",
          "How are you settling in so far?",
          "Pretty well! Everyone has been super friendly."
        ],
        expectedAnswer: "Hi! Welcome to the team. I'm Minh. Nice to meet you, Minh! I'm Sarah. How are you settling in so far? Pretty well! Everyone has been super friendly.",
        explanationVi: "Trình tự tự nhiên: Chào đón -> Đáp lại & giới thiệu tên -> Hỏi thăm làm quen -> Trả lời tích cực."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l2_u1_spk_a",
        type: "LISTEN_AND_REPEAT",
        practiceTag: "Practice A",
        instructionVi: "Nghe mẫu và lặp lại theo nhịp nối âm tự nhiên.",
        difficulty: 2,
        promptEn: "Welcome to the team! How are you settling in so far?",
        promptVi: "Chào mừng vào đội! Bạn làm quen tới giờ thế nào rồi?",
        audioTextEn: "Welcome to the team! How are you settling in so far?",
        expectedAnswer: "Welcome to the team! How are you settling in so far?",
        explanationVi: "Nối 'settling in' nhẹ nhàng."
      },
      {
        id: "ex_l2_u1_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu đề nghị giúp đỡ bằng giọng thân thiện:",
        difficulty: 2,
        promptEn: "Feel free to ping me anytime if you have questions or get stuck.",
        promptVi: "Cứ thoải mái nhắn mình bất cứ lúc nào nếu bạn có câu hỏi hoặc bị kẹt nhé.",
        audioTextEn: "Feel free to ping me anytime if you have questions or get stuck.",
        expectedAnswer: "Feel free to ping me anytime if you have questions or get stuck.",
        explanationVi: "Bật âm /z/ ở 'questions' và /k/ ở 'stuck'."
      },
      {
        id: "ex_l2_u1_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt ý tiếng Việt sang tiếng Anh giao tiếp tự nhiên:",
        difficulty: 2,
        promptVi: "Chào mừng bạn vào nhóm nhé! Nếu cần hỏi gì cứ nhắn tin cho mình bất cứ lúc nào.",
        expectedAnswer: "Welcome to the team! Feel free to ping me anytime if you have any questions.",
        alternativeAnswers: [
          "Welcome aboard! Just message me anytime if you need help.",
          "Glad to have you on the team! Don't hesitate to reach out if you need anything."
        ],
        requiredKeywordGroups: [["welcome", "glad"], ["team", "aboard"], ["ping", "message", "reach out", "ask", "anytime"]],
        mechanicalVietlishExample: "Welcome you go into group! If you need ask, send message me any time.",
        explanationVi: "Dùng 'Welcome to the team' và 'Feel free to ping me...' rất tự nhiên nơi công sở."
      },
      {
        id: "ex_l2_u1_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu hỏi sáng thứ Hai và đáp lại tự nhiên (2 câu):",
        difficulty: 2,
        promptEn: "Hey! How was your weekend? Did you do anything fun?",
        promptVi: "Này! Cuối tuần của bạn thế nào? Có làm gì vui không?",
        audioTextEn: "Hey! How was your weekend? Did you do anything fun?",
        expectedAnswer: "It was pretty relaxing! I caught up with some friends over coffee and watched a movie. How about yours?",
        alternativeAnswers: [
          "Pretty good, thanks! I mostly stayed home and rested. How was your weekend?",
          "It was great—I went on a short trip with my family. What about you?"
        ],
        requiredKeywordGroups: [["good", "great", "relaxing", "chill", "nice", "busy"], ["how about", "yours", "what about", "you"]],
        explanationVi: "Trả lời ngắn về hoạt động của bạn rồi nhớ hỏi lại 'How about yours?'."
      },
      {
        id: "ex_l2_u1_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai trò chuyện với đồng nghiệp mới vào team:",
        difficulty: 2,
        rolePlayRoleVi: "Thành viên lâu năm trong nhóm",
        rolePlayPartnerVi: "Liam (nhân viên mới)",
        rolePlayObjectiveVi: "Chào đón Liam, hỏi thăm việc làm quen và đề nghị dẫn đi tham quan văn phòng.",
        rolePlayTurns: [
          {
            partnerLineEn: "Hi! Today's my first day in the marketing team. I'm Liam.",
            partnerLineVi: "Chào bạn! Hôm nay là ngày đầu tiên mình vào đội marketing. Mình là Liam.",
            learnerGoalVi: "Chào đón Liam và hỏi bạn ấy làm quen mọi thứ tới giờ thế nào.",
            suggestedEn: "Welcome to the team, Liam! I'm Linh. How are you settling in so far?",
            expectedKeywords: ["welcome", "settling", "first", "nice", "glad"]
          },
          {
            partnerLineEn: "Thanks! Everyone's nice, though I still don't know where the meeting rooms are.",
            partnerLineVi: "Cảm ơn! Mọi người thân thiện lắm, chỉ là mình chưa biết các phòng họp ở đâu.",
            learnerGoalVi: "Đề nghị dẫn bạn ấy đi xem quanh văn phòng và nhắc cứ nhắn bạn nếu cần.",
            suggestedEn: "No worries! I'll show you around the office right now, and feel free to ping me anytime if you need anything.",
            expectedKeywords: ["show", "around", "ping", "help", "anytime", "tour"]
          }
        ],
        expectedAnswer: "Welcome to the team, Liam! I'll show you around the office, and feel free to ping me anytime.",
        requiredKeywordGroups: [["welcome", "settling"], ["show", "around", "ping", "help"]]
      },
      {
        id: "ex_l2_u1_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói 40 giây chào đón một nhân viên mới và giới thiệu nhanh về team của bạn.",
        difficulty: 2,
        promptEn: "Imagine a new teammate just joined today. Welcome them, briefly describe your team vibe, and offer help.",
        promptVi: "Hãy nói 40 giây chào đón một đồng nghiệp mới, giới thiệu ngắn về không khí làm việc của team và đề nghị hỗ trợ.",
        suggestedStructureVi: [
          "1. Chào đón & hỏi thăm: Welcome aboard! How's your first day?",
          "2. Giới thiệu ngắn team: Our team is friendly and...",
          "3. Đề nghị hỗ trợ: I'll show you around... Feel free to ping me..."
        ],
        targetDurationSec: 40,
        expectedAnswer: "Hey, welcome to the team! We're really glad to have you here. Our team is super supportive and we usually grab lunch together on Fridays. I'll show you around the office in a bit, and feel free to ping me anytime if you get stuck!",
        requiredKeywordGroups: [["welcome", "glad"], ["team", "friendly", "helpful", "supportive"], ["ping", "help", "show", "questions"]],
        scoringCriteriaVi: [
          "Thể hiện sự thân thiện, hiếu khách",
          "Có 1 chi tiết thực tế về team",
          "Dùng ít nhất 1 mẫu câu mới học"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l2_u1_1",
        categoryVi: "Dùng sai đại từ khi đáp lại câu hỏi tuần trước / cuối tuần",
        incorrectEn: "My weekend is very happy, I go to coffee with friends.",
        correctEn: "My weekend was great; I went for coffee with friends.",
        naturalEn: "It was pretty chill—I grabbed coffee with some friends.",
        explanationVi: "Cuối tuần đã qua rồi nên phải dùng thì quá khứ ('was', 'went', 'grabbed').",
        fixExercise: {
          id: "ex_l2_u1_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Chuyển câu kể về cuối tuần sang thì quá khứ tự nhiên:",
          promptEn: "My weekend is good, I stay at home and watch movie.",
          expectedAnswer: "My weekend was good—I stayed home and watched a movie.",
          alternativeAnswers: ["It was great, I stayed home and watched a movie."],
          requiredKeywordGroups: [["was"], ["stayed", "watched", "grabbed"]],
          mechanicalVietlishExample: "My weekend is good, I stay at home and watch movie.",
          explanationVi: "Đổi 'is -> was', 'stay -> stayed', 'watch -> watched'."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l2_u1_qr1",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm từ phù hợp nhất:",
        promptEn: "Don't worry if you _____ on the new software—just ask me.",
        options: ["get stuck", "get sticky", "stop down", "fall out"],
        expectedAnswer: "get stuck",
        explanationVi: "'get stuck on something' = bị kẹt/bí ở phần nào đó."
      },
      {
        id: "ex_l2_u1_qr2",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 1 từ phù hợp:",
        promptEn: "Feel free to _____ me on Slack if you need the file.",
        expectedAnswer: "ping",
        alternativeAnswers: ["message", "text"],
        explanationVi: "'ping' là từ dân văn phòng dùng hàng ngày."
      },
      {
        id: "ex_l2_u1_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu chào đón:",
        orderingItems: ["How", "are you", "settling in", "so far?"],
        expectedAnswer: "How are you settling in so far?",
        explanationVi: "Mẫu câu hỏi thăm người mới cực tự nhiên."
      },
      {
        id: "ex_l2_u1_qr4",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn cách mở lời hay nhất sáng thứ Hai với đồng nghiệp:",
        promptEn: "You step into the elevator with a coworker on Monday morning:",
        options: [
          "Morning! How was your weekend?",
          "Where did you go yesterday and why?",
          "Did you finish all your KPIs?",
          "Hello colleague, are you tired?"
        ],
        expectedAnswer: "Morning! How was your weekend?",
        explanationVi: "Nhẹ nhàng, thân thiện và đúng văn hóa công sở."
      }
    ],
    finalChallenge: {
      id: "fc_l2_u1",
      scenarioVi: "Bạn gặp một đồng nghiệp mới từ chi nhánh khác vừa chuyển đến ngồi gần khu vực của bạn.",
      promptEn: "Welcome your new colleague, ask how they're settling in, share one helpful tip about your office, and invite them for lunch or coffee.",
      promptVi: "Chào đón đồng nghiệp mới, hỏi thăm việc làm quen, chia sẻ 1 mẹo hữu ích về văn phòng và rủ họ đi ăn trưa/uống cà phê.",
      targetDurationSec: 40,
      requiredCheckpointsVi: [
        "Chào đón bằng mẫu câu tự nhiên",
        "Hỏi thăm họ đang làm quen thế nào",
        "Đề nghị hỗ trợ ('ping me' / 'show you around')",
        "Mời đi ăn trưa hoặc cà phê"
      ],
      requiredKeywordGroups: [["welcome", "glad"], ["settling", "first", "going"], ["ping", "help", "show", "around"], ["lunch", "coffee", "catch up"]],
      recommendedExpressions: [
        "Welcome to the team! How are you settling in so far?",
        "Feel free to ping me anytime...",
        "I'll show you around the office..."
      ],
      sampleAnswerEn: "Hey, welcome to the team! How are you settling in so far? I know the first week can be a lot, so feel free to ping me anytime if you get stuck. Let's grab lunch later and I'll show you around the office!",
      sampleAnswerVi: "Chào bạn, chào mừng gia nhập đội! Bạn làm quen mọi thứ tới giờ ổn chứ? Tuần đầu thường nhiều thông tin, nên cứ nhắn mình bất cứ lúc nào nếu cần hỏi nhé. Lát tụi mình đi ăn trưa rồi mình dẫn bạn xem quanh văn phòng luôn!",
      selfCheckCriteriaVi: [
        "Ngữ điệu thân thiện, tự nhiên",
        "Không bị lặp 'Very good' hoặc sai thì quá khứ",
        "Hoàn thành đủ 4 ý mục tiêu"
      ]
    }
  },

  // 4. ELEMENTARY (451-550) — L2_U2_PLANS_FOOD
  {
    id: "L2_U2_PLANS_FOOD",
    topicId: "T_FOOD_PLANS",
    pillarId: "DAILY_COMMUNICATION",
    levelId: "ELEMENTARY",
    difficulty: 2,
    estimatedMinutes: 9,
    title: "Ordering Lunch, Making Plans & Directions",
    subtitleVi: "Gọi món, hỏi đường và rủ đồng nghiệp/bạn bè đi ăn trưa",
    learningObjectivesVi: [
      "Gọi đồ ăn/thức uống và hỏi đường lịch sự bằng 'Could I...' / 'Could you tell me...'",
      "Mời hẹn bạn bè hoặc đồng nghiệp và biết cách dời lịch khéo léo",
      "Hiểu và dùng thành thạo cụm chỉ đường ngắn gọn ngoài đời thực"
    ],
    realLifeScenarioVi: "Buổi trưa đi ăn cùng đồng nghiệp nước ngoài ở khu vực gần công ty và hẹn gặp nhau cuối tuần.",
    expectedSpeakingOutcomeVi: "Biết cách mời hẹn, hỏi đường tới quán ăn, gọi món và đổi lịch khi có việc bận.",
    warmUp: {
      situationVi: "Đã 12 giờ trưa, bạn muốn rủ đồng nghiệp nước ngoài đi ăn bún chả hoặc cà phê gần công ty.",
      openQuestionEn: "Hey, are you free for lunch right now? There's a great spot right around the corner.",
      openQuestionVi: "Này, bây giờ bạn có rảnh đi ăn trưa không? Có một quán ngon ngay góc đường bên kia.",
      sampleAnswerEn: "Sure, I'd love to! How far is it from here?",
      sampleAnswerVi: "Được chứ, mình rất sẵn lòng! Từ đây tới đó có xa không?",
      activationPromptsEn: [
        "Are you free for lunch?",
        "Could I get the...",
        "It's right across from..."
      ],
      miniDialogue: [
        { speaker: "Ben", english: "Where's that noodle place you mentioned?", vietnamese: "Quán mì bạn nhắc tới nằm ở đâu thế?" },
        { speaker: "Hoa", english: "Just go straight down this street and turn left at the traffic light.", vietnamese: "Cứ đi thẳng đường này rồi rẽ trái ở chỗ đèn đỏ là tới." }
      ]
    },
    expressions: [
      {
        id: "exp_l2_u2_1",
        english: "Could I get the grilled chicken salad with dressing on the side?",
        ipa: "/kʊd aɪ ɡet ðə ɡrɪld ˈtʃɪkɪn ˈsæləd wɪð ˈdresɪŋ ɑːn ðə saɪd/",
        vietnamese: "Cho mình gọi salad gà nướng, phần nước sốt để riêng nhé.",
        contextVi: "Gọi món ăn và yêu cầu chỉnh nhẹ theo sở thích một cách lịch sự.",
        exampleEn: "Could I get an iced tea with less sugar, please?",
        exampleVi: "Cho mình một ly trà đá ít đường nhé.",
        alternatives: [
          "I'll have the grilled chicken salad, please.",
          "Can I grab the chicken bowl, no onions?"
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Nối âm 'Could I' (/kʊdaɪ/), bật âm /d/ ở 'grilled'."
      },
      {
        id: "exp_l2_u2_2",
        english: "It's about a five-minute walk right across from the bank.",
        ipa: "/ɪts əˈbaʊt ə faɪv ˈmɪnɪt wɔːk raɪt əˈkrɔːs frʌm ðə bæŋk/",
        vietnamese: "Đi bộ khoảng 5 phút, nằm ngay đối diện ngân hàng.",
        contextVi: "Chỉ vị trí địa điểm cực kỳ dễ hình dung cho người đi bộ.",
        exampleEn: "The coffee shop is right next to the pharmacy, about two blocks down.",
        exampleVi: "Quán cà phê nằm ngay cạnh hiệu thuốc, đi xuống khoảng 2 dãy nhà.",
        alternatives: [
          "Go straight for two blocks, then turn right.",
          "It's right around the corner."
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Phát âm 'walk' (/wɔːk/) kéo dài nguyên âm /ɔː/ và rõ âm /k/."
      },
      {
        id: "exp_l2_u2_3",
        english: "Are you free to grab dinner around seven this Friday?",
        ipa: "/ɑːr ju friː tə ɡræb ˈdɪnər əˈraʊnd ˈsevən ðɪs ˈfraɪdeɪ/",
        vietnamese: "Thứ Sáu này tầm 7 giờ bạn có rảnh đi ăn tối không?",
        contextVi: "Câu rủ hẹn ngắn gọn, rõ ngày giờ để bạn bè dễ trả lời.",
        exampleEn: "Hey, are you free for coffee around three this afternoon?",
        exampleVi: "Này, chiều nay tầm 3 giờ bạn có rảnh đi uống cà phê không?",
        alternatives: [
          "Want to grab dinner on Friday night?",
          "Would you be up for dinner this Friday?"
        ],
        register: "INFORMAL",
        pronunciationTipVi: "Lên giọng nhẹ ở cuối câu hỏi Yes/No."
      },
      {
        id: "exp_l2_u2_4",
        english: "Something came up—could we push it back to tomorrow instead?",
        ipa: "/ˈsʌmθɪŋ keɪm ʌp kʊd wi pʊʃ ɪt bæk tə təˈmɑːroʊ ɪnˈsted/",
        vietnamese: "Có việc đột xuất rồi — mình dời sang ngày mai được không?",
        contextVi: "Xin dời lịch khéo léo kèm đề xuất thời gian thay thế ngay lập tức.",
        exampleEn: "I'm so sorry, something came up at work. Could we push lunch back by thirty minutes?",
        exampleVi: "Xin lỗi quá, chỗ làm có việc gấp. Mình lùi bữa trưa lại 30 phút được không?",
        alternatives: [
          "Would you mind if we rescheduled to tomorrow?",
          "Can we take a rain check and do tomorrow?"
        ],
        register: "NEUTRAL",
        pronunciationTipVi: "Âm /θ/ trong 'something', âm /ʃ/ trong 'push', nối 'push it' -> /pʊʃɪt/."
      }
    ],
    vocabulary: [
      {
        id: "voc_l2_u2_1",
        phrase: "around the corner",
        ipa: "/əˈraʊnd ðə ˈkɔːrnər/",
        meaningVi: "ngay gần đây (quanh góc phố)",
        exampleEn: "Don't call a taxi—the restaurant is right around the corner.",
        exampleVi: "Đừng gọi taxi — nhà hàng ở ngay góc phố gần đây thôi.",
        collocations: ["right around the corner", "just around the corner"],
        vietnameseMistakeVi: "Hay dịch 'very near here'; 'right around the corner' nghe tự nhiên hơn nhiều."
      },
      {
        id: "voc_l2_u2_2",
        phrase: "across from",
        ipa: "/əˈkrɔːs frʌm/",
        meaningVi: "ở phía đối diện",
        exampleEn: "Our office is across from the central park.",
        exampleVi: "Văn phòng tụi mình nằm đối diện công viên trung tâm.",
        collocations: ["right across from", "across the street from"],
        vietnameseMistakeVi: "Nhiều bạn nói 'opposite with'; đúng là 'across from' hoặc 'opposite' (không có with)."
      },
      {
        id: "voc_l2_u2_3",
        phrase: "for here or to go",
        ipa: "/fɔːr hɪr ɔːr tə ɡoʊ/",
        meaningVi: "dùng tại quán hay mang đi",
        exampleEn: "Could I get that to go, please?",
        exampleVi: "Cho mình mang đi nhé.",
        collocations: ["have it for here", "take it to go", "to-go order"],
        vietnameseMistakeVi: "Đừng nói 'take away home' hoặc 'eat in here'; nói gọn 'for here' hoặc 'to go'."
      },
      {
        id: "voc_l2_u2_4",
        phrase: "reschedule",
        ipa: "/ˌriːˈskedʒuːl/",
        meaningVi: "dời lịch, sắp xếp lại lịch",
        exampleEn: "Let's reschedule our coffee for Saturday afternoon.",
        exampleVi: "Mình dời buổi cà phê sang chiều thứ Bảy nhé.",
        collocations: ["reschedule to Friday", "reschedule a meeting", "need to reschedule"],
        vietnameseMistakeVi: "Phát âm Anh-Mỹ là /ˌriːˈskedʒuːl/ (nhấn ở 'ske-')."
      }
    ],
    modelDialogue: {
      contextVi: "Ben và Hoa hẹn nhau đi ăn trưa và ghé mua đồ uống trên đường về.",
      characters: ["Ben", "Hoa"],
      lines: [
        { speaker: "Hoa", english: "Hey Ben, are you free for lunch right now?", vietnamese: "Ê Ben, bây giờ bạn có rảnh đi ăn trưa không?" },
        { speaker: "Ben", english: "Yeah, I'm starving! Where are we heading?", vietnamese: "Có chứ, mình đói meo rồi! Tụi mình đi đâu thế?" },
        { speaker: "Hoa", english: "There's a great pho place right around the corner, across from the post office.", vietnamese: "Có quán phở ngon ngay góc phố, đối diện bưu điện ấy." },
        { speaker: "Ben", english: "Awesome, let's walk over. Oh, is my manager calling? Hold on a second...", vietnamese: "Tuyệt, đi bộ qua thôi. Ồ, sếp mình gọi hay sao ấy? Đợi mình một giây..." },
        { speaker: "Ben", english: "Sorry, something urgent came up. Could we push lunch back twenty minutes?", vietnamese: "Xin lỗi, có việc gấp phát sinh rồi. Mình lùi bữa trưa lại 20 phút được không?" },
        { speaker: "Hoa", english: "No worries at all! I'll grab a coffee first. Want me to order you anything to go?", vietnamese: "Không sao hết! Mình đi mua cà phê trước nhé. Có muốn mình gọi sẵn món gì mang về không?" },
        { speaker: "Ben", english: "Oh, yes please! Could I get an iced black coffee with no sugar?", vietnamese: "Ồ có chứ, cảm ơn nhiều! Cho mình ly cà phê đen đá không đường nhé?" }
      ],
      importantExpressions: [
        "right around the corner, across from...",
        "Could we push lunch back twenty minutes?",
        "Could I get an iced black coffee...?"
      ],
      naturalAlternatives: [
        "No worries at all -> Totally fine!",
        "I'm starving -> I'm really hungry"
      ],
      naturalnessNotesVi: [
        "Khi đồng nghiệp xin lỗi vì việc gấp, nói 'No worries at all!' rất thân thiện và xóa tan sự ngại ngùng."
      ]
    },
    listeningExercises: [
      {
        id: "ex_l2_u2_lis1",
        type: "LISTEN_AND_CHOOSE",
        instructionVi: "Nghe chỉ đường và chọn vị trí đúng của quán:",
        difficulty: 2,
        promptEn: "Where is the restaurant located?",
        audioTextEn: "Walk straight down this street for two blocks, turn left at the traffic light, and it's right across from the bank.",
        options: [
          "Two blocks straight, left at the light, across from the bank",
          "Turn right immediately, next to the school",
          "Behind the post office, 20 minutes by taxi",
          "On the fifth floor of the office building"
        ],
        expectedAnswer: "Two blocks straight, left at the light, across from the bank",
        explanationVi: "Chú ý 3 mốc: two blocks straight -> turn left -> across from the bank."
      },
      {
        id: "ex_l2_u2_lis2",
        type: "MULTIPLE_CHOICE",
        instructionVi: "Chọn cách gọi món lịch sự nhất tại quầy:",
        promptEn: "You want a chicken sandwich without cheese to take away:",
        options: [
          "Could I get a chicken sandwich, no cheese, to go please?",
          "Give me one chicken sandwich take away.",
          "I want chicken sandwich don't have cheese.",
          "Bring for me chicken sandwich."
        ],
        expectedAnswer: "Could I get a chicken sandwich, no cheese, to go please?",
        explanationVi: "Dùng 'Could I get...' + 'to go please' tự nhiên hơn 'Give me'."
      }
    ],
    speakingExercises: [
      {
        id: "ex_l2_u2_spk_a",
        type: "LISTEN_AND_REPEAT",
        practiceTag: "Practice A",
        instructionVi: "Nghe và lặp lại câu xin dời lịch nhẹ nhàng:",
        difficulty: 2,
        promptEn: "Something came up—could we push it back to tomorrow instead?",
        promptVi: "Có việc đột xuất rồi — mình dời sang ngày mai được không?",
        audioTextEn: "Something came up—could we push it back to tomorrow instead?",
        expectedAnswer: "Something came up—could we push it back to tomorrow instead?",
        explanationVi: "Nhấn ở 'came up', 'push it back', 'tomorrow'."
      },
      {
        id: "ex_l2_u2_spk_b",
        type: "READ_ALOUD",
        practiceTag: "Practice B",
        instructionVi: "Đọc to câu chỉ đường thật rõ ràng:",
        difficulty: 2,
        promptEn: "Just go straight for two blocks, and it's right across from the bank.",
        promptVi: "Cứ đi thẳng hai dãy nhà, quán nằm ngay đối diện ngân hàng.",
        audioTextEn: "Just go straight for two blocks, and it's right across from the bank.",
        expectedAnswer: "Just go straight for two blocks, and it's right across from the bank.",
        explanationVi: "Bật rõ /s/ cuối trong 'blocks' và /t/ ở 'straight'."
      },
      {
        id: "ex_l2_u2_spk_c",
        type: "TRANSLATION_PRACTICE",
        practiceTag: "Practice C",
        instructionVi: "Diễn đạt tình huống sau bằng tiếng Anh tự nhiên:",
        difficulty: 2,
        promptVi: "Cho mình gọi một ly latte đá ít đường, mang đi nhé.",
        expectedAnswer: "Could I get an iced latte with less sugar to go, please?",
        alternativeAnswers: [
          "Can I grab an iced latte, less sugar, to go please?",
          "I'd like an iced latte with less sugar to go."
        ],
        requiredKeywordGroups: [["could i", "can i", "i'd like", "get", "have"], ["latte", "coffee"], ["sugar"], ["to go", "take"]],
        mechanicalVietlishExample: "Give me one ice latte small sugar bring home.",
        explanationVi: "Tránh dùng 'Give me' và 'bring home' khi gọi đồ tại quán."
      },
      {
        id: "ex_l2_u2_spk_d",
        type: "QUESTION_AND_ANSWER",
        practiceTag: "Practice D",
        instructionVi: "Nghe câu rủ hẹn và trả lời theo cách tự nhiên (đồng ý hoặc đề xuất giờ khác):",
        difficulty: 2,
        promptEn: "Hey, are you free to grab dinner around seven tonight?",
        promptVi: "Này, tối nay tầm 7 giờ bạn có rảnh đi ăn tối không?",
        audioTextEn: "Hey, are you free to grab dinner around seven tonight?",
        expectedAnswer: "Seven works great for me! Let's meet at that new place across from the park.",
        alternativeAnswers: [
          "I'd love to, though seven is a bit early. Could we push it back to 7:30?",
          "Sorry, something came up tonight—could we do tomorrow instead?"
        ],
        requiredKeywordGroups: [["seven", "7", "sure", "love", "sorry", "push", "tomorrow", "instead"]],
        explanationVi: "Nếu bận nhớ đề xuất ngay mốc thời gian thay thế ('How about 7:30?' / 'tomorrow instead')."
      },
      {
        id: "ex_l2_u2_spk_e",
        type: "ROLE_PLAY",
        practiceTag: "Practice E",
        instructionVi: "Nhập vai chỉ đường cho đồng nghiệp nước ngoài và gọi món:",
        difficulty: 2,
        rolePlayRoleVi: "Bạn đồng nghiệp bản địa",
        rolePlayPartnerVi: "Tom (đồng nghiệp mới tới Việt Nam)",
        rolePlayObjectiveVi: "Chỉ đường tới quán ăn và gọi đồ uống giúp cả hai.",
        rolePlayTurns: [
          {
            partnerLineEn: "This street is huge! How do we get to the lunch spot from our office?",
            partnerLineVi: "Đường này lớn quá! Từ văn phòng mình đi tới quán ăn trưa kiểu gì?",
            learnerGoalVi: "Chỉ đường đơn giản (đi thẳng/rẽ trái/đối diện/khoảng mấy phút đi bộ).",
            suggestedEn: "It's super close—just a five-minute walk straight down this street, right across from the bank.",
            expectedKeywords: ["walk", "minutes", "straight", "left", "right", "across", "corner", "close"]
          },
          {
            partnerLineEn: "Awesome! We're at the counter now—what are you ordering?",
            partnerLineVi: "Tuyệt! Tới quầy rồi — bạn gọi món gì thế?",
            learnerGoalVi: "Gọi 1 món ăn hoặc đồ uống lịch sự với 'Could I get...'.",
            suggestedEn: "Could I get an iced coffee with less ice and a chicken banh mi to go, please?",
            expectedKeywords: ["could", "can", "get", "have", "please", "coffee", "chicken", "iced", "go"]
          }
        ],
        expectedAnswer: "It's a five-minute walk straight down, right across from the bank. Could I get an iced coffee, please?",
        requiredKeywordGroups: [["walk", "straight", "across", "corner"], ["could", "can", "get", "please"]]
      },
      {
        id: "ex_l2_u2_spk_f",
        type: "FREE_SPEAKING",
        practiceTag: "Practice F",
        instructionVi: "Nói 40 giây rủ một người bạn đi ăn cuối tuần và chỉ đường tới quán.",
        difficulty: 2,
        promptEn: "Invite a friend to your favorite lunch spot this weekend, tell them how to get there, and mention one dish you recommend.",
        promptVi: "Rủ một người bạn đi ăn cuối tuần ở quán bạn thích, chỉ đường ngắn gọn và gợi ý 1 món ngon.",
        suggestedStructureVi: [
          "1. Rủ hẹn: Are you free this Saturday around...?",
          "2. Giới thiệu quán & đường đi: There's a great place right across from...",
          "3. Món gợi ý: You should definitely try..."
        ],
        targetDurationSec: 40,
        expectedAnswer: "Hey! Are you free for lunch around twelve this Saturday? Let's try a great noodle spot right around the corner, across from the park. It's a five-minute walk from the station, and you should try their grilled pork noodles!",
        requiredKeywordGroups: [["free", "saturday", "sunday", "weekend", "lunch", "dinner"], ["walk", "across", "corner", "straight", "near"], ["try", "recommend", "dish", "food", "noodle", "coffee"]],
        scoringCriteriaVi: [
          "Có lời mời rõ thời gian",
          "Chỉ được vị trí quán tự nhiên",
          "Có gợi ý món ăn"
        ]
      }
    ],
    commonMistakes: [
      {
        id: "cm_l2_u2_1",
        categoryVi: "Ra lệnh bằng 'Give me' khi gọi đồ ăn",
        incorrectEn: "Give me one orange juice and bring me the menu.",
        correctEn: "Could I have an orange juice and the menu, please?",
        naturalEn: "Could I get an orange juice and take a quick look at the menu, please?",
        explanationVi: "'Give me...' nghe khá thô lỗ trong tiếng Anh. Luôn dùng 'Could I get...' hoặc 'Can I have...'.",
        fixExercise: {
          id: "ex_l2_u2_cm1",
          type: "ERROR_CORRECTION",
          instructionVi: "Đổi câu gọi món thô sau sang cách nói lịch sự:",
          promptEn: "Give me one black coffee no sugar.",
          expectedAnswer: "Could I get a black coffee with no sugar, please?",
          alternativeAnswers: ["Can I have a black coffee without sugar, please?"],
          requiredKeywordGroups: [["could", "can", "i'd like"], ["coffee"], ["sugar"], ["please"]],
          mechanicalVietlishExample: "Give me one black coffee no sugar.",
          explanationVi: "Thay 'Give me' bằng 'Could I get...' và thêm 'please'."
        }
      },
      {
        id: "cm_l2_u2_2",
        categoryVi: "Thừa giới từ 'with' sau 'opposite'",
        incorrectEn: "The cafe is opposite with the supermarket.",
        correctEn: "The cafe is opposite the supermarket.",
        naturalEn: "The cafe is right across from the supermarket.",
        explanationVi: "'opposite' không đi với 'with'; nếu muốn dùng giới từ thì nói 'across from'.",
        fixExercise: {
          id: "ex_l2_u2_cm2",
          type: "MULTIPLE_CHOICE",
          instructionVi: "Chọn câu chỉ vị trí đúng:",
          promptEn: "Which sentence is correct?",
          options: [
            "The restaurant is right across from the bank.",
            "The restaurant is opposite with the bank.",
            "The restaurant is near with the bank.",
            "The restaurant is across to the bank."
          ],
          expectedAnswer: "The restaurant is right across from the bank.",
          explanationVi: "Chuẩn là 'across from' hoặc 'opposite' (không kèm 'with')."
        }
      }
    ],
    quickReviewExercises: [
      {
        id: "ex_l2_u2_qr1",
        type: "FILL_IN_THE_BLANK",
        instructionVi: "Điền 2 từ chỉ vị trí đối diện:",
        promptEn: "Our office is right _____ _____ the central park.",
        expectedAnswer: "across from",
        alternativeAnswers: ["opposite to"],
        explanationVi: "'across from' = đối diện."
      },
      {
        id: "ex_l2_u2_qr2",
        type: "VOCABULARY_IN_CONTEXT",
        instructionVi: "Chọn cụm phù hợp khi muốn lùi lịch hẹn:",
        promptEn: "Sorry, something came up. Could we _____ the meeting to 3 PM?",
        options: ["reschedule", "repeat", "return", "remember"],
        expectedAnswer: "reschedule",
        explanationVi: "'reschedule' = dời lịch."
      },
      {
        id: "ex_l2_u2_qr3",
        type: "SENTENCE_ORDERING",
        instructionVi: "Sắp xếp câu gọi đồ uống chuẩn bản xứ:",
        orderingItems: ["Could", "I get", "an iced tea", "with less ice,", "please?"],
        expectedAnswer: "Could I get an iced tea with less ice, please?",
        explanationVi: "Mẫu câu dùng được ở mọi quán ăn/cà phê."
      },
      {
        id: "ex_l2_u2_qr4",
        type: "SITUATION_RESPONSE",
        instructionVi: "Trả lời nhanh khi nhân viên quán hỏi:",
        promptEn: "Cashier: 'Would you like that for here or to go?'",
        promptVi: "Bạn muốn mang đồ ăn về văn phòng ăn.",
        expectedAnswer: "To go, please!",
        alternativeAnswers: ["I'll take it to go, thanks."],
        requiredKeywordGroups: [["to go", "take"]],
        explanationVi: "Chỉ cần đáp ngắn gọn 'To go, please!'."
      }
    ],
    finalChallenge: {
      id: "fc_l2_u2",
      scenarioVi: "Bạn nhắn/gọi cho một đồng nghiệp để hẹn ăn tối, nhưng đột xuất phải lùi sang thứ Bảy và chỉ đường tới quán mới.",
      promptEn: "Politely reschedule tonight's dinner to Saturday, suggest a great spot with directions, and mention what you'll order.",
      promptVi: "Xin lỗi dời bữa tối nay sang thứ Bảy, gợi ý quán mới kèm chỉ đường ngắn và nói món bạn muốn gọi.",
      targetDurationSec: 40,
      requiredCheckpointsVi: [
        "Xin dời lịch khéo léo (something came up / push it back)",
        "Chốt ngày giờ mới (Saturday at...)",
        "Chỉ vị trí quán ăn (across from / around the corner)",
        "Nói món muốn thử"
      ],
      requiredKeywordGroups: [["sorry", "came up", "push", "reschedule"], ["saturday", "weekend"], ["across", "corner", "walk", "straight"], ["order", "try", "get"]],
      recommendedExpressions: [
        "Something came up—could we push it back to...?",
        "It's right around the corner, across from...",
        "Could I get...?"
      ],
      sampleAnswerEn: "Hey! I'm so sorry, something urgent came up at work tonight. Could we push dinner back to Saturday at seven instead? There's a great Thai spot right around the corner, across from the cinema—just a five-minute walk. I really want to get their spicy noodles!",
      sampleAnswerVi: "Ê bạn! Xin lỗi nhiều, tối nay chỗ làm có việc gấp đột xuất. Mình dời bữa tối sang 7 giờ thứ Bảy được không? Có quán Thái ngon ngay góc phố, đối diện rạp chiếu phim — đi bộ 5 phút thôi. Mình rất muốn gọi món mì cay ở đó!",
      selfCheckCriteriaVi: [
        "Có lý do + đề xuất lịch mới ngay",
        "Chỉ đường ngắn gọn dễ hiểu",
        "Không dùng 'Give me' hay 'opposite with'"
      ]
    }
  }
];
