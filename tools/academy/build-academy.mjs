import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { levels, topics, lessonSummaries } from "./curriculum_meta.mjs";
import { tier1Lessons } from "./lessons_tier1.mjs";
import { tier2Lessons } from "./lessons_tier2.mjs";
import { tier3Lessons } from "./lessons_tier3.mjs";
import { tier1ExpansionLessons } from "./lessons_expansion_tier1.mjs";
import { tier2ExpansionLessons } from "./lessons_expansion_tier2.mjs";
import { tier3ExpansionLessons } from "./lessons_expansion_tier3.mjs";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const outDir = path.resolve(__dirname, "../../app/src/main/assets/academy");
fs.mkdirSync(outDir, { recursive: true });

const allTier1 = [...tier1Lessons, ...tier1ExpansionLessons];
const allTier2 = [...tier2Lessons, ...tier2ExpansionLessons];
const allTier3 = [...tier3Lessons, ...tier3ExpansionLessons];
const allLessons = [...allTier1, ...allTier2, ...allTier3];

// Validate 17 exercise types coverage
const EXPECTED_TYPES = new Set([
  "MULTIPLE_CHOICE",
  "FILL_IN_THE_BLANK",
  "SENTENCE_ORDERING",
  "LISTEN_AND_CHOOSE",
  "LISTEN_AND_REPEAT",
  "READ_ALOUD",
  "TRANSLATION_PRACTICE",
  "QUESTION_AND_ANSWER",
  "CONVERSATION_COMPLETION",
  "DIALOGUE_ORDERING",
  "ROLE_PLAY",
  "FREE_SPEAKING",
  "SITUATION_RESPONSE",
  "VOCABULARY_IN_CONTEXT",
  "ERROR_CORRECTION",
  "SHADOWING",
  "TIMED_SPEAKING_CHALLENGE"
]);

const foundTypes = new Set();
const lessonIds = new Set();
const exerciseIds = new Set();

for (const lesson of allLessons) {
  if (lessonIds.has(lesson.id)) throw new Error(`Duplicate lesson id: ${lesson.id}`);
  lessonIds.add(lesson.id);

  const collectEx = (ex) => {
    if (exerciseIds.has(ex.id)) throw new Error(`Duplicate exercise id: ${ex.id}`);
    exerciseIds.add(ex.id);
    foundTypes.add(ex.type);
  };

  lesson.listeningExercises.forEach(collectEx);
  lesson.speakingExercises.forEach(collectEx);
  lesson.commonMistakes.forEach((m) => collectEx(m.fixExercise));
  lesson.quickReviewExercises.forEach(collectEx);
}

for (const t of EXPECTED_TYPES) {
  if (!foundTypes.has(t)) {
    throw new Error(`Missing exercise type in curriculum: ${t}`);
  }
}

for (const sum of lessonSummaries) {
  if (!lessonIds.has(sum.id)) {
    throw new Error(`Summary ${sum.id} has no matching full lesson`);
  }
}

for (const topic of topics) {
  if (!topic.lessonIds || topic.lessonIds.length === 0) {
    throw new Error(`Topic ${topic.id} has no assigned lessons`);
  }
  for (const lid of topic.lessonIds) {
    if (!lessonIds.has(lid)) {
      throw new Error(`Topic ${topic.id} references missing lesson ${lid}`);
    }
  }
}

const indexData = {
  schemaVersion: 1,
  levels,
  topics,
  lessons: lessonSummaries
};

fs.writeFileSync(path.join(outDir, "curriculum_index.json"), JSON.stringify(indexData, null, 2), "utf8");
fs.writeFileSync(
  path.join(outDir, "lessons_foundation_elementary.json"),
  JSON.stringify({ schemaVersion: 1, lessons: allTier1 }, null, 2),
  "utf8"
);
fs.writeFileSync(
  path.join(outDir, "lessons_preint_intermediate.json"),
  JSON.stringify({ schemaVersion: 1, lessons: allTier2 }, null, 2),
  "utf8"
);
fs.writeFileSync(
  path.join(outDir, "lessons_upper_advanced_proficient.json"),
  JSON.stringify({ schemaVersion: 1, lessons: allTier3 }, null, 2),
  "utf8"
);

console.log(`Built Academy curriculum: ${levels.length} levels, ${topics.length} topics, ${allLessons.length} full lessons, ${exerciseIds.size} exercises across all ${foundTypes.size} types.`);
