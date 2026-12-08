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

    val scenarios: List<SpeakingScenario> = listOf(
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
            )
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

    fun findById(id: String): SpeakingScenario? = scenarios.find { it.id == id }
}
