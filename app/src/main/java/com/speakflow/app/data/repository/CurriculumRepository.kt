package com.speakflow.app.data.repository

import com.speakflow.app.data.model.DialogueTurn
import com.speakflow.app.data.model.DifficultyLevel
import com.speakflow.app.data.model.FreeChatPersona
import com.speakflow.app.data.model.PracticePhrase
import com.speakflow.app.data.model.ScenarioCategory
import com.speakflow.app.data.model.SpeakingScenario

/**
 * Curated offline curriculum focused on fluent, natural spoken English
 * across Daily Life and Workplace / Office scenarios.
 */
object CurriculumRepository {

    /** Tình huống viết sẵn trong code. Gói tình huống mở rộng nạp từ assets (xem [ScenarioPackRepository]). */
    private val builtInScenarios: List<SpeakingScenario> = listOf(
        // ==================== DAILY LIFE ====================
        SpeakingScenario(
            id = "daily_coffee",
            title = "Coffee Shop & Small Talk",
            subtitleVi = "Gọi đồ uống tự nhiên, nối âm & trò chuyện ngắn",
            category = ScenarioCategory.DAILY_LIFE,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 5,
            partnerRole = "Friendly Barista",
            contextVi = "Bạn ghé quán cà phê buổi sáng. Luyện cách gọi đồ tự nhiên kiểu bản xứ (dùng \"Could I get...\" thay vì \"Give me...\") và bắt chuyện ngắn.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "coffee_1",
                    english = "Could I get an iced oat latte with a little less ice, please?",
                    ipa = "/kʊd aɪ ɡet ən aɪst oʊt ˈlɑːteɪ wɪð ə ˈlɪtəl les aɪs pliːz/",
                    vietnameseMeaning = "Cho mình một ly latte sữa yến mạch đá, ít đá một chút nhé?",
                    naturalNote = "Người bản xứ rất hay dùng \"Could I get...\" hoặc \"Can I grab...\" thay cho \"I want to buy...\".",
                    linkedSpeechTip = "Nối âm: \"Could I\" -> /kʊdaɪ/, \"get an\" -> /ɡetən/, \"iced oat\" -> bật nhẹ âm /t/ ở iced.",
                    focusWords = listOf("iced", "latte", "with", "please")
                ),
                PracticePhrase(
                    id = "coffee_2",
                    english = "Actually, I'll have it to go. It's been a pretty hectic morning.",
                    ipa = "/ˈæktʃuəli aɪl hæv ɪt tə ɡoʊ ɪts bɪn ə ˈprɪti ˈhektɪk ˈmɔːrnɪŋ/",
                    vietnameseMeaning = "À thôi, cho mình mang đi nhé. Sáng nay hơi tất bật một chút.",
                    naturalNote = "\"to go\" (Anh-Mỹ) / \"takeaway\" (Anh-Anh). \"hectic\" tự nhiên hơn \"very busy\".",
                    linkedSpeechTip = "Nối âm: \"have it\" -> /hævɪt/, \"It's been\" -> bật rõ âm /s/ ở \"It's\".",
                    focusWords = listOf("actually", "pretty", "morning")
                ),
                PracticePhrase(
                    id = "coffee_3",
                    english = "Thanks so much! Hope you have a great rest of your day.",
                    ipa = "/θæŋks soʊ mʌtʃ hoʊp ju hæv ə ɡreɪt rest əv jʊr deɪ/",
                    vietnameseMeaning = "Cảm ơn nhiều nhé! Chúc bạn phần còn lại của ngày thật vui.",
                    naturalNote = "\"Have a great rest of your day\" là câu chào tạm biệt cực kỳ tự nhiên và thân thiện.",
                    linkedSpeechTip = "Chú ý âm /θ/ và đuôi /ks/ trong \"Thanks\", âm /tʃ/ tròn môi trong \"much\".",
                    focusWords = listOf("thanks", "much", "great")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "coffee_t1",
                    aiPrompt = "Hey there! Morning! What can I get started for you today?",
                    aiPromptVi = "Chào bạn! Chào buổi sáng! Hôm nay bạn muốn gọi món gì nhỉ?",
                    suggestedNaturalResponse = "Hey! Could I get a medium iced latte with less ice, please?",
                    alternativeNaturalResponse = "Hi there! Can I grab an iced coffee to go, please?",
                    expectedKeywords = listOf("coffee", "latte", "iced", "please", "get", "tea", "cup"),
                    naturalUpgradeTip = "Mẹo: Bắt đầu bằng \"Could I get...\" hoặc \"Can I grab...\" sẽ nghe mềm mại và tự nhiên hơn nhiều so với \"I want\"."
                ),
                DialogueTurn(
                    id = "coffee_t2",
                    aiPrompt = "Sure thing! Would you like that for here or to go? And any pastries to go with it?",
                    aiPromptVi = "Được ngay! Bạn dùng tại quán hay mang đi? Có muốn gọi thêm bánh ngọt không?",
                    suggestedNaturalResponse = "I'll take it to go, thanks. Just the coffee for me today.",
                    alternativeNaturalResponse = "To go, please. I'm actually good on food, thank you.",
                    expectedKeywords = listOf("go", "here", "thanks", "just", "no", "yes", "pastry"),
                    naturalUpgradeTip = "Mẹo: Khi từ chối lịch sự, nói \"I'm good, thanks\" hoặc \"Just the coffee for me\" nghe rất bản xứ."
                ),
                DialogueTurn(
                    id = "coffee_t3",
                    aiPrompt = "Got it! That'll be five fifty. Busy day ahead of you?",
                    aiPromptVi = "Ok! Của bạn hết 5 đô rưỡi nhé. Hôm nay bạn có lịch bận rộn không?",
                    suggestedNaturalResponse = "Yeah, I've got back-to-back meetings all morning, so I definitely need this!",
                    alternativeNaturalResponse = "A little bit, yeah. Just trying to get through the morning!",
                    expectedKeywords = listOf("busy", "work", "meeting", "morning", "day", "yeah", "definitely"),
                    naturalUpgradeTip = "Mẹo: Dùng \"back-to-back meetings\" (họp liên tiếp) để diễn tả sáng bận rộn cực tự nhiên."
                )
            ),
            freeTalkPromptEn = "Describe your ideal morning coffee routine and how you like to start a productive day.",
            freeTalkPromptVi = "Kể trong 60 giây về thói quen uống cà phê buổi sáng của bạn và cách bạn bắt đầu một ngày năng suất.",
            keyExpressions = listOf(
                "Could I get...?" to "Cho mình gọi... (tự nhiên nhất)",
                "For here or to go?" to "Uống tại quán hay mang đi?",
                "I'm good, thanks" to "Mình ổn rồi, cảm ơn (từ chối khéo)"
            )
        ),

        SpeakingScenario(
            id = "daily_reschedule",
            title = "Making Plans & Rescheduling",
            subtitleVi = "Hẹn đi chơi, đổi lịch khéo léo & gợi ý khung giờ mới",
            category = ScenarioCategory.DAILY_LIFE,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 6,
            partnerRole = "Close Friend (Alex)",
            contextVi = "Bạn có hẹn ăn tối với bạn thân nhưng đột xuất bận việc. Luyện cách xin dời lịch thật chân thành, tự nhiên mà không gây khó xử.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "plan_1",
                    english = "Hey, would you mind if we pushed dinner back to Saturday instead?",
                    ipa = "/heɪ wʊd ju maɪnd ɪf wi pʊʃt ˈdɪnər bæk tə ˈsætərdeɪ ɪnˈsted/",
                    vietnameseMeaning = "Này, bạn có phiền nếu mình dời bữa tối sang thứ Bảy không?",
                    naturalNote = "\"push something back\" = dời lịch sang muộn hơn — cụm từ cực kỳ hay dùng cả đời thường lẫn công sở.",
                    linkedSpeechTip = "Bật âm /t/ cuối ở \"pushed\" (/pʊʃt/) và nối \"mind if\" -> /maɪndɪf/.",
                    focusWords = listOf("would", "pushed", "saturday", "instead")
                ),
                PracticePhrase(
                    id = "plan_2",
                    english = "Something urgent just came up at work, and I really don't want to rush our catch-up.",
                    ipa = "/ˈsʌmθɪŋ ˈɜːrdʒənt dʒʌst keɪm ʌp æt wɜːrk ænd aɪ ˈrɪəli doʊnt wɑːnt tə rʌʃ aʊər ˈkætʃʌp/",
                    vietnameseMeaning = "Chỗ làm vừa có việc gấp đột xuất, mà mình không muốn cuộc hẹn của tụi mình bị vội vàng.",
                    naturalNote = "\"something came up\" = có việc đột xuất phát sinh; \"catch-up\" = buổi gặp gỡ trò chuyện.",
                    linkedSpeechTip = "Âm /θ/ trong \"something\", âm /tʃ/ trong \"catch-up\".",
                    focusWords = listOf("something", "urgent", "work", "catch")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "plan_t1",
                    aiPrompt = "Hey! Are we still on for dinner tonight around seven?",
                    aiPromptVi = "Ê! Tối nay khoảng 7 giờ tụi mình vẫn đi ăn tối chứ?",
                    suggestedNaturalResponse = "Hey, I'm so sorry, something came up at work. Could we take a rain check and do Saturday instead?",
                    alternativeNaturalResponse = "Actually, would you mind if we rescheduled to Saturday? I'm stuck at the office.",
                    expectedKeywords = listOf("sorry", "reschedule", "saturday", "work", "busy", "instead", "rain"),
                    naturalUpgradeTip = "Mẹo: \"take a rain check\" là thành ngữ bản xứ cực hay để hẹn dịp khác một cách thân thiện."
                ),
                DialogueTurn(
                    id = "plan_t2",
                    aiPrompt = "No worries at all! Saturday works for me. What kind of food are you in the mood for?",
                    aiPromptVi = "Không sao đâu! Thứ Bảy mình rảnh. Bạn đang thèm ăn món gì nè?",
                    suggestedNaturalResponse = "I'm really craving Thai food, or we could try that new ramen place downtown.",
                    alternativeNaturalResponse = "Honestly, I'm down for anything—maybe Japanese or Italian?",
                    expectedKeywords = listOf("food", "craving", "down", "try", "place", "japanese", "thai", "anything"),
                    naturalUpgradeTip = "Mẹo: Dùng \"I'm craving...\" (mình đang thèm...) hoặc \"I'm down for...\" (mình rất hào hứng với...)."
                )
            ),
            freeTalkPromptEn = "Talk about a time your weekend plans changed unexpectedly and what you ended up doing instead.",
            freeTalkPromptVi = "Kể về một lần kế hoạch cuối tuần bị thay đổi bất ngờ và bạn đã làm gì thay thế.",
            keyExpressions = listOf(
                "Are we still on for...?" to "Tụi mình vẫn giữ lịch... chứ?",
                "Something came up" to "Có việc đột xuất phát sinh",
                "Take a rain check" to "Hẹn dịp khác nhé"
            )
        ),

        SpeakingScenario(
            id = "daily_opinions",
            title = "Storytelling & Opinions",
            subtitleVi = "Kể chuyện cuốn hút, nêu quan điểm & dùng từ nối tự nhiên",
            category = ScenarioCategory.DAILY_LIFE,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 6,
            partnerRole = "New Friend at a Meetup",
            contextVi = "Luyện cách mở rộng câu trả lời thay vì chỉ nói \"Yes/No\", sử dụng các cụm chuyển ý tự nhiên như \"To be honest\", \"On the flip side\".",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "op_1",
                    english = "Honestly, I thought it was a bit overhyped at first, but it totally grew on me.",
                    ipa = "/ˈɑːnɪstli aɪ θɔːt ɪt wʌz ə bɪt ˌoʊvərˈhaɪpt æt fɜːrst bʌt ɪt ˈtoʊtəli ɡruː ɑːn mi/",
                    vietnameseMeaning = "Thật lòng thì ban đầu mình thấy nó hơi bị thổi phồng, nhưng dần dần lại rất thích.",
                    naturalNote = "\"grow on someone\" = dần dần khiến ai đó thích thú — cách diễn đạt cực kỳ tự nhiên!",
                    linkedSpeechTip = "Chữ \"h\" câm trong \"Honestly\" (/ˈɑːnɪstli/), bật âm /θ/ trong \"thought\".",
                    focusWords = listOf("honestly", "thought", "first")
                ),
                PracticePhrase(
                    id = "op_2",
                    english = "To be fair, working remotely saves a ton of time, though I do miss the office energy.",
                    ipa = "/tə bi fer ˈwɜːrkɪŋ rɪˈmoʊtli seɪvz ə tʌn əv taɪm ðoʊ aɪ duː mɪs ði ˈɔːfɪs ˈenərdʒi/",
                    vietnameseMeaning = "Công bằng mà nói, làm việc từ xa tiết kiệm rất nhiều thời gian, dù mình cũng nhớ không khí văn phòng.",
                    naturalNote = "Dùng \"To be fair...\" và \"though\" ở giữa câu để thể hiện góc nhìn đa chiều tự nhiên.",
                    linkedSpeechTip = "Bật âm /z/ ở \"saves\" và âm /ð/ rung cổ họng trong \"though\".",
                    focusWords = listOf("working", "though", "office")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "op_t1",
                    aiPrompt = "So, what do you think about remote work versus going into the office every day?",
                    aiPromptVi = "Bạn nghĩ sao về làm việc từ xa so với việc lên văn phòng mỗi ngày?",
                    suggestedNaturalResponse = "Honestly, I prefer a hybrid setup. Working from home helps me focus, though I enjoy seeing teammates in person.",
                    alternativeNaturalResponse = "To be fair, both have pros and cons, but saving commute time makes a huge difference for me.",
                    expectedKeywords = listOf("remote", "office", "hybrid", "home", "focus", "time", "prefer", "team"),
                    naturalUpgradeTip = "Mẹo: Mở đầu bằng \"Honestly,\" hoặc \"Personally, I lean towards...\" để câu nói có nhịp thở tự nhiên."
                ),
                DialogueTurn(
                    id = "op_t2",
                    aiPrompt = "Totally makes sense! How do you usually unwind after a long week?",
                    aiPromptVi = "Rất hợp lý! Cuối tuần sau một tuần làm việc dài bạn thường thư giãn kiểu gì?",
                    suggestedNaturalResponse = "Usually I grab coffee with friends or go for a run to clear my head.",
                    alternativeNaturalResponse = "I'm a big fan of staying in, cooking something nice, and catching up on a good series.",
                    expectedKeywords = listOf("coffee", "friends", "relax", "movie", "run", "gym", "cook", "music", "read"),
                    naturalUpgradeTip = "Mẹo: \"clear my head\" (giải tỏa đầu óc) và \"unwind\" (thư giãn) là từ vựng giao tiếp cực đắt giá."
                )
            ),
            freeTalkPromptEn = "Share your honest opinion: does technology make our daily communication better or more stressful? Give a real example.",
            freeTalkPromptVi = "Nêu quan điểm thật của bạn: công nghệ giúp giao tiếp hàng ngày tốt hơn hay áp lực hơn? Cho một ví dụ thực tế.",
            keyExpressions = listOf(
                "To be fair, ..." to "Công bằng mà nói thì...",
                "It grew on me" to "Dần dần mình thấy thích nó",
                "Clear my head" to "Giải tỏa đầu óc"
            )
        ),

        // ==================== WORKPLACE & OFFICE ====================
        SpeakingScenario(
            id = "work_standup",
            title = "Daily Standup & Status Update",
            subtitleVi = "Báo cáo tiến độ ngắn gọn, rõ ràng & nêu vướng mắc (blockers)",
            category = ScenarioCategory.WORKPLACE,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 5,
            partnerRole = "Engineering / Product Lead",
            contextVi = "Họp đầu ngày 15 phút với team quốc tế. Luyện cấu trúc báo cáo gọn: Đã làm gì -> Hôm nay làm gì -> Có vướng mắc (blocker) nào không.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "standup_1",
                    english = "Yesterday I wrapped up the client report, and today I'm focusing on the Q3 presentation.",
                    ipa = "/ˈjestərdeɪ aɪ ræpt ʌp ðə ˈklaɪənt rɪˈpɔːrt ænd təˈdeɪ aɪm ˈfoʊkəsɪŋ ɑːn ðə kjuː θriː ˌprezənˈteɪʃən/",
                    vietnameseMeaning = "Hôm qua mình đã hoàn tất báo cáo khách hàng, hôm nay mình tập trung vào bài thuyết trình quý 3.",
                    naturalNote = "\"wrap up\" = hoàn tất, chốt gọn (tự nhiên và chuyên nghiệp hơn \"finish\" lặp đi lặp lại).",
                    linkedSpeechTip = "Bật âm /t/ ở \"wrapped\" (/ræpt/) nối sang \"up\" -> /ræptʌp/. Nhấn âm tiết 3 của \"presen-TA-tion\".",
                    focusWords = listOf("yesterday", "wrapped", "client", "presentation")
                ),
                PracticePhrase(
                    id = "standup_2",
                    english = "No major blockers on my end, though I'm waiting on feedback from the design team.",
                    ipa = "/noʊ ˈmeɪdʒər ˈblɑːkərz ɑːn maɪ end ðoʊ aɪm ˈweɪtɪŋ ɑːn ˈfiːdbæk frʌm ðə dɪˈzaɪn tiːm/",
                    vietnameseMeaning = "Phía mình không có vướng mắc lớn, chỉ đang đợi phản hồi từ team thiết kế thôi.",
                    naturalNote = "\"on my end\" = về phía tôi — cụm từ cực kỳ phổ biến trong các cuộc họp công sở.",
                    linkedSpeechTip = "Bật đuôi /z/ ở \"blockers\", âm /ð/ ở \"though\", âm /k/ ở cuối \"feedback\".",
                    focusWords = listOf("blockers", "though", "feedback")
                ),
                PracticePhrase(
                    id = "standup_3",
                    english = "We're still on track to hit Friday's deadline as long as the review goes smoothly.",
                    ipa = "/wɪr stɪl ɑːn træk tə hɪt ˈfraɪdeɪz ˈdedlaɪn æz lɔːŋ æz ðə rɪˈvjuː ɡoʊz ˈsmuːðli/",
                    vietnameseMeaning = "Tụi mình vẫn đúng tiến độ cho deadline thứ Sáu miễn là bước duyệt diễn ra suôn sẻ.",
                    naturalNote = "\"on track\" = đúng tiến độ; \"as long as\" = miễn là.",
                    linkedSpeechTip = "Chú ý cụm phụ âm /tr/ trong \"track\" và âm /ð/ trong \"smoothly\".",
                    focusWords = listOf("still", "deadline", "review")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "st_t1",
                    aiPrompt = "Morning everyone! Let's do a quick round. How are things looking on your side today?",
                    aiPromptVi = "Chào buổi sáng mọi người! Mình điểm qua tiến độ nhanh nhé. Phía bạn hôm nay thế nào rồi?",
                    suggestedNaturalResponse = "Morning! Yesterday I wrapped up the main feature, and today I'm testing edge cases before the release.",
                    alternativeNaturalResponse = "Hey team, I finished the draft yesterday and today I'm finalizing the numbers for Friday's review.",
                    expectedKeywords = listOf("yesterday", "today", "working", "finished", "wrapped", "focus", "testing", "report"),
                    naturalUpgradeTip = "Mẹo: Giữ nhịp báo cáo trong 2–3 câu rõ ràng: Yesterday... / Today... / On track for..."
                ),
                DialogueTurn(
                    id = "st_t2",
                    aiPrompt = "Sounds solid! Any blockers or anything you need support with from the team?",
                    aiPromptVi = "Nghe ổn đấy! Bạn có gặp vướng mắc gì hay cần team hỗ trợ thêm không?",
                    suggestedNaturalResponse = "No major blockers on my end, just waiting for Sarah to sign off on the final copy.",
                    alternativeNaturalResponse = "Actually, I could use a quick five-minute sync with Alex right after this call.",
                    expectedKeywords = listOf("blocker", "blockers", "waiting", "sync", "help", "support", "no", "end", "feedback"),
                    naturalUpgradeTip = "Mẹo: Dùng \"a quick sync\" (trao đổi nhanh) thay vì \"a meeting\" khi chỉ cần hỏi 5 phút."
                )
            ),
            freeTalkPromptEn = "Give a realistic 60-second daily standup update about a project you're currently working on, including one small risk and how you'll handle it.",
            freeTalkPromptVi = "Thực hành báo cáo standup 60 giây về một công việc bạn đang làm, kèm 1 rủi ro nhỏ và cách bạn xử lý.",
            keyExpressions = listOf(
                "Wrap up" to "Hoàn tất gọn gàng",
                "On my end" to "Về phía tôi",
                "On track to hit the deadline" to "Đúng tiến độ để kịp hạn"
            )
        ),

        SpeakingScenario(
            id = "work_deadline",
            title = "Negotiating Deadlines & Pushback",
            subtitleVi = "Từ chối khéo, đàm phán deadline & ưu tiên công việc chuyên nghiệp",
            category = ScenarioCategory.WORKPLACE,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 7,
            partnerRole = "Project Manager",
            contextVi = "Sếp hoặc PM giao thêm việc gấp khi lịch bạn đã kín. Luyện cách từ chối chuyên nghiệp, đề xuất giải pháp thay thế (trade-off) thay vì chỉ nói \"I can't\".",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "dl_1",
                    english = "I'd love to help with this, though my plate is pretty full until Thursday.",
                    ipa = "/aɪd lʌv tə help wɪð ðɪs ðoʊ maɪ pleɪt ɪz ˈprɪti fʊl ənˈtɪl ˈθɜːrzdeɪ/",
                    vietnameseMeaning = "Mình rất muốn hỗ trợ việc này, tuy nhiên lịch của mình khá kín cho đến thứ Năm.",
                    naturalNote = "\"my plate is pretty full\" = công việc đang kín lịch — nghe chuyên nghiệp và mềm hơn nhiều so với \"I'm too busy\".",
                    linkedSpeechTip = "Phân biệt 3 âm TH liền nhau: \"with\" (/ð/), \"this\" (/ð/), \"though\" (/ð/) và \"Thursday\" (/θ/).",
                    focusWords = listOf("with", "this", "though", "thursday")
                ),
                PracticePhrase(
                    id = "dl_2",
                    english = "If this is top priority, which of my current tasks would you like me to deprioritize?",
                    ipa = "/ɪf ðɪs ɪz tɑːp praɪˈɔːrəti wɪtʃ əv maɪ ˈkɜːrənt tæsks wʊd ju laɪk mi tə ˌdiːpraɪˈɔːrətaɪz/",
                    vietnameseMeaning = "Nếu đây là ưu tiên hàng đầu, anh/chị muốn em lùi đầu việc hiện tại nào lại ạ?",
                    naturalNote = "Câu hỏi \"vàng\" nơi công sở: không từ chối thẳng mà chuyển quyền chọn ưu tiên lại cho sếp.",
                    linkedSpeechTip = "Bật rõ cụm cuối /sks/ trong \"tasks\" và nhấn trọng âm đúng ở \"pri-OR-ity\".",
                    focusWords = listOf("priority", "current", "tasks", "would")
                ),
                PracticePhrase(
                    id = "dl_3",
                    english = "To keep the quality high, a more realistic timeline would be next Tuesday.",
                    ipa = "/tə kiːp ðə ˈkwɑːləti haɪ ə mɔːr ˌriːəˈlɪstɪk ˈtaɪmlaɪn wʊd bi nekst ˈtuːzdeɪ/",
                    vietnameseMeaning = "Để đảm bảo chất lượng tốt, mốc thời gian khả thi hơn sẽ là thứ Ba tuần sau.",
                    naturalNote = "Gắn lý do vào \"quality\" giúp lời đàm phán mang tính xây dựng cao.",
                    linkedSpeechTip = "Chú ý âm /kw/ trong \"quality\" và đuôi /kst/ trong \"next\".",
                    focusWords = listOf("quality", "realistic", "timeline", "next")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "dl_t1",
                    aiPrompt = "Hey, quick favor — the client just asked for a revised proposal. Any chance you could turn it around by tomorrow morning?",
                    aiPromptVi = "Này, nhờ chút nhé — khách hàng vừa yêu cầu chỉnh lại bản đề xuất. Bạn có kịp xử lý xong vào sáng mai không?",
                    suggestedNaturalResponse = "I'd love to help, though my plate is pretty full with the Q3 report. If this is urgent, should I pause the report to focus on the proposal?",
                    alternativeNaturalResponse = "Tomorrow morning is a bit tight given my current workload. Could we aim for Thursday afternoon instead?",
                    expectedKeywords = listOf("full", "priority", "tight", "workload", "thursday", "tomorrow", "instead", "pause", "realistic"),
                    naturalUpgradeTip = "Mẹo: Tránh nói cộc lốc \"No, I can't\". Hãy dùng công thức: Ghi nhận + Nêu thực tế + Đề xuất phương án (trade-off)."
                ),
                DialogueTurn(
                    id = "dl_t2",
                    aiPrompt = "Good point. Let's keep the Q3 report on track. Would Thursday at 3 PM be realistic for the revised proposal?",
                    aiPromptVi = "Hợp lý đấy. Vậy giữ đúng tiến độ báo cáo Q3 nhé. 3 giờ chiều thứ Năm cho bản đề xuất chỉnh sửa có khả thi không?",
                    suggestedNaturalResponse = "Thursday at 3 PM works much better. I'll send you a quick draft by noon so we have time to review.",
                    alternativeNaturalResponse = "Yes, that's definitely doable. I'll keep you posted if anything shifts.",
                    expectedKeywords = listOf("works", "doable", "thursday", "draft", "review", "definitely", "posted", "send"),
                    naturalUpgradeTip = "Mẹo: \"That's definitely doable\" và \"I'll keep you posted\" giúp bạn trông cực kỳ chủ động và đáng tin cậy."
                )
            ),
            freeTalkPromptEn = "Explain to your manager why a requested deadline is too tight, propose a realistic alternative, and explain how you'll protect quality.",
            freeTalkPromptVi = "Trình bày với quản lý trong 60 giây lý do một deadline đang quá gấp, đề xuất mốc khả thi và cách đảm bảo chất lượng.",
            keyExpressions = listOf(
                "My plate is pretty full" to "Lịch làm việc của mình đang kín",
                "That's a bit tight" to "Mốc thời gian đó hơi gấp",
                "I'll keep you posted" to "Mình sẽ cập nhật tiến độ cho bạn"
            )
        ),

        SpeakingScenario(
            id = "work_meetings",
            title = "Speaking Up in Meetings",
            subtitleVi = "Xin phép phát biểu, làm rõ ý & chốt hành động trong cuộc họp",
            category = ScenarioCategory.WORKPLACE,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 6,
            partnerRole = "Senior Colleague (David)",
            contextVi = "Cuộc họp thảo luận nhanh với đồng nghiệp nước ngoài. Luyện cách chen lời lịch sự, đồng tình/phản biện mềm mại và tóm tắt chốt ý.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "mt_1",
                    english = "Sorry to jump in, could I quickly clarify one point before we move on?",
                    ipa = "/ˈsɑːri tə dʒʌmp ɪn kʊd aɪ ˈkwɪkli ˈklærəfaɪ wʌn pɔɪnt bɪˈfɔːr wi muːv ɑːn/",
                    vietnameseMeaning = "Xin lỗi vì ngắt lời, mình làm rõ nhanh một điểm trước khi chuyển mục được không?",
                    naturalNote = "\"Sorry to jump in\" là cách xin phát biểu tự nhiên nhất trong họp online (Zoom/Meet).",
                    linkedSpeechTip = "Nối âm: \"jump in\" -> /dʒʌmpɪn/, \"move on\" -> /muːvɑːn/.",
                    focusWords = listOf("quick", "clarify", "point")
                ),
                PracticePhrase(
                    id = "mt_2",
                    english = "Building on what Sarah said, I think we should align on the scope first.",
                    ipa = "/ˈbɪldɪŋ ɑːn wʌt ˈserə sed aɪ θɪŋk wi ʃʊd əˈlaɪn ɑːn ðə skoʊp fɜːrst/",
                    vietnameseMeaning = "Tiếp nối ý của Sarah, mình nghĩ tụi mình nên thống nhất phạm vi công việc trước.",
                    naturalNote = "\"Building on what [Name] said\" giúp ghi nhận đồng nghiệp và chuyển sang ý của bạn cực mượt.",
                    linkedSpeechTip = "Âm /θ/ trong \"think\", âm /ʃ/ trong \"should\", bật đuôi /p/ ở \"scope\".",
                    focusWords = listOf("think", "should", "scope", "first")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "mt_t1",
                    aiPrompt = "So I'm thinking we launch the new onboarding flow next Monday without waiting for the analytics update. Thoughts?",
                    aiPromptVi = "Mình đang nghĩ tuần sau thứ Hai ra mắt luồng onboarding mới luôn mà không chờ bản cập nhật đo lường. Mọi người thấy sao?",
                    suggestedNaturalResponse = "I see where you're coming from, though launching without analytics might make it hard to measure impact.",
                    alternativeNaturalResponse = "That's a fair point, but could we at least add basic tracking before Monday so we aren't flying blind?",
                    expectedKeywords = listOf("point", "analytics", "measure", "impact", "data", "risk", "wait", "tracking", "though"),
                    naturalUpgradeTip = "Mẹo: Dùng \"I see where you're coming from, though...\" để phản biện khéo mà không gây đối đầu."
                ),
                DialogueTurn(
                    id = "mt_t2",
                    aiPrompt = "Fair enough! So just to make sure we're aligned, what are our next action items?",
                    aiPromptVi = "Hợp lý! Vậy để chắc chắn tụi mình thống nhất, các đầu việc tiếp theo là gì nhỉ?",
                    suggestedNaturalResponse = "To wrap up, I'll add the basic tracking by Thursday, and you can share the launch checklist with the team.",
                    alternativeNaturalResponse = "Let's recap: we'll hold launch until Wednesday and double-check the key metrics first.",
                    expectedKeywords = listOf("wrap", "recap", "share", "send", "thursday", "launch", "check", "action", "team"),
                    naturalUpgradeTip = "Mẹo: Chốt họp bằng \"To wrap up...\" hoặc \"Just to recap...\" tạo ấn tượng tư duy lãnh đạo rất rõ nét."
                )
            ),
            freeTalkPromptEn = "Summarize a decision made in a recent meeting you attended, who owns the next steps, and what the timeline is.",
            freeTalkPromptVi = "Tóm tắt trong 60 giây một quyết định trong cuộc họp gần đây, ai phụ trách bước tiếp theo và mốc thời gian.",
            keyExpressions = listOf(
                "Sorry to jump in" to "Xin phép ngắt lời một chút",
                "I see where you're coming from" to "Mình hiểu góc nhìn của bạn",
                "Just to make sure we're aligned" to "Để chắc chắn tụi mình hiểu thống nhất"
            )
        ),

        SpeakingScenario(
            id = "work_interview",
            title = "Job Interview & Self-Pitch",
            subtitleVi = "Giới thiệu bản thân ấn tượng, trả lời theo mô hình STAR tự tin",
            category = ScenarioCategory.WORKPLACE,
            level = DifficultyLevel.C1_EXECUTIVE,
            estimatedMinutes = 7,
            partnerRole = "Hiring Manager",
            contextVi = "Phỏng vấn bằng tiếng Anh cho vị trí mơ ước. Luyện cách giới thiệu súc tích (Hiện tại -> Thành tựu -> Vì sao phù hợp) với ngữ điệu tự tin.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "int_1",
                    english = "I've spent the past four years leading cross-functional projects and improving team efficiency.",
                    ipa = "/aɪv spent ðə pæst fɔːr jɪrz ˈliːdɪŋ krɔːs ˈfʌŋkʃənəl ˈprɑːdʒekts ænd ɪmˈpruːvɪŋ tiːm ɪˈfɪʃənsi/",
                    vietnameseMeaning = "Tôi đã có 4 năm dẫn dắt các dự án liên phòng ban và cải thiện hiệu suất đội nhóm.",
                    naturalNote = "Bắt đầu bằng con số cụ thể + động từ mạnh (leading, improving, scaling) nghe rất thuyết phục.",
                    linkedSpeechTip = "Bật rõ đuôi /ts/ trong \"projects\" và âm /ʃ/ trong \"efficiency\".",
                    focusWords = listOf("projects", "improve", "efficiency")
                ),
                PracticePhrase(
                    id = "int_2",
                    english = "What excites me most about this role is the opportunity to solve real customer problems at scale.",
                    ipa = "/wʌt ɪkˈsaɪts mi moʊst əˈbaʊt ðɪs roʊl ɪz ði ˌɑːpərˈtuːnəti tə sɑːlv rɪəl ˈkʌstəmər ˈprɑːbləmz æt skeɪl/",
                    vietnameseMeaning = "Điều khiến tôi hào hứng nhất ở vị trí này là cơ hội giải quyết bài toán thực tế của khách hàng ở quy mô lớn.",
                    naturalNote = "Cấu trúc \"What excites me most about... is...\" cực kỳ tự nhiên và tạo năng lượng tích cực.",
                    linkedSpeechTip = "Nhấn đúng trọng âm \"oppor-TU-nity\" và bật đuôi /z/ trong \"problems\".",
                    focusWords = listOf("this", "opportunity", "customer", "problem")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "int_t1",
                    aiPrompt = "Thanks for joining today! To kick things off, could you walk me through your background?",
                    aiPromptVi = "Cảm ơn bạn đã tham gia hôm nay! Để mở đầu, bạn có thể giới thiệu tổng quan về kinh nghiệm của mình không?",
                    suggestedNaturalResponse = "Thanks for having me! Currently I focus on product delivery, and over the last few years I've helped my team cut release times by thirty percent.",
                    alternativeNaturalResponse = "Happy to be here! I've spent the past few years working in tech, specializing in solving complex user problems.",
                    expectedKeywords = listOf("currently", "years", "experience", "team", "project", "focus", "helped", "built", "role"),
                    naturalUpgradeTip = "Mẹo: Tránh đọc lại từng dòng CV. Hãy gom thành 3 ý: Hiện tại làm gì + 1 thành tựu có số liệu + Lý do ứng tuyển."
                ),
                DialogueTurn(
                    id = "int_t2",
                    aiPrompt = "Impressive! Tell me about a tough challenge you faced at work and how you navigated it.",
                    aiPromptVi = "Ấn tượng đấy! Kể cho tôi nghe một thử thách khó trong công việc và cách bạn vượt qua nó nhé.",
                    suggestedNaturalResponse = "Sure! Last quarter we had a tight deadline with shifting requirements, so I aligned stakeholders early and broke the delivery into two phases.",
                    alternativeNaturalResponse = "One challenge was a delayed launch; I stepped in to clarify priorities with the team, and we still delivered the core features on time.",
                    expectedKeywords = listOf("challenge", "deadline", "team", "solution", "result", "aligned", "delivered", "problem"),
                    naturalUpgradeTip = "Mẹo: Áp dụng khung STAR (Situation -> Action -> Result) và luôn chốt bằng kết quả đạt được."
                )
            ),
            freeTalkPromptEn = "Answer the classic interview question in 60 seconds: 'Tell me about yourself and why you're interested in this role.'",
            freeTalkPromptVi = "Trả lời câu hỏi phỏng vấn kinh điển trong 60 giây: Giới thiệu bản thân và lý do bạn phù hợp với vị trí này.",
            keyExpressions = listOf(
                "Walk me through..." to "Chia sẻ tổng quan cho tôi về...",
                "Cross-functional projects" to "Các dự án liên phòng ban",
                "At scale" to "Ở quy mô lớn"
            )
        ),

        // ==================== INFORMATION TECHNOLOGY (IT) ====================
        SpeakingScenario(
            id = "it_architecture_review",
            title = "Code Review & Architecture Trade-offs",
            subtitleVi = "Thảo luận thiết kế hệ thống, góp ý PR khéo léo & giải thích trade-off",
            category = ScenarioCategory.TECH_IT,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 7,
            partnerRole = "Staff Software Engineer",
            contextVi = "Họp review kiến trúc & pull request với kỹ sư nước ngoài. Luyện cách góp ý kỹ thuật mang tính xây dựng, bàn về latency, caching và scalability tự nhiên.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "it_arch_1",
                    english = "This approach works for now, though adding a caching layer would cut latency significantly.",
                    ipa = "/ðɪs əˈproʊtʃ wɜːrks fɔːr naʊ ðoʊ ˈædɪŋ ə ˈkæʃɪŋ ˈleɪər wʊd kʌt ˈleɪtənsi sɪɡˈnɪfɪkəntli/",
                    vietnameseMeaning = "Hướng này chạy ổn ở hiện tại, nhưng thêm một lớp cache sẽ giảm độ trễ đi đáng kể.",
                    naturalNote = "Mở đầu bằng \"This approach works for now, though...\" giúp góp ý code mềm mại, không gây tự ái.",
                    linkedSpeechTip = "Phát âm \"cache\" là /kæʃ/ (giống cash), KHÔNG đọc là /keɪtʃ/ hay /kætʃ/. \"latency\" nhấn âm 1 (/ˈleɪtənsi/).",
                    focusWords = listOf("approach", "though", "caching", "latency")
                ),
                PracticePhrase(
                    id = "it_arch_2",
                    english = "I'm a bit concerned about scalability if traffic spikes on this database endpoint.",
                    ipa = "/aɪm ə bɪt kənˈsɜːrnd əˈbaʊt ˌskeɪləˈbɪləti ɪf ˈtræfɪk spaɪks ɑːn ðɪs ˈdeɪtəbeɪs ˈendpɔɪnt/",
                    vietnameseMeaning = "Mình hơi lo về khả năng mở rộng nếu lưu lượng truy cập tăng đột biến ở endpoint database này.",
                    naturalNote = "\"traffic spikes\" = lưu lượng tăng vọt; \"I'm a bit concerned about...\" chuyên nghiệp hơn \"This is bad\".",
                    linkedSpeechTip = "Bật đuôi /d/ ở \"concerned\", nhấn đúng \"scala-BI-lity\" và đuôi /ks/ ở \"spikes\".",
                    focusWords = listOf("concerned", "scalability", "database", "endpoint")
                ),
                PracticePhrase(
                    id = "it_arch_3",
                    english = "Could we decouple this service and process the heavy queries asynchronously?",
                    ipa = "/kʊd wi diːˈkʌpəl ðɪs ˈsɜːrvɪs ænd ˈprɑːses ðə ˈhevi ˈkwɪriz eɪˈsɪŋkrənəsli/",
                    vietnameseMeaning = "Tụi mình tách lỏng service này và xử lý các truy vấn nặng theo kiểu bất đồng bộ được không?",
                    naturalNote = "\"decouple\" và \"asynchronously\" là thuật ngữ cốt lõi khi thảo luận backend/microservices.",
                    linkedSpeechTip = "\"queries\" đọc /ˈkwɪriz/, \"asynchronously\" nhấn âm 2 (/eɪˈsɪŋkrənəsli/).",
                    focusWords = listOf("service", "process", "asynchronous")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "it_arch_t1",
                    aiPrompt = "Hey, I just opened the PR for the new reporting API. Do you see any bottlenecks before we merge it?",
                    aiPromptVi = "Này, mình vừa mở PR cho API báo cáo mới. Bạn có thấy điểm nghẽn nào trước khi merge không?",
                    suggestedNaturalResponse = "Overall the code looks clean! One small concern is that running that heavy query synchronously might create a bottleneck under peak load.",
                    alternativeNaturalResponse = "Nice work on the PR! Could we add a Redis caching layer so we don't hit the main database on every request?",
                    expectedKeywords = listOf("clean", "bottleneck", "cache", "caching", "query", "latency", "database", "async", "load"),
                    naturalUpgradeTip = "Mẹo IT: Khi review code, luôn khen điểm tốt trước (\"Overall looks clean!\") rồi mới nêu rủi ro kỹ thuật."
                ),
                DialogueTurn(
                    id = "it_arch_t2",
                    aiPrompt = "Good catch! Should we refactor it right now or ship an MVP and track the optimization as tech debt?",
                    aiPromptVi = "Bắt lỗi hay đấy! Mình nên refactor ngay bây giờ hay ship bản MVP trước rồi ghi phần tối ưu vào tech debt?",
                    suggestedNaturalResponse = "Let's add basic caching now since it's low effort, and we can schedule the async refactoring for next sprint.",
                    alternativeNaturalResponse = "Shipping the MVP makes sense as long as we set up monitoring alerts so we catch any latency spikes early.",
                    expectedKeywords = listOf("cache", "refactor", "sprint", "mvp", "monitoring", "alerts", "latency", "schedule"),
                    naturalUpgradeTip = "Mẹo IT: Cân bằng giữa tốc độ và rủi ro bằng cụm \"low effort, high impact\" hoặc \"as long as we have monitoring\"."
                )
            ),
            freeTalkPromptEn = "Explain a technical trade-off you recently made (for example: speed vs scalability, or refactoring legacy code vs shipping a new feature).",
            freeTalkPromptVi = "Trình bày trong 60 giây một quyết định đánh đổi kỹ thuật (trade-off) bạn từng gặp: ví dụ tốc độ ra tính năng vs khả năng mở rộng, hoặc xử lý tech debt.",
            keyExpressions = listOf(
                "Add a caching layer" to "Thêm một lớp bộ nhớ đệm",
                "Under peak load" to "Dưới tải cao điểm",
                "Low effort, high impact" to "Ít công sức nhưng hiệu quả cao"
            )
        ),

        SpeakingScenario(
            id = "it_incident_debrief",
            title = "Production Incident & Root Cause",
            subtitleVi = "Báo cáo sự cố production bình tĩnh, nêu nguyên nhân gốc & hướng khắc phục",
            category = ScenarioCategory.TECH_IT,
            level = DifficultyLevel.C1_EXECUTIVE,
            estimatedMinutes = 7,
            partnerRole = "Engineering Manager / Client CTO",
            contextVi = "Hệ thống production vừa gặp sự cố gián đoạn ngắn. Luyện cách cập nhật tình hình bình tĩnh, minh bạch về rollback, root cause và phương án ngăn lặp lại.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "it_inc_1",
                    english = "We rolled back the latest deployment, and service stability has been fully restored.",
                    ipa = "/wi roʊld bæk ðə ˈleɪtɪst dɪˈplɔɪmənt ænd ˈsɜːrvɪs stəˈbɪləti hæz bɪn ˈfʊli rɪˈstɔːrd/",
                    vietnameseMeaning = "Chúng tôi đã rollback bản triển khai mới nhất và độ ổn định hệ thống đã được khôi phục hoàn toàn.",
                    naturalNote = "Khi báo cáo sự cố, luôn đưa trạng thái khắc phục (mitigated/restored) lên câu đầu tiên để trấn an stakeholder.",
                    linkedSpeechTip = "Bật đuôi /d/ ở \"rolled\" (/roʊld/) và \"restored\" (/rɪˈstɔːrd/).",
                    focusWords = listOf("deployment", "service", "reliability")
                ),
                PracticePhrase(
                    id = "it_inc_2",
                    english = "The root cause was a schema migration regression that wasn't caught in staging.",
                    ipa = "/ðə ruːt kɔːz wʌz ə ˈskiːmə maɪˈɡreɪʃən rɪˈɡreʃən ðæt ˈwʌzənt kɔːt ɪn ˈsteɪdʒɪŋ/",
                    vietnameseMeaning = "Nguyên nhân gốc là một lỗi hồi quy khi migrate schema mà môi trường staging chưa bắt được.",
                    naturalNote = "\"schema\" đọc là /ˈskiːmə/ (âm /sk/, không đọc /ʃiːmə/). \"regression\" = lỗi phát sinh làm hỏng tính năng cũ.",
                    linkedSpeechTip = "Chú ý /sk/ trong \"schema\" và /ʃən/ trong \"migration\", \"regression\".",
                    focusWords = listOf("root", "schema", "migration", "regression", "staging")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "it_inc_t1",
                    aiPrompt = "I just saw the outage alert on the checkout API. What's the current impact, and is the system stable now?",
                    aiPromptVi = "Tôi vừa thấy cảnh báo gián đoạn ở API thanh toán. Mức độ ảnh hưởng hiện tại ra sao và hệ thống đã ổn định chưa?",
                    suggestedNaturalResponse = "Good news first: we rolled back the release ten minutes ago and the checkout API is fully stable now. Impact was limited to about five percent of requests.",
                    alternativeNaturalResponse = "The outage has been mitigated. We reverted the faulty configuration and monitoring shows error rates are back to normal.",
                    expectedKeywords = listOf("rollback", "rolled", "stable", "mitigated", "restored", "impact", "normal", "fixed"),
                    naturalUpgradeTip = "Mẹo: Nói ngắn gọn theo thứ tự: Trạng thái hiện tại -> Phạm vi ảnh hưởng -> Bước tiếp theo."
                ),
                DialogueTurn(
                    id = "it_inc_t2",
                    aiPrompt = "Glad to hear it's back up. What's our plan to make sure this doesn't happen again?",
                    aiPromptVi = "Mừng là hệ thống đã chạy lại. Kế hoạch để đảm bảo lỗi này không lặp lại là gì?",
                    suggestedNaturalResponse = "We're adding automated regression tests to our CI pipeline and tightening staging validation before every production deployment.",
                    alternativeNaturalResponse = "I'll share a blameless post-mortem by tomorrow with two concrete action items: better rollback alerts and stricter schema checks.",
                    expectedKeywords = listOf("test", "pipeline", "staging", "monitoring", "alert", "post-mortem", "deployment", "prevent"),
                    naturalUpgradeTip = "Mẹo: Dùng \"blameless post-mortem\" (họp rút kinh nghiệm không đổ lỗi) — chuẩn văn hóa kỹ thuật quốc tế."
                )
            ),
            freeTalkPromptEn = "Walk a non-technical stakeholder through a recent bug or outage: what happened, how you fixed it, and how you're preventing it in the future.",
            freeTalkPromptVi = "Giải thích trong 60 giây cho sếp/khách hàng không rành kỹ thuật về một lỗi hệ thống: chuyện gì xảy ra, cách bạn xử lý và ngăn tái diễn.",
            keyExpressions = listOf(
                "Fully restored / mitigated" to "Đã khôi phục hoàn toàn / đã giảm thiểu",
                "Root cause analysis" to "Phân tích nguyên nhân gốc",
                "Blameless post-mortem" to "Đánh giá sau sự cố mang tính xây dựng"
            )
        ),

        // ==================== PROCUREMENT & SUPPLY CHAIN (THU MUA) ====================
        SpeakingScenario(
            id = "proc_price_negotiation",
            title = "Supplier Price & Terms Negotiation",
            subtitleVi = "Đàm phán đơn giá, chiết khấu sản lượng (MOQ) & điều khoản thanh toán",
            category = ScenarioCategory.PROCUREMENT,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 7,
            partnerRole = "Overseas Supplier Sales Director",
            contextVi = "Nhà cung cấp gửi báo giá tăng 8% so với quý trước. Luyện cách đàm phán đơn giá, yêu cầu bóc tách chi phí (cost breakdown) và thương lượng điều khoản Net 60.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "proc_neg_1",
                    english = "We value our long-term partnership, though an eight percent price increase is above our market benchmark.",
                    ipa = "/wi ˈvæljuː aʊər lɔːŋ tɜːrm ˈpɑːrtnərʃɪp ðoʊ ən eɪt pərˈsent praɪs ɪnˈkriːs ɪz əˈbʌv aʊər ˈmɑːrkɪt ˈbentʃmɑːrk/",
                    vietnameseMeaning = "Chúng tôi trân trọng quan hệ hợp tác lâu dài, tuy nhiên mức tăng giá 8% đang cao hơn mặt bằng thị trường.",
                    naturalNote = "Mở đầu bằng \"We value our partnership, though...\" giữ thế đàm phán win-win nhưng vẫn rất cứng rắn về dữ liệu.",
                    linkedSpeechTip = "Chú ý âm /tʃ/ ở \"benchmark\" (/ˈbentʃmɑːrk/) và đuôi /s/ trong \"price\", \"increase\".",
                    focusWords = listOf("value", "though", "price", "increase", "benchmark")
                ),
                PracticePhrase(
                    id = "proc_neg_2",
                    english = "Could you share a unit cost breakdown so we can understand what's driving this quotation?",
                    ipa = "/kʊd ju ʃer ə ˈjuːnɪt kɔːst ˈbreɪkdaʊn soʊ wi kæn ˌʌndərˈstænd wʌts ˈdraɪvɪŋ ðɪs kwoʊˈteɪʃən/",
                    vietnameseMeaning = "Bạn có thể chia sẻ bảng bóc tách chi phí đơn vị để chúng tôi hiểu yếu tố nào làm tăng báo giá này không?",
                    naturalNote = "\"cost breakdown\" và \"what's driving...\" là ngôn ngữ thu mua chuẩn quốc tế khi ép nhà cung cấp minh bạch giá.",
                    linkedSpeechTip = "\"quotation\" đọc /kwoʊˈteɪʃən/ (âm /kw/ rõ và /ʃən/ tròn môi).",
                    focusWords = listOf("share", "unit", "cost", "quotation")
                ),
                PracticePhrase(
                    id = "proc_neg_3",
                    english = "If we commit to a higher quarterly volume, can you hold last year's pricing and extend payment terms to Net 60?",
                    ipa = "/ɪf wi kəˈmɪt tə ə ˈhaɪər ˈkwɔːrtərli ˈvɑːljuːm kæn ju hoʊld læst jɪrz ˈpraɪsɪŋ ænd ɪkˈstend ˈpeɪmənt tɜːrmz tə net ˈsɪksti/",
                    vietnameseMeaning = "Nếu chúng tôi cam kết sản lượng theo quý cao hơn, bên bạn có thể giữ giá năm ngoái và giãn thanh toán lên Net 60 không?",
                    naturalNote = "Đàm phán kiểu \"If we..., can you...?\" (give-and-take) giúp chốt chiết khấu và dòng tiền cực hiệu quả.",
                    linkedSpeechTip = "Bật đuôi /z/ trong \"terms\" (/tɜːrmz/) và nhấn âm 1 ở \"volume\" (/ˈvɑːljuːm/).",
                    focusWords = listOf("quarter", "volume", "payment", "terms")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "proc_neg_t1",
                    aiPrompt = "Thanks for hopping on the call. Due to raw material costs, we had to adjust our quotation up by eight percent for Q3.",
                    aiPromptVi = "Cảm ơn bạn đã tham gia cuộc gọi. Do chi phí nguyên vật liệu, chúng tôi buộc phải điều chỉnh báo giá quý 3 tăng 8%.",
                    suggestedNaturalResponse = "I understand material costs are fluctuating, though eight percent is well above our benchmark. Could you walk us through the unit cost breakdown first?",
                    alternativeNaturalResponse = "We'd love to keep sourcing with you, but that increase puts pressure on our margins. Is there room to meet halfway if we increase our order volume?",
                    expectedKeywords = listOf("benchmark", "breakdown", "cost", "volume", "margin", "discount", "quotation", "partner", "increase"),
                    naturalUpgradeTip = "Mẹo Thu mua: Đừng phản ứng cảm tính \"Too expensive!\". Hãy dùng dữ liệu: \"above our benchmark\" hoặc hỏi \"unit cost breakdown\"."
                ),
                DialogueTurn(
                    id = "proc_neg_t2",
                    aiPrompt = "If you can commit to twenty percent more volume per quarter, I could bring the increase down to two percent. Would that work?",
                    aiPromptVi = "Nếu bên bạn cam kết tăng 20% sản lượng mỗi quý, tôi có thể giảm mức tăng giá xuống còn 2%. Như vậy có ổn không?",
                    suggestedNaturalResponse = "That's much closer! If we can lock in flat pricing for the next two quarters and move payment terms to Net 60, I can get internal approval today.",
                    alternativeNaturalResponse = "Two percent is workable if you include a three percent annual volume rebate and keep our current lead time guaranteed.",
                    expectedKeywords = listOf("terms", "net", "flat", "pricing", "rebate", "approval", "lead", "volume", "contract"),
                    naturalUpgradeTip = "Mẹo Thu mua: Khi gần đạt mức giá mục tiêu, hãy xin thêm điều khoản phụ có lợi cho dòng tiền (Net 60, volume rebate, hoặc khóa giá 6 tháng)."
                )
            ),
            freeTalkPromptEn = "Negotiate with a key supplier who wants to raise prices by 10%: explain your budget constraints, reference market benchmarks, and propose a volume-based counteroffer.",
            freeTalkPromptVi = "Thực hành đàm phán 60 giây với nhà cung cấp đang đòi tăng giá 10%: nêu giới hạn ngân sách, dẫn chứng giá thị trường và đề xuất phương án đổi sản lượng lấy giá tốt.",
            keyExpressions = listOf(
                "Unit cost breakdown" to "Bảng bóc tách chi phí đơn vị",
                "Above our market benchmark" to "Cao hơn mức tham chiếu thị trường",
                "Extend payment terms to Net 60" to "Giãn điều khoản thanh toán lên 60 ngày"
            )
        ),

        SpeakingScenario(
            id = "proc_delay_quality",
            title = "Delivery Delays & Quality Claims",
            subtitleVi = "Xử lý giao hàng trễ, khiếu nại lỗi chất lượng & yêu cầu đẩy nhanh tiến độ",
            category = ScenarioCategory.PROCUREMENT,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 7,
            partnerRole = "Vendor Account Manager",
            contextVi = "Lô hàng linh kiện bị giao trễ 5 ngày và một phần lô trước có lỗi chất lượng. Luyện cách trao đổi dứt khoát, yêu cầu air freight hỗ trợ và phiếu giảm trừ (credit note).",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "proc_del_1",
                    english = "This shipment delay puts our production schedule at serious risk, so we need an expedited recovery plan.",
                    ipa = "/ðɪs ˈʃɪpmənt dɪˈleɪ pʊts aʊər prəˈdʌkʃən ˈskedʒuːl æt ˈsɪriəs rɪsk soʊ wi niːd ən ˈekspədaɪtɪd rɪˈkʌvəri plæn/",
                    vietnameseMeaning = "Việc giao hàng trễ này khiến lịch sản xuất của chúng tôi gặp rủi ro nghiêm trọng, nên chúng tôi cần phương án khắc phục khẩn cấp.",
                    naturalNote = "\"expedite\" = thúc đẩy/giao hỏa tốc — từ khóa cực kỳ hay dùng trong mua hàng và chuỗi cung ứng.",
                    linkedSpeechTip = "Âm /ʃ/ tròn môi trong \"shipment\", âm /dʒ/ trong \"schedule\", nhấn âm 1 ở \"EX-pedited\".",
                    focusWords = listOf("shipment", "delay", "production", "schedule", "expedite")
                ),
                PracticePhrase(
                    id = "proc_del_2",
                    english = "Our incoming inspection flagged a five percent defect rate, so we'll need a replacement batch and a credit note.",
                    ipa = "/aʊər ˈɪnkʌmɪŋ ɪnˈspekʃən flæɡd ə faɪv pərˈsent ˈdiːfekt reɪt soʊ wiːl niːd ə rɪˈpleɪsmənt bætʃ ænd ə ˈkredɪt noʊt/",
                    vietnameseMeaning = "Bộ phận kiểm tra đầu vào phát hiện tỷ lệ lỗi 5%, nên chúng tôi cần lô hàng thay thế và phiếu giảm trừ công nợ.",
                    naturalNote = "\"incoming inspection\" (IQC), \"defect rate\", \"credit note\" là bộ ba thuật ngữ chuẩn khi làm việc với nhà cung cấp.",
                    linkedSpeechTip = "Bật âm /t/ cuối trong \"defect\" và âm /tʃ/ tròn môi trong \"batch\".",
                    focusWords = listOf("inspection", "defect", "credit")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "proc_del_t1",
                    aiPrompt = "Hi, I'm calling about PO 4028. Due to port congestion, sea freight will be delayed by about one week.",
                    aiPromptVi = "Chào bạn, tôi gọi về đơn hàng PO 4028. Do tắc nghẽn cảng, lô hàng đường biển sẽ bị trễ khoảng 1 tuần.",
                    suggestedNaturalResponse = "A one-week delay isn't workable for our factory line. Can you split the shipment and send thirty percent by air freight at your cost to keep us running?",
                    alternativeNaturalResponse = "That puts our inventory at serious risk. What options do we have to expedite a partial delivery by Friday?",
                    expectedKeywords = listOf("delay", "air", "freight", "split", "partial", "expedite", "risk", "cost", "inventory", "friday"),
                    naturalUpgradeTip = "Mẹo Thu mua: Khi hàng trễ, luôn đề xuất giải pháp thực tế ngay: \"split the shipment\" (tách lô) + \"air freight at supplier's cost\"."
                ),
                DialogueTurn(
                    id = "proc_del_t2",
                    aiPrompt = "We can air-freight thirty percent by Thursday and cover half the air cost. Also, I saw your quality report on the previous batch—how would you like to proceed?",
                    aiPromptVi = "Chúng tôi có thể đi đường bay 30% trước thứ Năm và chịu một nửa phí bay. Ngoài ra tôi có thấy báo cáo chất lượng lô trước—bên bạn muốn xử lý thế nào?",
                    suggestedNaturalResponse = "Let's confirm the air shipment today, and for the defective units please issue a credit note along with a formal root cause report by Monday.",
                    alternativeNaturalResponse = "Thanks for stepping up on the air freight. For the quality discrepancy, we'll need replacement units shipped with the next batch and a corrective action plan.",
                    expectedKeywords = listOf("credit", "note", "replacement", "defective", "root", "report", "action", "confirm", "shipment"),
                    naturalUpgradeTip = "Mẹo Thu mua: Chốt rõ 3 thứ: Lô thay thế / Credit note + Báo cáo nguyên nhân (CAPA / Root cause) + Mốc ngày cụ thể."
                )
            ),
            freeTalkPromptEn = "Call a supplier whose shipment is 5 days late and had a quality discrepancy: explain the impact on your warehouse inventory and state clearly what recovery actions you expect.",
            freeTalkPromptVi = "Gọi điện trong 60 giây cho nhà cung cấp giao trễ 5 ngày và có lỗi chất lượng: nêu tác động đến tồn kho và yêu cầu rõ phương án khắc phục.",
            keyExpressions = listOf(
                "Split the shipment" to "Tách lô hàng (giao trước 1 phần gấp)",
                "Expedite a partial delivery" to "Đẩy nhanh giao một phần hàng",
                "Issue a credit note" to "Xuất phiếu giảm trừ công nợ"
            )
        ),

        SpeakingScenario(
            id = "proc_rfq_sourcing",
            title = "RFQ Briefing & Vendor Qualification",
            subtitleVi = "Trao đổi yêu cầu báo giá (RFQ), Incoterms, lead time & đánh giá nhà cung cấp mới",
            category = ScenarioCategory.PROCUREMENT,
            level = DifficultyLevel.C1_EXECUTIVE,
            estimatedMinutes = 6,
            partnerRole = "Prospective New Vendor",
            contextVi = "Đánh giá nhà cung cấp mới để đa dạng hóa nguồn hàng (dual-sourcing). Luyện cách hỏi về năng lực sản xuất, chứng chỉ tuân thủ (compliance), lead time và điều kiện giao hàng FOB/DDP.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "proc_rfq_1",
                    english = "We're qualifying a secondary supplier to reduce supply chain risk and shorten our standard lead time.",
                    ipa = "/wɪr ˈkwɑːlɪfaɪɪŋ ə ˈsekənderi səˈplaɪər tə rɪˈduːs səˈplaɪ tʃeɪn rɪsk ænd ˈʃɔːrtən aʊər ˈstændərd liːd taɪm/",
                    vietnameseMeaning = "Chúng tôi đang đánh giá thêm nhà cung cấp dự phòng để giảm rủi ro chuỗi cung ứng và rút ngắn thời gian giao hàng tiêu chuẩn.",
                    naturalNote = "\"qualifying a secondary supplier\" (dual sourcing) thể hiện tư duy quản trị rủi ro chuỗi cung ứng rất chuyên nghiệp.",
                    linkedSpeechTip = "\"supplier\" nhấn âm 2 (/səˈplaɪər/), \"lead time\" đọc /liːd taɪm/ (nguyên âm dài /iː/).",
                    focusWords = listOf("supplier", "supply", "lead", "qualification")
                ),
                PracticePhrase(
                    id = "proc_rfq_2",
                    english = "Please quote both FOB and DDP terms, and confirm whether your facility meets our compliance specifications.",
                    ipa = "/pliːz kwoʊt boʊθ ef oʊ biː ænd diː diː piː tɜːrmz ænd kənˈfɜːrm ˈweðər jʊr fəˈsɪləti miːts aʊər kəmˈplaɪəns ˌspesɪfɪˈkeɪʃənz/",
                    vietnameseMeaning = "Vui lòng báo giá theo cả hai điều kiện FOB và DDP, đồng thời xác nhận nhà máy của bạn đáp ứng tiêu chuẩn tuân thủ của chúng tôi.",
                    naturalNote = "Yêu cầu báo song song FOB và DDP giúp phòng thu mua so sánh chi phí logistics cực chuẩn.",
                    linkedSpeechTip = "Âm /θ/ trong \"both\", âm /ð/ trong \"whether\", đuôi /z/ trong \"terms\" và \"specifications\".",
                    focusWords = listOf("quote", "terms", "whether", "compliance", "specifications")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "proc_rfq_t1",
                    aiPrompt = "Thank you for sending over the RFQ! Before we finalize our quote, what's your expected monthly forecast and preferred Incoterms?",
                    aiPromptVi = "Cảm ơn bạn đã gửi RFQ! Trước khi chốt báo giá, dự báo sản lượng hàng tháng và điều kiện Incoterms bên bạn mong muốn là gì?",
                    suggestedNaturalResponse = "We're forecasting around ten thousand units per month, and we'd like quotes for both FOB and DDP so we can compare total landed cost.",
                    alternativeNaturalResponse = "Our initial forecast is flexible, starting around five thousand units, and we prefer DDP to simplify customs clearance.",
                    expectedKeywords = listOf("forecast", "units", "fob", "ddp", "cost", "customs", "quote", "month", "incoterms"),
                    naturalUpgradeTip = "Mẹo Thu mua: Dùng cụm \"total landed cost\" (tổng chi phí về tới kho) — thuật ngữ chuẩn của dân procurement cấp senior."
                ),
                DialogueTurn(
                    id = "proc_rfq_t2",
                    aiPrompt = "Got it! Our standard lead time is four weeks after PO confirmation. Are there any specific compliance audits or sample requirements?",
                    aiPromptVi = "Đã rõ! Thời gian giao hàng tiêu chuẩn của chúng tôi là 4 tuần sau khi xác nhận PO. Bên bạn có yêu cầu kiểm toán tuân thủ hay mẫu thử cụ thể nào không?",
                    suggestedNaturalResponse = "Yes, we'll need pre-production samples for quality approval first, plus your latest ISO compliance certificate before we sign the contract.",
                    alternativeNaturalResponse = "Four weeks is reasonable, though we'd like to review your warranty clause and run a quick quality audit before placing the first purchase order.",
                    expectedKeywords = listOf("sample", "quality", "compliance", "audit", "certificate", "warranty", "contract", "lead"),
                    naturalUpgradeTip = "Mẹo Thu mua: Luôn yêu cầu \"pre-production samples\" (mẫu thử trước sản xuất hàng loạt) để khóa chất lượng ngay từ đầu."
                )
            ),
            freeTalkPromptEn = "Brief a potential overseas supplier on a new RFQ: explain your required specifications, expected monthly volume, target lead time, and quality/compliance expectations.",
            freeTalkPromptVi = "Trình bày trong 60 giây yêu cầu báo giá (RFQ) với nhà cung cấp nước ngoài: quy cách sản phẩm, sản lượng dự kiến, lead time mục tiêu và yêu cầu chất lượng.",
            keyExpressions = listOf(
                "Total landed cost" to "Tổng chi phí về tới kho",
                "Pre-production samples" to "Mẫu thử trước khi sản xuất hàng loạt",
                "Secondary supplier / Dual sourcing" to "Nhà cung cấp dự phòng / Đa nguồn cung"
            ),
            contextTagVi = "RFQ & Đánh giá NCC"
        ),

        // ==================== EXTRA DAILY LIFE CONTEXTS ====================
        SpeakingScenario(
            id = "daily_dining",
            title = "Dining Out & Restaurant Requests",
            subtitleVi = "Gọi món, hỏi thành phần dị ứng & góp ý món ăn lịch sự",
            category = ScenarioCategory.DAILY_LIFE,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 5,
            partnerRole = "Restaurant Server",
            contextVi = "Ăn tối tại nhà hàng nước ngoài. Luyện cách hỏi món đặc sản, yêu cầu điều chỉnh gia vị/dị ứng và xin đổi món nếu có nhầm lẫn một cách văn minh.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "din_1",
                    english = "Could you recommend a dish that isn't too spicy? I'm also allergic to peanuts.",
                    ipa = "/kʊd ju ˌrekəˈmend ə dɪʃ ðæt ˈɪzənt tuː ˈspaɪsi aɪm ˈɔːlsoʊ əˈlɜːrdʒɪk tə ˈpiːnʌts/",
                    vietnameseMeaning = "Bạn gợi ý giúp mình món nào không quá cay được không? Mình cũng bị dị ứng đậu phộng.",
                    naturalNote = "Dùng \"Could you recommend...\" và nêu rõ dị ứng ngay khi gọi món.",
                    linkedSpeechTip = "Âm /ʃ/ tròn môi trong \"dish\", bật âm /s/ cuối trong \"peanuts\".",
                    focusWords = listOf("recommend", "spicy", "allergic")
                ),
                PracticePhrase(
                    id = "din_2",
                    english = "Excuse me, I hate to bother you, but I think there's a small mix-up with our order.",
                    ipa = "/ɪkˈskjuːz mi aɪ heɪt tə ˈbɑːðər ju bʌt aɪ θɪŋk ðerz ə smɔːl ˈmɪksʌp wɪð aʊər ˈɔːrdər/",
                    vietnameseMeaning = "Xin lỗi, ngại làm phiền bạn chút, nhưng hình như đơn gọi món của tụi mình hơi bị nhầm.",
                    naturalNote = "\"a small mix-up\" = sự nhầm lẫn nhỏ — mềm mại và lịch sự hơn nhiều so với \"You made a mistake\".",
                    linkedSpeechTip = "Âm /ð/ trong \"bother\", \"there's\", \"with\" và /θ/ trong \"think\".",
                    focusWords = listOf("excuse", "think", "with", "order")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "din_t1",
                    aiPrompt = "Good evening! Welcome in. Have you had a chance to look over the menu, or would you like a few recommendations?",
                    aiPromptVi = "Chào buổi tối! Bạn đã kịp xem thực đơn chưa hay muốn mình gợi ý vài món đặc trưng?",
                    suggestedNaturalResponse = "I'd love a recommendation! What's your most popular dish that isn't too heavy?",
                    alternativeNaturalResponse = "Could you suggest something light? Also, is the grilled salmon gluten-free?",
                    expectedKeywords = listOf("recommend", "suggest", "popular", "dish", "menu", "spicy", "salmon", "light"),
                    naturalUpgradeTip = "Mẹo: Dùng \"something light\" (món nhẹ bụng) hoặc \"not too heavy\" (không quá ngấy) cực kỳ tự nhiên."
                ),
                DialogueTurn(
                    id = "din_t2",
                    aiPrompt = "The grilled salmon is a huge favorite! Would you like to start with any drinks or appetizers?",
                    aiPromptVi = "Cá hồi nướng là món rất được chuộng! Bạn có muốn gọi thêm đồ uống hay khai vị trước không?",
                    suggestedNaturalResponse = "Let's do the grilled salmon and a sparkling water with lemon, please. Could we also split the bill later?",
                    alternativeNaturalResponse = "Sounds delicious! I'll go with the salmon and just tap water for now, thanks.",
                    expectedKeywords = listOf("salmon", "water", "please", "thanks", "bill", "sounds", "delicious", "drink"),
                    naturalUpgradeTip = "Mẹo: \"I'll go with...\" (Mình chọn món...) và \"split the bill\" (chia hóa đơn) là cụm giao tiếp nhà hàng chuẩn bản xứ."
                )
            ),
            freeTalkPromptEn = "Describe your favorite restaurant or local food spot to a foreign friend and explain what they must order there.",
            freeTalkPromptVi = "Giới thiệu trong 60 giây một quán ăn bạn yêu thích cho bạn nước ngoài và món nhất định phải thử.",
            keyExpressions = listOf(
                "A small mix-up" to "Một chút nhầm lẫn nhỏ",
                "I'll go with..." to "Mình sẽ chọn món...",
                "Split the bill" to "Chia hóa đơn"
            ),
            contextTagVi = "Nhà hàng & Gọi món"
        ),

        SpeakingScenario(
            id = "daily_travel",
            title = "Airport, Hotel & Travel Issues",
            subtitleVi = "Check-in sân bay, xử lý trễ chuyến & đổi phòng khách sạn nhanh gọn",
            category = ScenarioCategory.DAILY_LIFE,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 6,
            partnerRole = "Airline / Hotel Front Desk Agent",
            contextVi = "Đi công tác hoặc du lịch nước ngoài gặp sự cố trễ chuyến bay hoặc phòng khách sạn ồn. Luyện cách yêu cầu hỗ trợ rõ ràng, bình tĩnh và hiệu quả.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "trv_1",
                    english = "My connecting flight was delayed, so could you check if there's an earlier seat available?",
                    ipa = "/maɪ kəˈnektɪŋ flaɪt wʌz dɪˈleɪd soʊ kʊd ju tʃek ɪf ðerz ən ˈɜːrliər siːt əˈveɪləbəl/",
                    vietnameseMeaning = "Chuyến bay nối chuyến của tôi bị trễ, bạn kiểm tra giúp xem có ghế nào sớm hơn không?",
                    naturalNote = "\"connecting flight\" = chuyến bay nối chuyến; \"check if there's...\" rất lịch sự và trực tiếp.",
                    linkedSpeechTip = "Bật đuôi /t/ ở \"flight\", /d/ ở \"delayed\", nhấn âm 2 của \"a-VAIL-able\".",
                    focusWords = listOf("flight", "delayed", "check", "available")
                ),
                PracticePhrase(
                    id = "trv_2",
                    english = "Would it be possible to switch to a quieter room away from the elevator, please?",
                    ipa = "/wʊd ɪt bi ˈpɑːsəbəl tə swɪtʃ tə ə ˈkwaɪətər ruːm əˈweɪ frʌm ði ˈeləveɪtər pliːz/",
                    vietnameseMeaning = "Có thể đổi giúp mình sang phòng yên tĩnh hơn, xa thang máy một chút được không?",
                    naturalNote = "\"Would it be possible to...\" là mẫu câu nhờ vả lịch sự hiệu quả nhất khi đi du lịch.",
                    linkedSpeechTip = "Âm /tʃ/ tròn môi ở \"switch\", phát âm rõ \"quieter\" (/ˈkwaɪətər/).",
                    focusWords = listOf("would", "switch", "please")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "trv_t1",
                    aiPrompt = "Welcome to the Grand Hotel! I see your reservation under your name. How was your flight in?",
                    aiPromptVi = "Chào mừng đến Grand Hotel! Tôi thấy đặt phòng của bạn rồi. Chuyến bay của bạn thế nào?",
                    suggestedNaturalResponse = "A bit tiring—my flight was delayed by two hours! If possible, could I get a quiet room on a higher floor?",
                    alternativeNaturalResponse = "Pretty smooth, thanks! Could I also confirm whether breakfast is included in my booking?",
                    expectedKeywords = listOf("flight", "delayed", "quiet", "room", "floor", "breakfast", "check", "early"),
                    naturalUpgradeTip = "Mẹo: Nêu yêu cầu phòng ngay lúc check-in bằng \"If possible, could I get...\" thường dễ được nâng hạng miễn phí."
                ),
                DialogueTurn(
                    id = "trv_t2",
                    aiPrompt = "We have a quiet room on the 12th floor ready for you! Do you need help with luggage or airport shuttle info for checkout?",
                    aiPromptVi = "Chúng tôi có phòng yên tĩnh ở tầng 12 sẵn sàng rồi! Bạn có cần hỗ trợ hành lý hay thông tin xe ra sân bay khi trả phòng không?",
                    suggestedNaturalResponse = "That's awesome, thank you! Actually, could I also request a late checkout around 1 PM on Friday?",
                    alternativeNaturalResponse = "I'm good with my luggage, thanks. What time does the airport shuttle leave in the morning?",
                    expectedKeywords = listOf("thanks", "luggage", "checkout", "shuttle", "airport", "morning", "late", "time"),
                    naturalUpgradeTip = "Mẹo: \"late checkout\" (trả phòng muộn) và \"airport shuttle\" (xe trung chuyển sân bay) là 2 cụm cực hay dùng."
                )
            ),
            freeTalkPromptEn = "Share a memorable travel story—either an amazing trip or a funny travel mishap and how you solved it.",
            freeTalkPromptVi = "Kể trong 60 giây một kỷ niệm du lịch đáng nhớ hoặc sự cố đi lại và cách bạn xoay xở.",
            keyExpressions = listOf(
                "Would it be possible to...?" to "Có thể giúp mình... được không?",
                "Connecting flight" to "Chuyến bay nối chuyến",
                "Late checkout" to "Trả phòng muộn"
            ),
            contextTagVi = "Du lịch & Sân bay"
        ),

        SpeakingScenario(
            id = "daily_errands",
            title = "Shopping, Returns & Everyday Errands",
            subtitleVi = "Đổi trả hàng, hỏi bảo hành & xử lý việc vặt hàng ngày tự nhiên",
            category = ScenarioCategory.DAILY_LIFE,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 5,
            partnerRole = "Store Customer Service Rep",
            contextVi = "Bạn mua một món đồ bị lỗi hoặc sai kích cỡ cần đổi/hoàn tiền. Luyện cách trình bày rõ ràng, giữ thái độ lịch sự nhưng dứt khoát.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "err_1",
                    english = "Hi, I bought this jacket yesterday, and I'd like to exchange it for a medium if you have one in stock.",
                    ipa = "/haɪ aɪ bɔːt ðɪs ˈdʒækɪt ˈjestərdeɪ ænd aɪd laɪk tə ɪksˈtʃeɪndʒ ɪt fɔːr ə ˈmiːdiəm ɪf ju hæv wʌn ɪn stɑːk/",
                    vietnameseMeaning = "Chào bạn, hôm qua mình mua chiếc áo khoác này và muốn đổi sang size M nếu cửa hàng còn hàng.",
                    naturalNote = "\"in stock\" = còn hàng; \"exchange it for...\" = đổi lấy món khác.",
                    linkedSpeechTip = "Nối âm \"exchange it\" -> /ɪksˈtʃeɪndʒɪt/, bật đuôi /t/ ở \"bought\".",
                    focusWords = listOf("this", "yesterday", "exchange")
                ),
                PracticePhrase(
                    id = "err_2",
                    english = "I have the receipt right here. Could I get a refund back to my original card?",
                    ipa = "/aɪ hæv ðə rɪˈsiːt raɪt hɪr kʊd aɪ ɡet ə ˈriːfʌnd bæk tə maɪ əˈrɪdʒənəl kɑːrd/",
                    vietnameseMeaning = "Mình có hóa đơn ở đây. Mình có thể được hoàn tiền về thẻ gốc không?",
                    naturalNote = "\"receipt\" phát âm là /rɪˈsiːt/ (chữ p câm hoàn toàn!).",
                    linkedSpeechTip = "Nhấn âm 2 ở \"re-CEIPT\" (/rɪˈsiːt/) và âm 1 ở danh từ \"RE-fund\" (/ˈriːfʌnd/).",
                    focusWords = listOf("receipt", "right", "refund")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "err_t1",
                    aiPrompt = "Hi there! How can I help you today?",
                    aiPromptVi = "Chào bạn! Hôm nay mình có thể giúp gì cho bạn?",
                    suggestedNaturalResponse = "Hi! I picked up these headphones last week, but the left side stopped working. I have the receipt here—could I exchange them?",
                    alternativeNaturalResponse = "Hey, I'd like to return this item—it didn't quite fit as expected. Here's my receipt.",
                    expectedKeywords = listOf("return", "exchange", "receipt", "broken", "working", "size", "refund", "warranty"),
                    naturalUpgradeTip = "Mẹo: Dùng \"picked up\" (mua) nghe tự nhiên, đời thường hơn \"purchased\"."
                ),
                DialogueTurn(
                    id = "err_t2",
                    aiPrompt = "No problem at all! Since it's within our 30-day policy, would you prefer a brand-new replacement or a full refund?",
                    aiPromptVi = "Không vấn đề gì! Vì còn trong hạn 30 ngày, bạn muốn đổi cái mới tinh hay hoàn tiền 100%?",
                    suggestedNaturalResponse = "A brand-new replacement would be great, thanks! Does the warranty reset from today?",
                    alternativeNaturalResponse = "I'd prefer a full refund back to my card, please. How many business days does it usually take?",
                    expectedKeywords = listOf("replacement", "refund", "card", "warranty", "days", "thanks", "prefer"),
                    naturalUpgradeTip = "Mẹo: Luôn hỏi thêm 1 câu chốt thực tế: \"How many business days does it take?\" hoặc \"Does the warranty reset?\"."
                )
            ),
            freeTalkPromptEn = "Talk about the best or worst customer service experience you've ever had and what made it stand out.",
            freeTalkPromptVi = "Kể trong 60 giây trải nghiệm dịch vụ khách hàng tốt nhất hoặc tệ nhất bạn từng gặp.",
            keyExpressions = listOf(
                "In stock / Out of stock" to "Còn hàng / Hết hàng",
                "Original payment method" to "Phương thức thanh toán ban đầu",
                "Picked up (bought)" to "Mua (cách nói đời thường)"
            ),
            contextTagVi = "Mua sắm & Đổi trả"
        ),

        // ==================== EXTRA WORKPLACE CONTEXTS ====================
        SpeakingScenario(
            id = "work_feedback",
            title = "1-on-1 Feedback & Career Growth",
            subtitleVi = "Trao đổi góp ý 1-on-1 tinh tế, nhận feedback & đề xuất lộ trình phát triển",
            category = ScenarioCategory.WORKPLACE,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 6,
            partnerRole = "Direct Manager / Teammate",
            contextVi = "Buổi họp 1-on-1 định kỳ. Luyện cách đưa góp ý mang tính xây dựng (constructive feedback) mà không gây khó chịu, và cách đón nhận góp ý chuyên nghiệp.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "fb_1",
                    english = "I really appreciated how clear your analysis was; one thing that could make it even stronger is an executive summary upfront.",
                    ipa = "/aɪ ˈrɪəli əˈpriːʃieɪtɪd haʊ klɪr jʊr əˈnæləsɪs wʌz wʌn θɪŋ ðæt kʊd meɪk ɪt ˈiːvən ˈstrɔːŋɡər ɪz ən ɪɡˈzekjətɪv ˈsʌməri ʌpˈfrʌnt/",
                    vietnameseMeaning = "Mình rất đánh giá cao phần phân tích rõ ràng của bạn; một điểm giúp bài mạnh hơn nữa là thêm tóm tắt ngắn ở đầu.",
                    naturalNote = "\"one thing that could make it even stronger\" là công thức góp ý đẳng cấp, tích cực hơn \"you forgot to...\".",
                    linkedSpeechTip = "Âm /ʃ/ trong \"appreciated\", /θ/ trong \"thing\", nhấn âm 2 ở \"a-NA-lysis\".",
                    focusWords = listOf("appreciate", "analysis", "thing", "summary")
                ),
                PracticePhrase(
                    id = "fb_2",
                    english = "Thanks for being candid with me—I'll definitely work on delegating earlier next quarter.",
                    ipa = "/θæŋks fɔːr ˈbiːɪŋ ˈkændɪd wɪð mi aɪl ˈdefɪnətli wɜːrk ɑːn ˈdeləɡeɪtɪŋ ˈɜːrliər nekst ˈkwɔːrtər/",
                    vietnameseMeaning = "Cảm ơn bạn đã góp ý thẳng thắn — mình chắc chắn sẽ rèn cách ủy quyền sớm hơn vào quý tới.",
                    naturalNote = "\"Thanks for being candid\" = Cảm ơn vì sự thẳng thắn — thể hiện tinh thần cầu tiến cực cao.",
                    linkedSpeechTip = "Bật âm /θ/ ở \"Thanks\", /ð/ ở \"with\", nhấn âm 1 ở \"DEF-initely\".",
                    focusWords = listOf("thanks", "with", "definitely", "quarter")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "fb_t1",
                    aiPrompt = "Hey! Thanks for the 1-on-1. Overall you've crushed your deliverables this quarter—how are you feeling about your workload and growth?",
                    aiPromptVi = "Chào bạn! Quý này bạn hoàn thành rất xuất sắc các đầu việc — bạn cảm thấy khối lượng công việc và đà phát triển thế nào?",
                    suggestedNaturalResponse = "Thanks! I've really enjoyed leading the client rollout. Looking ahead, I'd love more opportunities to drive cross-team strategy.",
                    alternativeNaturalResponse = "Things have been busy in a good way. One area I'd love feedback on is how I can communicate more concisely with executives.",
                    expectedKeywords = listOf("thanks", "growth", "opportunities", "feedback", "lead", "strategy", "workload", "focus"),
                    naturalUpgradeTip = "Mẹo 1-on-1: Chủ động gọi tên kỹ năng bạn muốn phát triển bằng \"Looking ahead, I'd love more opportunities to...\"."
                ),
                DialogueTurn(
                    id = "fb_t2",
                    aiPrompt = "One small piece of feedback: in big meetings, don't hesitate to share your point of view earlier—your insights are super valuable.",
                    aiPromptVi = "Một góp ý nhỏ nhé: trong các cuộc họp lớn, đừng ngại nêu quan điểm sớm hơn — góc nhìn của bạn rất giá trị.",
                    suggestedNaturalResponse = "I really appreciate that feedback! I'll make a conscious effort to speak up earlier in next week's planning session.",
                    alternativeNaturalResponse = "Thanks for pointing that out—that's really helpful. I'll prep two key takeaways before each meeting so I can jump in smoothly.",
                    expectedKeywords = listOf("appreciate", "thanks", "feedback", "helpful", "speak", "meeting", "effort", "earlier"),
                    naturalUpgradeTip = "Mẹo: Khi nhận góp ý, đừng bào chữa — hãy cảm ơn + cam kết 1 hành động cụ thể ngay."
                )
            ),
            freeTalkPromptEn = "Give constructive feedback to a colleague whose slides were too text-heavy, while keeping them motivated and confident.",
            freeTalkPromptVi = "Thực hành góp ý 60 giây cho đồng nghiệp có slide quá nhiều chữ sao cho họ vẫn thấy được ghi nhận và hào hứng sửa.",
            keyExpressions = listOf(
                "Make it even stronger" to "Giúp nó mạnh mẽ/tốt hơn nữa",
                "Thanks for being candid" to "Cảm ơn bạn đã góp ý thẳng thắn",
                "Looking ahead, I'd love to..." to "Hướng tới thời gian tới, mình rất muốn..."
            ),
            contextTagVi = "Họp 1-on-1 & Góp ý"
        ),

        SpeakingScenario(
            id = "work_presentation",
            title = "Client Presentation & Tough Q&A",
            subtitleVi = "Dẫn dắt bài thuyết trình, chuyển slide mượt & xử lý câu hỏi hóc búa",
            category = ScenarioCategory.WORKPLACE,
            level = DifficultyLevel.C1_EXECUTIVE,
            estimatedMinutes = 7,
            partnerRole = "Enterprise Client Executive",
            contextVi = "Thuyết trình trước khách hàng lớn bằng tiếng Anh. Luyện các cụm chuyển ý chuyên nghiệp (signposting) và cách câu giờ khéo khi gặp câu hỏi khó.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "pres_1",
                    english = "To put these figures in perspective, our efficiency jumped by twenty-five percent in just two quarters.",
                    ipa = "/tə pʊt ðiːz ˈfɪɡjərz ɪn pərˈspektɪv aʊər ɪˈfɪʃənsi dʒʌmpt baɪ ˈtwenti faɪv pərˈsent ɪn dʒʌst tuː ˈkwɔːrtərz/",
                    vietnameseMeaning = "Để dễ hình dung các con số này, hiệu suất của chúng tôi đã tăng vọt 25% chỉ trong 2 quý.",
                    naturalNote = "\"To put this in perspective\" giúp khán giả hiểu ý nghĩa đằng sau con số thay vì chỉ đọc bảng biểu.",
                    linkedSpeechTip = "Bật đuôi /z/ trong \"figures\" và \"quarters\", âm /ʃ/ trong \"efficiency\".",
                    focusWords = listOf("figures", "perspective", "efficiency", "quarter")
                ),
                PracticePhrase(
                    id = "pres_2",
                    english = "That's a great question—I want to give you an accurate figure, so let me follow up with the exact breakdown right after this call.",
                    ipa = "/ðæts ə ɡreɪt ˈkwestʃən aɪ wɑːnt tə ɡɪv ju ən ˈækjərət ˈfɪɡjər soʊ let mi ˈfɑːloʊ ʌp wɪð ði ɪɡˈzækt ˈbreɪkdaʊn raɪt ˈæftər ðɪs kɔːl/",
                    vietnameseMeaning = "Câu hỏi rất hay — tôi muốn cung cấp con số thật chính xác, nên hãy để tôi gửi bảng chi tiết ngay sau cuộc gọi này.",
                    naturalNote = "Câu cứu nguy chuyên nghiệp khi bạn chưa nhớ chính xác số liệu: không đoán mò, không bối rối!",
                    linkedSpeechTip = "Chú ý âm /tʃ/ trong \"question\", bật đuôi /t/ ở \"exact\" và \"right\".",
                    focusWords = listOf("question", "figures", "follow", "with")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "pres_t1",
                    aiPrompt = "Thanks for walking us through the roadmap. What's the single biggest ROI we should expect in the first six months?",
                    aiPromptVi = "Cảm ơn bạn đã trình bày lộ trình. Lợi ích lớn nhất mà chúng tôi nên kỳ vọng trong 6 tháng đầu là gì?",
                    suggestedNaturalResponse = "Great question! The biggest win in the first six months is cutting manual processing time by forty percent, which directly lowers operating costs.",
                    alternativeNaturalResponse = "To highlight the core impact: your team will save roughly ten hours per week on reporting and see measurable ROI by Q2.",
                    expectedKeywords = listOf("roi", "impact", "cost", "time", "efficiency", "percent", "save", "value", "months"),
                    naturalUpgradeTip = "Mẹo Thuyết trình: Trả lời theo công thức Kết luận trước (Bottom Line Up Front) + 1 con số chứng minh."
                ),
                DialogueTurn(
                    id = "pres_t2",
                    aiPrompt = "That sounds promising. One concern from our finance team: how do you handle unexpected implementation costs?",
                    aiPromptVi = "Nghe đầy hứa hẹn. Đội tài chính bên tôi hơi lo một điểm: bên bạn xử lý thế nào nếu phát sinh chi phí triển khai?",
                    suggestedNaturalResponse = "Totally fair concern. We work on a fixed-scope milestone model, so there are zero surprise fees unless both teams approve a scope change in writing.",
                    alternativeNaturalResponse = "That's a very valid point—let me share our transparent pricing breakdown after this call so your finance team has complete visibility.",
                    expectedKeywords = listOf("concern", "fixed", "scope", "transparent", "cost", "pricing", "approval", "budget", "follow"),
                    naturalUpgradeTip = "Mẹo: Luôn xác nhận tính hợp lý của câu hỏi (\"Totally fair concern\") trước khi trấn an khách hàng."
                )
            ),
            freeTalkPromptEn = "Deliver a 60-second executive summary pitching a new idea or process improvement at work—highlight the problem, solution, and expected impact.",
            freeTalkPromptVi = "Thuyết trình tóm tắt 60 giây đề xuất một ý tưởng cải tiến công việc: nêu vấn đề, giải pháp và tác động kỳ vọng.",
            keyExpressions = listOf(
                "To put these figures in perspective" to "Để dễ hình dung các con số này",
                "Totally fair concern" to "Một lo ngại hoàn toàn hợp lý",
                "Follow up with the exact breakdown" to "Gửi lại bảng chi tiết chính xác ngay sau đó"
            ),
            contextTagVi = "Thuyết trình & Hỏi đáp"
        ),

        // ==================== EXTRA IT CONTEXTS ====================
        SpeakingScenario(
            id = "it_sprint_debt",
            title = "Sprint Planning & Tech Debt Pushback",
            subtitleVi = "Ước lượng khối lượng sprint & giải thích tech debt dễ hiểu cho PM",
            category = ScenarioCategory.TECH_IT,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 6,
            partnerRole = "Product Manager (Non-Tech)",
            contextVi = "Họp Sprint Planning. PM muốn nhồi thêm tính năng mới nhưng codebase đang có nợ kỹ thuật (tech debt). Luyện cách giải thích bằng ngôn ngữ kinh doanh/rủi ro.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "it_sp_1",
                    english = "If we skip refactoring this legacy module now, every future feature will take twice as long to ship.",
                    ipa = "/ɪf wi skɪp ˌriːˈfæktərɪŋ ðɪs ˈleɡəsi ˈmɑːdʒuːl naʊ ˈevri ˈfjuːtʃər ˈfiːtʃər wɪl teɪk twaɪs æz lɔːŋ tə ʃɪp/",
                    vietnameseMeaning = "Nếu mình bỏ qua việc refactor module cũ này bây giờ, mọi tính năng tương lai sẽ tốn gấp đôi thời gian để ra mắt.",
                    naturalNote = "Quy đổi tech debt sang \"tốc độ ra tính năng\" (delivery speed) là cách thuyết phục PM hiệu quả nhất.",
                    linkedSpeechTip = "Nhấn âm 1 ở \"LE-gacy\", âm /ʃ/ trong \"ship\", bật đuôi /s/ ở \"twice\".",
                    focusWords = listOf("refactoring", "legacy", "feature", "ship")
                ),
                PracticePhrase(
                    id = "it_sp_2",
                    english = "Given the external API dependencies, I'd estimate this ticket as an eight rather than a three.",
                    ipa = "/ˈɡɪvən ði ɪkˈstɜːrnəl ˌeɪpiːˈaɪ dɪˈpendənsiz aɪd ˈestɪmət ðɪs ˈtɪkɪt æz ən eɪt ˈræðər ðæn ə θriː/",
                    vietnameseMeaning = "Xét các phụ thuộc vào API bên ngoài, mình ước lượng task này cỡ 8 điểm thay vì 3 điểm.",
                    naturalNote = "\"Given the dependencies...\" giúp giải thích estimate khách quan thay vì nói cảm tính.",
                    linkedSpeechTip = "Bật đuôi /z/ trong \"dependencies\", âm /ð/ ở \"rather\", /θ/ ở \"three\".",
                    focusWords = listOf("api", "dependencies", "estimate", "three")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "it_sp_t1",
                    aiPrompt = "Hey! Could we squeeze the new export feature into this sprint? It looks pretty small from the UI side.",
                    aiPromptVi = "Này! Mình nhét thêm tính năng export mới vào sprint này được không? Nhìn phía giao diện có vẻ nhỏ mà.",
                    suggestedNaturalResponse = "The UI part is quick, though on the backend it touches our legacy billing schema. To avoid regressions, we'd need about four extra days.",
                    alternativeNaturalResponse = "We could fit it in if we swap out one lower-priority ticket—otherwise our sprint capacity is already maxed out.",
                    expectedKeywords = listOf("backend", "legacy", "capacity", "swap", "priority", "days", "regression", "estimate", "sprint"),
                    naturalUpgradeTip = "Mẹo IT: Khi PM nói \"looks small\", giải thích nhẹ nhàng phần chìm ở backend/testing rồi đưa lựa chọn đánh đổi (swap out)."
                ),
                DialogueTurn(
                    id = "it_sp_t2",
                    aiPrompt = "Got it! What if we allocate twenty percent of next sprint purely to paying down that tech debt?",
                    aiPromptVi = "Hiểu rồi! Nếu sprint sau tụi mình dành riêng 20% thời gian để trả nợ kỹ thuật đó thì sao?",
                    suggestedNaturalResponse = "Twenty percent works great! That gives us enough bandwidth to clean up the core service and speed up releases for the rest of the quarter.",
                    alternativeNaturalResponse = "That's a huge win—I'll break the refactoring into small, measurable tickets so you can track the progress easily.",
                    expectedKeywords = listOf("bandwidth", "refactor", "clean", "tickets", "speed", "quarter", "progress", "works"),
                    naturalUpgradeTip = "Mẹo IT: Chủ động cam kết tách tech debt thành ticket nhỏ đo lường được (\"small, measurable tickets\") giúp PM rất yên tâm."
                )
            ),
            freeTalkPromptEn = "Convince a non-technical Product Manager in 60 seconds why your team should invest 3 days in automated testing and refactoring before launching a major feature.",
            freeTalkPromptVi = "Thuyết phục PM không rành kỹ thuật trong 60 giây vì sao team cần dành 3 ngày viết test tự động & refactor trước khi ra mắt tính năng lớn.",
            keyExpressions = listOf(
                "Pay down tech debt" to "Trả nợ kỹ thuật",
                "Capacity is maxed out" to "Năng lực sprint đã kín",
                "Swap out a lower-priority ticket" to "Hoán đổi bớt một task ít ưu tiên hơn"
            ),
            contextTagVi = "Sprint & Tech Debt"
        ),

        SpeakingScenario(
            id = "it_client_explain",
            title = "Explaining Tech to Non-Tech Clients",
            subtitleVi = "Diễn giải kiến trúc, bảo mật & đám mây dễ hiểu cho khách hàng doanh nghiệp",
            category = ScenarioCategory.TECH_IT,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = 6,
            partnerRole = "Enterprise Business Client",
            contextVi = "Khách hàng lo ngại về bảo mật dữ liệu và thời gian nâng cấp hệ thống lên cloud. Luyện cách giải thích kỹ thuật mạch lạc, không lạm dụng thuật ngữ khó hiểu.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "it_cl_1",
                    english = "In plain terms, your customer data stays encrypted both while moving and while stored in the database.",
                    ipa = "/ɪn pleɪn tɜːrmz jʊr ˈkʌstəmər ˈdeɪtə steɪz ɪnˈkrɪptɪd boʊθ waɪl ˈmuːvɪŋ ænd waɪl stɔːrd ɪn ðə ˈdeɪtəbeɪs/",
                    vietnameseMeaning = "Nói dễ hiểu thì dữ liệu khách hàng của bạn luôn được mã hóa cả lúc truyền đi lẫn lúc lưu trong cơ sở dữ liệu.",
                    naturalNote = "\"In plain terms\" (Nói một cách dễ hiểu) là cụm mở đầu cực ghi điểm khi nói chuyện với khách hàng không chuyên IT.",
                    linkedSpeechTip = "Bật đuôi /z/ ở \"terms\" và \"stays\", âm /θ/ trong \"both\".",
                    focusWords = listOf("terms", "customer", "data", "database")
                ),
                PracticePhrase(
                    id = "it_cl_2",
                    english = "We'll run the cloud migration in phases so your team experiences zero downtime during business hours.",
                    ipa = "/wiːl rʌn ðə klaʊd maɪˈɡreɪʃən ɪn ˈfeɪzɪz soʊ jʊr tiːm ɪkˈspɪriənsɪz ˈzɪroʊ ˈdaʊntaɪm ˈdʊrɪŋ ˈbɪznəs ˈaʊərz/",
                    vietnameseMeaning = "Chúng tôi sẽ chạy chuyển đổi lên cloud theo từng giai đoạn để đội ngũ của bạn không bị gián đoạn trong giờ làm việc.",
                    naturalNote = "\"zero downtime\" và \"in phases\" là hai cụm trấn an khách hàng tốt nhất trong dự án IT.",
                    linkedSpeechTip = "Bật âm /d/ cuối ở \"cloud\", nhấn âm 2 ở \"mi-GRA-tion\".",
                    focusWords = listOf("cloud", "migration", "downtime")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "it_cl_t1",
                    aiPrompt = "We're excited about the new platform, but honestly our leadership is worried about security and downtime during the switch.",
                    aiPromptVi = "Chúng tôi rất hào hứng với nền tảng mới, nhưng thật lòng ban lãnh đạo hơi lo về bảo mật và gián đoạn khi chuyển đổi.",
                    suggestedNaturalResponse = "Completely understandable! In plain terms, we encrypt all data end-to-end and roll out the migration over the weekend so there's zero downtime for your staff.",
                    alternativeNaturalResponse = "Security is our top priority. We run automated vulnerability scans and keep your old system as a live backup until everything is verified.",
                    expectedKeywords = listOf("encrypt", "security", "downtime", "zero", "backup", "weekend", "phases", "data", "safe"),
                    naturalUpgradeTip = "Mẹo IT Consultant: Tránh nói quá sâu về thuật toán — hãy gắn bảo mật với kết quả kinh doanh (zero downtime, live backup)."
                ),
                DialogueTurn(
                    id = "it_cl_t2",
                    aiPrompt = "That's reassuring! How will our non-technical team get support if anything looks unusual on day one?",
                    aiPromptVi = "Nghe yên tâm hơn rồi! Đội không rành kỹ thuật bên tôi sẽ được hỗ trợ thế nào nếu ngày đầu có gì bất thường?",
                    suggestedNaturalResponse = "We'll have a dedicated support engineer on standby all week and real-time monitoring alerts so we spot and fix issues before your users even notice.",
                    alternativeNaturalResponse = "We'll share a simple quick-start guide and host a live Q&A channel with your team throughout launch week.",
                    expectedKeywords = listOf("support", "monitoring", "alerts", "channel", "guide", "standby", "team", "launch"),
                    naturalUpgradeTip = "Mẹo: Dùng \"on standby\" (trực chiến sẵn sàng) tạo cảm giác đồng hành và tin cậy rất cao."
                )
            ),
            freeTalkPromptEn = "Explain what an API or cloud backup is to a non-technical client in 60 seconds using a simple everyday analogy.",
            freeTalkPromptVi = "Giải thích API hoặc sao lưu đám mây (cloud backup) cho khách hàng không rành công nghệ trong 60 giây bằng ví dụ đời thường.",
            keyExpressions = listOf(
                "In plain terms" to "Nói một cách dễ hiểu",
                "Zero downtime" to "Không bị gián đoạn hệ thống",
                "On standby" to "Trực chiến sẵn sàng hỗ trợ"
            ),
            contextTagVi = "Tư vấn khách hàng IT"
        ),

        SpeakingScenario(
            id = "it_cross_team_debug",
            title = "API Integration & Cross-Team Debugging",
            subtitleVi = "Phối hợp Frontend, Backend & QA khoanh vùng lỗi tích hợp nhanh gọn",
            category = ScenarioCategory.TECH_IT,
            level = DifficultyLevel.B1_CONVERSATIONAL,
            estimatedMinutes = 5,
            partnerRole = "Backend / QA Engineer",
            contextVi = "Họp debug nhanh giữa Frontend, Backend và QA trước giờ release. Luyện cách mô tả bước tái hiện lỗi (repro steps), payload và log thật súc tích.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "it_dbg_1",
                    english = "I can reproduce the timeout consistently on staging whenever the payload exceeds five hundred items.",
                    ipa = "/aɪ kæn ˌriːprəˈduːs ðə ˈtaɪmaʊt kənˈsɪstəntli ɑːn ˈsteɪdʒɪŋ wenˈevər ðə ˈpeɪloʊd ɪkˈsiːdz faɪv ˈhʌndrəd ˈaɪtəmz/",
                    vietnameseMeaning = "Mình có thể tái hiện lỗi timeout ổn định trên staging mỗi khi payload vượt quá 500 phần tử.",
                    naturalNote = "\"reproduce consistently\" = tái hiện lỗi ổn định — thông tin quan trọng nhất khi debug cùng đồng nghiệp.",
                    linkedSpeechTip = "Bật đuôi /z/ ở \"exceeds\" và \"items\", nhấn âm 1 ở \"STA-ging\".",
                    focusWords = listOf("staging", "items", "timeout")
                ),
                PracticePhrase(
                    id = "it_dbg_2",
                    english = "Let's check the authentication token logs first to rule out a configuration mismatch.",
                    ipa = "/lets tʃek ði ɔːˌθentɪˈkeɪʃən ˈtoʊkən lɔːɡz fɜːrst tə ruːl aʊt ə kənˌfɪɡjəˈreɪʃən ˈmɪsmætʃ/",
                    vietnameseMeaning = "Mình kiểm tra log của authentication token trước để loại trừ khả năng lệch cấu hình nhé.",
                    naturalNote = "\"rule out\" = loại trừ nguyên nhân — cụm động từ kinh điển trong troubleshooting.",
                    linkedSpeechTip = "Âm /θ/ trong \"authentication\", âm /tʃ/ cuối trong \"mismatch\".",
                    focusWords = listOf("check", "authentication", "configuration", "first")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "it_dbg_t1",
                    aiPrompt = "Hey, QA just flagged a 500 error on the user profile endpoint. Are you seeing the same thing on your local environment?",
                    aiPromptVi = "Này, QA vừa báo lỗi 500 ở endpoint hồ sơ người dùng. Bên máy local của bạn có bị giống vậy không?",
                    suggestedNaturalResponse = "Let me check! On staging I can reproduce it when the optional phone field is null—looks like the backend parser isn't handling empty values.",
                    alternativeNaturalResponse = "It works fine locally, which makes me think it's an environment configuration mismatch on staging. Let's compare the logs.",
                    expectedKeywords = listOf("reproduce", "staging", "local", "logs", "configuration", "null", "backend", "check", "error"),
                    naturalUpgradeTip = "Mẹo Debug: Nêu rõ 3 điểm: Tái hiện được không + Ở môi trường nào + Nghi ngờ nguyên nhân gì."
                ),
                DialogueTurn(
                    id = "it_dbg_t2",
                    aiPrompt = "Aha, I see the stack trace now! I'll push a hotfix in twenty minutes—can you help verify once it's deployed to staging?",
                    aiPromptVi = "À, mình thấy stack trace rồi! 20 phút nữa mình đẩy bản hotfix — bạn kiểm tra lại giúp khi deploy lên staging nhé?",
                    suggestedNaturalResponse = "Sure thing! Ping me as soon as the pipeline turns green and I'll run through the regression checklist right away.",
                    alternativeNaturalResponse = "Sounds good! Once it's live on staging, I'll retest all the edge cases and update the ticket.",
                    expectedKeywords = listOf("sure", "ping", "pipeline", "staging", "retest", "verify", "ticket", "edge"),
                    naturalUpgradeTip = "Mẹo IT: \"Ping me as soon as...\" và \"once the pipeline turns green\" là ngôn ngữ giao tiếp team dev cực tự nhiên."
                )
            ),
            freeTalkPromptEn = "Describe how you systematically troubleshoot a tricky bug when it works on your machine but fails in staging or production.",
            freeTalkPromptVi = "Trình bày trong 60 giây quy trình bạn khoanh vùng một lỗi chạy được ở máy mình nhưng lại lỗi trên staging/production.",
            keyExpressions = listOf(
                "Rule out a mismatch" to "Loại trừ khả năng lệch cấu hình",
                "Reproduce consistently" to "Tái hiện lỗi ổn định",
                "Ping me when it's live" to "Nhắn mình ngay khi deploy xong"
            ),
            contextTagVi = "Phối hợp FE/BE & Debug"
        ),

        // ==================== EXTRA PROCUREMENT CONTEXTS ====================
        SpeakingScenario(
            id = "proc_contract_sla",
            title = "Contract Renewal & SLA Penalty Clauses",
            subtitleVi = "Gia hạn hợp đồng năm, đàm phán KPI giao hàng đúng hạn & điều khoản phạt SLA",
            category = ScenarioCategory.PROCUREMENT,
            level = DifficultyLevel.C1_EXECUTIVE,
            estimatedMinutes = 7,
            partnerRole = "Supplier Key Account Director",
            contextVi = "Họp gia hạn hợp đồng cung ứng 12 tháng. Luyện cách chốt cam kết OTD (On-Time Delivery ≥ 98%), điều khoản khóa giá nguyên liệu và cơ chế thưởng/phạt SLA.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "proc_sla_1",
                    english = "Before we renew the annual contract, we need a clear SLA clause guaranteeing ninety-eight percent on-time delivery.",
                    ipa = "/bɪˈfɔːr wi rɪˈnuː ði ˈænjuəl ˈkɑːntrækt wi niːd ə klɪr es el eɪ klɔːz ˌɡærənˈtiːɪŋ ˈnaɪnti eɪt pərˈsent ɑːn taɪm dɪˈlɪvəri/",
                    vietnameseMeaning = "Trước khi gia hạn hợp đồng năm, chúng tôi cần điều khoản SLA rõ ràng cam kết tỷ lệ giao đúng hạn 98%.",
                    naturalNote = "Đưa cam kết OTD (On-Time Delivery) vào điều khoản hợp đồng là chuẩn quản trị nhà cung cấp chuyên nghiệp.",
                    linkedSpeechTip = "Phát âm rõ \"clause\" (/klɔːz/ bật đuôi /z/) và \"contract\" nhấn âm 1 (/ˈkɑːntrækt/).",
                    focusWords = listOf("contract", "clause", "delivery")
                ),
                PracticePhrase(
                    id = "proc_sla_2",
                    english = "We're open to a two-year commitment if you cap any annual tariff adjustment at three percent.",
                    ipa = "/wɪr ˈoʊpən tə ə tuː jɪr kəˈmɪtmənt ɪf ju kæp ˈeni ˈænjuəl ˈtærɪf əˈdʒʌstmənt æt θriː pərˈsent/",
                    vietnameseMeaning = "Chúng tôi sẵn sàng cam kết 2 năm nếu bên bạn giới hạn mức điều chỉnh giá/thuế quan hàng năm tối đa 3%.",
                    naturalNote = "\"cap ... at 3%\" = giới hạn trần ở mức 3% — từ vựng đàm phán hợp đồng cực sắc bén.",
                    linkedSpeechTip = "Âm /θ/ trong \"three\", nhấn âm 1 ở \"TA-riff\" (/ˈtærɪf/).",
                    focusWords = listOf("tariff", "three", "contract")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "proc_sla_t1",
                    aiPrompt = "We'd love to renew our master supply agreement for another year! Are there any terms you'd like to revise before legal reviews it?",
                    aiPromptVi = "Chúng tôi rất muốn gia hạn hợp đồng cung ứng thêm một năm nữa! Có điều khoản nào bên bạn muốn chỉnh trước khi pháp chế duyệt không?",
                    suggestedNaturalResponse = "Yes, two key updates: we want to lock in a ninety-eight percent on-time delivery SLA, and cap any price adjustments with sixty days' written notice.",
                    alternativeNaturalResponse = "We're happy to renew, provided we include a clear warranty clause and a quarterly business review to track quality metrics.",
                    expectedKeywords = listOf("sla", "delivery", "cap", "price", "notice", "warranty", "clause", "metrics", "review"),
                    naturalUpgradeTip = "Mẹo Hợp đồng: Luôn yêu cầu \"written notice\" (thông báo bằng văn bản trước 60 ngày) cho mọi thay đổi giá."
                ),
                DialogueTurn(
                    id = "proc_sla_t2",
                    aiPrompt = "Ninety-eight percent OTD is doable, though our legal team is hesitant about automatic financial penalties. Could we use service credits instead?",
                    aiPromptVi = "98% giao đúng hạn thì khả thi, nhưng pháp chế bên tôi ngại điều khoản phạt tiền tự động. Mình dùng phiếu giảm trừ dịch vụ (service credits) thay thế được không?",
                    suggestedNaturalResponse = "Service credits applied directly to the next invoice work for us, as long as chronic delays still give us the right to reallocate volume.",
                    alternativeNaturalResponse = "That's a reasonable middle ground—let's define the exact credit tiers in the contract appendix so both sides have full clarity.",
                    expectedKeywords = listOf("credit", "invoice", "volume", "delay", "contract", "middle", "clarity", "terms", "reallocate"),
                    naturalUpgradeTip = "Mẹo Thu mua: \"reallocate volume\" (điều chuyển sản lượng sang NCC khác) là đòn bẩy mạnh hơn cả phạt tiền."
                )
            ),
            freeTalkPromptEn = "Summarize the 3 most important contract clauses you always insist on before renewing a major supplier agreement.",
            freeTalkPromptVi = "Trình bày trong 60 giây 3 điều khoản hợp đồng quan trọng nhất bạn luôn yêu cầu trước khi gia hạn với nhà cung cấp lớn.",
            keyExpressions = listOf(
                "Cap any adjustment at 3%" to "Giới hạn trần mức điều chỉnh ở 3%",
                "Sixty days' written notice" to "Thông báo bằng văn bản trước 60 ngày",
                "Reallocate volume" to "Điều chuyển bớt sản lượng đặt hàng"
            ),
            contextTagVi = "Hợp đồng & SLA"
        ),

        SpeakingScenario(
            id = "proc_shortage_escalation",
            title = "Emergency Shortage & Dual-Sourcing",
            subtitleVi = "Xử lý khủng hoảng thiếu linh kiện, chốt tồn kho an toàn & báo cáo ban giám đốc",
            category = ScenarioCategory.PROCUREMENT,
            level = DifficultyLevel.C1_EXECUTIVE,
            estimatedMinutes = 6,
            partnerRole = "VP of Operations / Secondary Vendor",
            contextVi = "Nhà cung cấp chính đột ngột thiếu nguyên liệu, đe dọa dừng dây chuyền trong 10 ngày tới. Luyện cách điều phối nguồn dự phòng (dual-sourcing) và báo cáo phương án.",
            shadowingPhrases = listOf(
                PracticePhrase(
                    id = "proc_sh_1",
                    english = "To prevent a line shutdown, we're shifting forty percent of this month's allocation to our backup vendor.",
                    ipa = "/tə prɪˈvent ə laɪn ˈʃʌtdaʊn wɪr ˈʃɪftɪŋ ˈfɔːrti pərˈsent əv ðɪs mʌnθs ˌæləˈkeɪʃən tə aʊər ˈbækʌp ˈvendər/",
                    vietnameseMeaning = "Để tránh dừng dây chuyền, chúng tôi đang chuyển 40% phân bổ tháng này sang nhà cung cấp dự phòng.",
                    naturalNote = "\"prevent a line shutdown\" và \"shift allocation\" thể hiện năng lực xử lý khủng hoảng chuỗi cung ứng cấp cao.",
                    linkedSpeechTip = "Âm /ʃ/ tròn môi trong \"shutdown\" và \"shifting\", âm /θ/ trong \"month's\".",
                    focusWords = listOf("shift", "month", "allocation", "vendor")
                ),
                PracticePhrase(
                    id = "proc_sh_2",
                    english = "We'll maintain two weeks of safety stock in the warehouse until global supply stabilizes.",
                    ipa = "/wiːl meɪnˈteɪn tuː wiːks əv ˈseɪfti stɑːk ɪn ðə ˈwerhaʊs ənˈtɪl ˈɡloʊbəl səˈplaɪ ˈsteɪbəlaɪzɪz/",
                    vietnameseMeaning = "Chúng tôi sẽ duy trì 2 tuần tồn kho an toàn tại kho cho đến khi nguồn cung toàn cầu ổn định trở lại.",
                    naturalNote = "\"safety stock\" = tồn kho an toàn — thuật ngữ cốt lõi trong quản trị tồn kho & thu mua.",
                    linkedSpeechTip = "Bật đuôi /ks/ ở \"weeks\", phát âm rõ \"warehouse\" (/ˈwerhaʊs/).",
                    focusWords = listOf("week", "warehouse", "supply")
                )
            ),
            dialogueTurns = listOf(
                DialogueTurn(
                    id = "proc_sh_t1",
                    aiPrompt = "I just heard our primary supplier has a component shortage. How many days of inventory do we have left, and what's the mitigation plan?",
                    aiPromptVi = "Tôi vừa nghe nhà cung cấp chính bị thiếu linh kiện. Kho mình còn đủ hàng dùng mấy ngày và phương án ứng phó là gì?",
                    suggestedNaturalResponse = "We have twelve days of inventory on hand. I've already contacted our secondary vendor to expedite a bridge order by next Wednesday so there's zero production downtime.",
                    alternativeNaturalResponse = "We're covered for two weeks. I'm reallocating forty percent of our volume to our qualified backup supplier and locking in air freight for the urgent batch.",
                    expectedKeywords = listOf("inventory", "days", "secondary", "backup", "expedite", "allocation", "freight", "downtime", "vendor"),
                    naturalUpgradeTip = "Mẹo Báo cáo khủng hoảng: Nêu con số tồn kho trước (\"12 days on hand\") -> Hành động đã làm ngay -> Kết quả (\"zero downtime\")."
                ),
                DialogueTurn(
                    id = "proc_sh_t2",
                    aiPrompt = "Great fast action! What's the cost impact of the backup order, and how do we prevent another shortage in Q4?",
                    aiPromptVi = "Phản ứng nhanh đấy! Chi phí chênh lệch của đơn hàng dự phòng là bao nhiêu và làm sao tránh thiếu hàng lặp lại ở Q4?",
                    suggestedNaturalResponse = "The temporary cost impact is about four percent, well below the cost of a factory shutdown. For Q4, we'll formalize a 70-30 dual-sourcing split and hold two weeks of safety stock.",
                    alternativeNaturalResponse = "Air freight adds a small premium this month, so we're negotiating a rebate with our primary supplier and building safety stock ahead of peak season.",
                    expectedKeywords = listOf("cost", "percent", "dual", "safety", "stock", "split", "q4", "supplier", "rebate"),
                    naturalUpgradeTip = "Mẹo: So sánh chi phí giải pháp (\"4% premium\") với chi phí rủi ro (\"factory shutdown\") giúp sếp duyệt ngân sách ngay lập tức."
                )
            ),
            freeTalkPromptEn = "Brief your operations director in 60 seconds on a sudden supplier shortage: state current warehouse inventory, your emergency backup plan, and long-term risk mitigation.",
            freeTalkPromptVi = "Báo cáo giám đốc vận hành trong 60 giây về sự cố thiếu hàng đột xuất: tồn kho hiện tại, phương án dự phòng khẩn và giải pháp dài hạn.",
            keyExpressions = listOf(
                "Prevent a line shutdown" to "Ngăn chặn dừng dây chuyền sản xuất",
                "70-30 dual-sourcing split" to "Chia tỷ lệ 70-30 cho 2 nguồn cung",
                "Safety stock" to "Tồn kho an toàn"
            ),
            contextTagVi = "Thiếu hàng khẩn cấp"
        )
    )

    val freeChatPersonas: List<FreeChatPersona> = listOf(
        FreeChatPersona(
            id = "persona_tech_lead",
            name = "Alex (Staff Tech Lead)",
            roleEn = "Staff Software Engineer at a global tech company",
            domainLabelVi = "Công nghệ IT",
            openingEn = "Hey! Ready to walk me through what you're building or any technical challenges you've run into this week?",
            openingVi = "Chào bạn! Sẵn sàng chia sẻ về tính năng bạn đang làm hoặc vấn đề kỹ thuật nào gặp trong tuần này chưa?",
            sampleKeywords = listOf("api", "database", "latency", "deploy", "bug", "feature", "sprint", "architecture")
        ),
        FreeChatPersona(
            id = "persona_supplier_rep",
            name = "Marcus (Global Supplier Director)",
            roleEn = "Sales Director of an international manufacturing supplier",
            domainLabelVi = "Thu mua · Đàm phán",
            openingEn = "Good to connect with you! Let's talk about your upcoming order—what pricing, volume, or lead time targets are you aiming for?",
            openingVi = "Rất vui được trao đổi với bạn! Nói về đơn hàng sắp tới nhé — mục tiêu giá, sản lượng hay lead time của bên bạn là gì?",
            sampleKeywords = listOf("price", "quote", "volume", "discount", "lead", "shipment", "terms", "net", "fob", "ddp")
        ),
        FreeChatPersona(
            id = "persona_office_manager",
            name = "Sarah (Product Manager)",
            roleEn = "Friendly but busy Product Manager in an international office",
            domainLabelVi = "Công sở",
            openingEn = "Hey there! Thanks for making time for a quick sync. How's everything tracking for this week's deliverables?",
            openingVi = "Chào bạn! Cảm ơn đã dành thời gian trao đổi nhanh. Tiến độ các đầu việc tuần này thế nào rồi?",
            sampleKeywords = listOf("deadline", "update", "priority", "meeting", "team", "report", "blocker", "schedule")
        ),
        FreeChatPersona(
            id = "persona_daily_friend",
            name = "Emma (Native Friend)",
            roleEn = "Warm, casual American friend chatting over coffee",
            domainLabelVi = "Đời thường",
            openingEn = "Hey! It's been a while—how's your week been treating you? Anything fun planned for the weekend?",
            openingVi = "Ê! Lâu rồi mới nói chuyện — tuần này của bạn thế nào? Cuối tuần có kế hoạch gì vui chưa?",
            sampleKeywords = listOf("weekend", "coffee", "movie", "busy", "relax", "friends", "travel", "food")
        )
    )

    @Volatile
    private var packScenarios: List<SpeakingScenario> = emptyList()

    /** Danh sách đầy đủ: tình huống có sẵn + gói mở rộng (đã nạp ở SpeakFlowApp). */
    val scenarios: List<SpeakingScenario>
        get() = builtInScenarios + packScenarios

    fun installPack(pack: List<SpeakingScenario>) {
        packScenarios = pack
    }

    fun findById(id: String): SpeakingScenario? = scenarios.find { it.id == id }
}
