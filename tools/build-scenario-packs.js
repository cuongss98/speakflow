#!/usr/bin/env node
/**
 * Dựng gói tình huống từ spec gọn (tools/content-src/*.json) thành asset của app.
 *
 *   node tools/build-scenario-packs.js [thư-mục-spec]
 *
 * Đầu ra (idempotent, chạy lại được nhiều lần):
 *   app/src/main/assets/scenarios/speaknow_pack.json        150 tình huống tab "Nói nhanh"
 *   app/src/main/assets/academy/lessons_pack_*.json          150 bài tab "Học" (6 file)
 *   app/src/main/assets/academy/curriculum_index.json        thêm 6 chủ đề + 150 bài (id PK_*)
 *
 * IPA để trống ("") – app tự sinh khi nạp bằng PhonemeDictionary.
 */
const fs = require("fs");
const path = require("path");

const ROOT = path.resolve(__dirname, "..");
const SPEC_DIR = path.resolve(process.argv[2] || path.join(__dirname, "content-src"));
const ASSETS = path.join(ROOT, "app/src/main/assets");

// ---------- helpers ----------
const hash = s => { let h = 2166136261; for (const c of s) { h ^= c.charCodeAt(0); h = Math.imul(h, 16777619); } return h >>> 0; };
const shuffled = (arr, seed) => {
  const a = arr.slice(); let x = hash(seed) || 1;
  for (let i = a.length - 1; i > 0; i--) { x = (Math.imul(x, 1103515245) + 12345) >>> 0; const j = x % (i + 1); [a[i], a[j]] = [a[j], a[i]]; }
  return a;
};
const readSpecs = prefix => {
  const out = [];
  for (const f of fs.readdirSync(SPEC_DIR).sort()) {
    if (!f.endsWith(".json")) continue;
    const arr = JSON.parse(fs.readFileSync(path.join(SPEC_DIR, f), "utf8"));
    if (Array.isArray(arr)) out.push(...arr.filter(s => s.id && s.id.startsWith(prefix)));
  }
  const seen = new Set();
  return out.filter(s => !seen.has(s.id) && seen.add(s.id)).sort((a, b) => a.id.localeCompare(b.id));
};
const num = id => parseInt(id.replace(/\D/g, ""), 10);
const words = s => (s.toLowerCase().match(/[a-z']{4,}/g) || []);

// ---------- Nói nhanh ----------
const CATEGORY = { OFFICE: "WORKPLACE", BUSINESS: "BUSINESS", IT: "TECH_IT", TRAVEL: "TRAVEL", SOCIAL: "SOCIAL", LOVE: "LOVE", FAMILY: "FAMILY" };
function nnLevel(id) {
  const n = num(id);
  if (id.startsWith("nn_b")) return "A2_BASIC";
  if (id.startsWith("nn_i")) return n <= 25 ? "B1_CONVERSATIONAL" : "B2_FLUENT";
  return "C1_EXECUTIVE";
}
function buildScenario(s) {
  return {
    id: s.id,
    title: s.titleEn,
    subtitleVi: s.titleVi,
    category: CATEGORY[s.topic],
    level: nnLevel(s.id),
    estimatedMinutes: s.minutes,
    partnerRole: s.partner,
    contextVi: s.contextVi,
    shadowingPhrases: s.phrases.map((p, i) => ({
      id: `${s.id}_p${i + 1}`, english: p.en, ipa: "", vietnameseMeaning: p.vi,
      naturalNote: p.noteVi, linkedSpeechTip: p.tipVi, focusWords: p.focus
    })),
    dialogueTurns: s.turns.map((t, i) => ({
      id: `${s.id}_t${i + 1}`, aiPrompt: t.ai, aiPromptVi: t.aiVi,
      suggestedNaturalResponse: t.you, alternativeNaturalResponse: t.alt,
      expectedKeywords: t.kw, naturalUpgradeTip: t.tipVi
    })),
    freeTalkPromptEn: s.freeEn,
    freeTalkPromptVi: s.freeVi,
    keyExpressions: s.key.map(([a, b]) => ({ first: a, second: b })),
    contextTagVi: s.tag,
    isCustom: false
  };
}

// ---------- Học ----------
const PILLAR = { OFFICE: "WORKPLACE_ENGLISH", BUSINESS: "PROFESSIONAL_COMMUNICATION", TRAVEL: "DAILY_COMMUNICATION", SOCIAL: "DAILY_COMMUNICATION", LOVE: "DAILY_COMMUNICATION", FAMILY: "DAILY_COMMUNICATION" };
const TOPIC = {
  OFFICE: ["T_PK_OFFICE", "Office Situations", "Tình huống công sở", "Họp, nhờ vả, phản hồi và xử lý va chạm nơi văn phòng."],
  BUSINESS: ["T_PK_BUSINESS", "Business, IT & Trade", "Công việc, IT & thương mại", "Đàm phán, báo cáo, kỹ thuật và mua bán với đối tác quốc tế."],
  TRAVEL: ["T_PK_TRAVEL", "Travel Situations", "Du lịch & di chuyển", "Khách sạn, chuyến bay, tour và những sự cố khi đi xa."],
  SOCIAL: ["T_PK_SOCIAL", "Social Situations", "Giao tiếp xã hội", "Làm quen, mời, từ chối khéo và khác biệt văn hóa."],
  LOVE: ["T_PK_LOVE", "Love & Relationships", "Tình yêu & các mối quan hệ", "Hẹn hò, bày tỏ cảm xúc, hiểu lầm và chia sẻ kỳ vọng."],
  FAMILY: ["T_PK_FAMILY", "Modern Family Life", "Gia đình hiện đại", "Chia việc nhà, nuôi dạy con, chăm sóc bố mẹ và đại gia đình."]
};
function hLevel(id) {
  const n = num(id);
  if (id.startsWith("PK_B")) return n <= 25 ? "FOUNDATION" : "ELEMENTARY";
  if (id.startsWith("PK_M")) return n <= 25 ? "PRE_INTERMEDIATE" : "INTERMEDIATE";
  return n <= 17 ? "UPPER_INTERMEDIATE" : n <= 34 ? "ADVANCED" : "PROFICIENT";
}
function posInLevel(id) {
  const n = num(id);
  if (id.startsWith("PK_A")) return n <= 17 ? n : n <= 34 ? n - 17 : n - 34;
  return n <= 25 ? n : n - 25;
}
function hDifficulty(id) {
  const n = num(id);
  if (id.startsWith("PK_B")) return n <= 25 ? 1 : 2;
  if (id.startsWith("PK_M")) return n <= 25 ? 3 : 3;
  return n <= 17 ? 4 : 5;
}
function hFile(id) {
  const n = num(id);
  const g = id.startsWith("PK_B") ? "basic" : id.startsWith("PK_M") ? "mid" : "adv";
  return `lessons_pack_${g}_${n <= 25 ? 1 : 2}.json`;
}
const kwFromText = t => { const w = words(t); return w.length ? [[w[0]], [w[w.length - 1]]] : [["the"], ["you"]]; };

function buildLesson(s) {
  const L = s.id.toLowerCase();
  const ex = (suffix) => `ex_${L}_${suffix}`;
  const opt = (arr, key) => shuffled(arr, s.id + key);
  const lesson = {
    id: s.id, topicId: TOPIC[s.topic][0], pillarId: PILLAR[s.topic], levelId: hLevel(s.id),
    difficulty: hDifficulty(s.id), estimatedMinutes: s.minutes,
    title: s.titleEn, subtitleVi: s.subtitleVi,
    learningObjectivesVi: s.objectivesVi, realLifeScenarioVi: s.realLifeVi, expectedSpeakingOutcomeVi: s.outcomeVi,
    warmUp: {
      situationVi: s.warm.situationVi, openQuestionEn: s.warm.qEn, openQuestionVi: s.warm.qVi,
      sampleAnswerEn: s.warm.aEn, sampleAnswerVi: s.warm.aVi, activationPromptsEn: s.warm.prompts,
      miniDialogue: s.dlg.lines.slice(0, 2).map(([speaker, english, vietnamese]) => ({ speaker, english, vietnamese }))
    },
    expressions: s.expr.map((e, i) => ({
      id: `exp_${L}_${i + 1}`, english: e.en, ipa: "", vietnamese: e.vi, contextVi: e.ctxVi,
      exampleEn: e.exEn, exampleVi: e.exVi, alternatives: e.alt, register: e.reg, pronunciationTipVi: e.tipVi
    })),
    vocabulary: s.vocab.map((v, i) => ({
      id: `voc_${L}_${i + 1}`, phrase: v.w, ipa: "", meaningVi: v.vi, exampleEn: v.exEn, exampleVi: v.exVi,
      collocations: v.coll, vietnameseMistakeVi: v.mistakeVi
    })),
    modelDialogue: {
      contextVi: s.dlg.ctxVi, characters: s.dlg.chars,
      lines: s.dlg.lines.map(([speaker, english, vietnamese]) => ({ speaker, english, vietnamese })),
      importantExpressions: s.dlg.impt, naturalAlternatives: s.dlg.alts, naturalnessNotesVi: s.dlg.notes
    },
    listeningExercises: [
      {
        id: ex("lis1"), type: "LISTEN_AND_CHOOSE", instructionVi: "Nghe và chọn phản hồi tự nhiên nhất.",
        difficulty: hDifficulty(s.id), promptEn: "Nghe và chọn phản hồi phù hợp:", audioTextEn: s.listen.audio,
        options: opt(s.listen.options, "lis"), expectedAnswer: s.listen.options[0], explanationVi: s.listen.why
      },
      {
        id: ex("lis2"), type: "FILL_IN_THE_BLANK", instructionVi: "Nghe câu mẫu và điền cụm còn thiếu.",
        difficulty: hDifficulty(s.id), promptEn: s.fill.promptEn, audioTextEn: s.fill.audio,
        expectedAnswer: s.fill.answer, alternativeAnswers: s.fill.alt || [], explanationVi: s.fill.why
      }
    ],
    speakingExercises: [
      {
        id: ex("spk_a"), type: "LISTEN_AND_REPEAT", practiceTag: "Practice A", instructionVi: "Nghe mẫu và lặp lại theo nhịp, chú ý nối âm và ngữ điệu.",
        difficulty: hDifficulty(s.id), promptEn: s.expr[0].en, promptVi: s.expr[0].vi, audioTextEn: s.expr[0].en,
        expectedAnswer: s.expr[0].en, explanationVi: s.expr[0].tipVi
      },
      {
        id: ex("spk_b"), type: "READ_ALOUD", practiceTag: "Practice B", instructionVi: "Đọc to câu sau bằng giọng tự tin và rõ ràng.",
        difficulty: hDifficulty(s.id), promptEn: s.dlg.lines[1][1], promptVi: s.dlg.lines[1][2], audioTextEn: s.dlg.lines[1][1],
        expectedAnswer: s.dlg.lines[1][1], explanationVi: s.expr[1] ? s.expr[1].tipVi : s.expr[0].tipVi
      },
      {
        id: ex("spk_c"), type: "TRANSLATION_PRACTICE", practiceTag: "Practice C",
        instructionVi: "Nhìn tình huống tiếng Việt và nói bằng tiếng Anh theo cách tự nhiên (không dịch từng chữ).",
        difficulty: hDifficulty(s.id), promptVi: s.tr.vi, expectedAnswer: s.tr.answer, alternativeAnswers: s.tr.alts,
        requiredKeywordGroups: s.tr.kw, mechanicalVietlishExample: s.tr.viet, explanationVi: s.tr.why
      },
      {
        id: ex("spk_d"), type: "QUESTION_AND_ANSWER", practiceTag: "Practice D", instructionVi: "Nghe câu hỏi và trả lời nhanh bằng thông tin thật của bạn.",
        difficulty: hDifficulty(s.id), promptEn: s.qa.en, promptVi: s.qa.vi, audioTextEn: s.qa.en,
        expectedAnswer: s.qa.answer, alternativeAnswers: s.qa.alts, requiredKeywordGroups: s.qa.kw, explanationVi: s.qa.why
      },
      {
        id: ex("spk_e"), type: "ROLE_PLAY", practiceTag: "Practice E", instructionVi: "Nhập vai theo tình huống và đạt mục tiêu giao tiếp.",
        difficulty: hDifficulty(s.id), rolePlayRoleVi: s.rp.roleVi, rolePlayPartnerVi: s.rp.partnerVi, rolePlayObjectiveVi: s.rp.objVi,
        rolePlayTurns: s.rp.turns.map(t => ({
          partnerLineEn: t.p, partnerLineVi: t.pVi, learnerGoalVi: t.goalVi, suggestedEn: t.sug, expectedKeywords: t.kw
        })),
        expectedAnswer: s.rp.turns.map(t => t.sug).join(" "),
        requiredKeywordGroups: s.rp.turns.map(t => t.kw)
      },
      {
        id: ex("spk_f"), type: "FREE_SPEAKING", practiceTag: "Practice F", instructionVi: `Nói tự do ${s.free.dur} giây theo cấu trúc gợi ý.`,
        difficulty: hDifficulty(s.id), promptEn: s.free.en, promptVi: s.free.vi, suggestedStructureVi: s.free.structure,
        targetDurationSec: s.free.dur, expectedAnswer: s.free.answer, requiredKeywordGroups: s.free.kw, scoringCriteriaVi: s.free.criteria
      }
    ],
    commonMistakes: s.mist.map((m, i) => ({
      id: `cm_${L}_${i + 1}`, categoryVi: m.cat, incorrectEn: m.wrong, correctEn: m.right, naturalEn: m.natural, explanationVi: m.why,
      fixExercise: {
        id: ex(`cm${i + 1}`), type: "ERROR_CORRECTION", instructionVi: "Sửa câu sai sau thành tiếng Anh chuẩn và tự nhiên:",
        difficulty: hDifficulty(s.id), promptEn: m.wrong, expectedAnswer: m.natural, alternativeAnswers: [m.right],
        requiredKeywordGroups: kwFromText(m.right), mechanicalVietlishExample: m.wrong, explanationVi: m.why
      }
    })),
    quickReviewExercises: [
      {
        id: ex("qr1"), type: "VOCABULARY_IN_CONTEXT", instructionVi: "Chọn từ/cụm đúng nhất điền vào chỗ trống:",
        difficulty: hDifficulty(s.id), promptEn: s.qr.vocabPrompt, options: opt(s.qr.vocabOptions, "qv"),
        expectedAnswer: s.qr.vocabOptions[0], explanationVi: s.qr.vocabWhy
      },
      {
        id: ex("qr2"), type: "SENTENCE_ORDERING", instructionVi: "Chạm các cụm từ theo đúng thứ tự để tạo câu tự nhiên:",
        difficulty: hDifficulty(s.id), orderingItems: s.qr.order, expectedAnswer: s.qr.order.join(" "), explanationVi: s.qr.orderWhy
      },
      {
        id: ex("qr3"), type: "MULTIPLE_CHOICE", instructionVi: "Chọn đáp án tự nhiên nhất:",
        difficulty: hDifficulty(s.id), promptEn: s.qr.mcqPrompt, options: opt(s.qr.mcqOptions, "qm"),
        expectedAnswer: s.qr.mcqOptions[0], explanationVi: s.qr.mcqWhy
      },
      {
        id: ex("qr4"), type: "SITUATION_RESPONSE", instructionVi: "Đọc tình huống và nói nhanh câu phản hồi bằng tiếng Anh:",
        difficulty: hDifficulty(s.id), promptVi: s.qr.sit.vi, expectedAnswer: s.qr.sit.answer, alternativeAnswers: s.qr.sit.alts,
        requiredKeywordGroups: s.qr.sit.kw, explanationVi: s.qr.sit.why
      }
    ],
    finalChallenge: {
      id: `fc_${L}`, scenarioVi: s.final.scenarioVi, promptEn: s.final.en, promptVi: s.final.vi, targetDurationSec: s.final.dur,
      requiredCheckpointsVi: s.final.checkpoints, requiredKeywordGroups: s.final.kw, recommendedExpressions: s.final.rec,
      sampleAnswerEn: s.final.sampleEn, sampleAnswerVi: s.final.sampleVi, selfCheckCriteriaVi: s.final.criteria
    }
  };
  return lesson;
}

// ---------- chạy ----------
const nnSpecs = readSpecs("nn_");
const hSpecs = readSpecs("PK_");
console.log(`spec: ${nnSpecs.length} nói nhanh, ${hSpecs.length} bài học`);

// 1) Nói nhanh
const scDir = path.join(ASSETS, "scenarios");
fs.mkdirSync(scDir, { recursive: true });
fs.writeFileSync(path.join(scDir, "speaknow_pack.json"),
  JSON.stringify({ schemaVersion: 1, scenarios: nnSpecs.map(buildScenario) }));

// 2) Học: bundles
const byFile = {};
for (const s of hSpecs) (byFile[hFile(s.id)] ||= []).push(buildLesson(s));
const academy = path.join(ASSETS, "academy");
for (const f of fs.readdirSync(academy)) if (f.startsWith("lessons_pack_")) fs.unlinkSync(path.join(academy, f));
for (const [file, lessons] of Object.entries(byFile))
  fs.writeFileSync(path.join(academy, file), JSON.stringify({ schemaVersion: 1, lessons }));

// 3) Học: index
const idxPath = path.join(academy, "curriculum_index.json");
const idx = JSON.parse(fs.readFileSync(idxPath, "utf8"));
idx.lessons = idx.lessons.filter(l => !l.id.startsWith("PK_"));
idx.topics = idx.topics.filter(t => !t.id.startsWith("T_PK_"));
for (const key of Object.keys(TOPIC)) {
  const [id, titleEn, titleVi, descriptionVi] = TOPIC[key];
  const lessonIds = hSpecs.filter(s => s.topic === key).map(s => s.id);
  if (lessonIds.length) idx.topics.push({ id, pillarId: PILLAR[key], titleEn, titleVi, descriptionVi, lessonIds });
}
for (const s of hSpecs) {
  idx.lessons.push({
    id: s.id, topicId: TOPIC[s.topic][0], pillarId: PILLAR[s.topic], levelId: hLevel(s.id),
    orderInLevel: 4 + posInLevel(s.id),
    difficulty: hDifficulty(s.id), title: s.titleEn, subtitleVi: s.subtitleVi, estimatedMinutes: s.minutes,
    prerequisiteIds: [], lessonFile: hFile(s.id)
  });
}
fs.writeFileSync(idxPath, JSON.stringify(idx, null, 2) + "\n");
console.log(`xong: ${nnSpecs.length} tình huống, ${hSpecs.length} bài, ${Object.keys(byFile).length} file bundle`);
