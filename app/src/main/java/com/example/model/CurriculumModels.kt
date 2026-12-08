package com.example.model

import androidx.annotation.DrawableRes

data class ComprehensionQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class LearningChapter(
    val id: Int,
    val numberLabel: String,
    val title: String,
    val subtitle: String,
    val durationMinutes: Int,
    @DrawableRes val illustrationRes: Int,
    val illustrationCaption: String,
    val triggerQuestion: String,
    val coreSections: List<ChapterSection>,
    val realWorldExample: String,
    val summaryPoints: List<String>,
    val practiceQuestions: List<ComprehensionQuestion>
)

data class ChapterSection(
    val heading: String,
    val body: String,
    val keyPoints: List<String> = emptyList()
)

data class SupplyChainStage(
    val stepNumber: Int,
    val title: String,
    val shortTag: String,
    val definition: String,
    val activities: List<String>,
    val actors: List<String>,
    val example: String,
    val output: String,
    val challenges: List<String>,
    val solutions: List<String>
)

data class VideoResource(
    val id: String,
    val category: String,
    val title: String,
    val description: String,
    val durationLabel: String,
    val defaultYoutubeUrl: String,
    @DrawableRes val thumbnailRes: Int
)

data class CaseStudy(
    val id: String,
    val commodity: String,
    val title: String,
    @DrawableRes val illustrationRes: Int,
    val scenario: String,
    val problems: List<String>,
    val causes: List<String>,
    val impacts: List<String>,
    val analysisQuestions: List<CaseAnalysisQuestion>
)

data class CaseAnalysisQuestion(
    val id: String,
    val prompt: String,
    val sampleGuide: String
)

enum class DifficultyLevel(val label: String) {
    MUDAH("Mudah"),
    SEDANG("Sedang"),
    SULIT("Sulit")
}

data class QuizQuestion(
    val id: String,
    val chapterRef: Int,
    val difficulty: DifficultyLevel,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class SimulationOption(
    val id: String,
    val label: String,
    val description: String,
    val costImpact: Int,       // -15 to +20 (higher = more cost-efficient/hemat) or raw cost index
    val costScore: Int,        // 1..100 efficiency in cost control
    val timeScore: Int,        // 1..100 speed/timeliness
    val qualityScore: Int,     // 1..100 product quality
    val riskScore: Int,        // 1..100 safety (higher = lower risk)
    val consequenceNote: String
)

data class SimulationStep(
    val index: Int,
    val stageTitle: String,
    val prompt: String,
    val options: List<SimulationOption>
)

data class SimulationSummary(
    val totalEfficiencyScore: Int,
    val costControlAvg: Int,
    val timeAvg: Int,
    val qualityAvg: Int,
    val safetyAvg: Int,
    val estimatedCostPerKgLabel: String,
    val estimatedCycleDays: Int,
    val tierLabel: String,
    val recommendations: List<String>
)

data class ReflectionPrompt(
    val id: String,
    val question: String,
    val hint: String
)

data class LearningHistoryEntry(
    val timestampMillis: Long,
    val title: String,
    val detail: String
)

data class LocalProgressState(
    val completedChapters: Set<Int> = emptySet(),
    val completedPracticeChapterIds: Set<Int> = emptySet(),
    val completedCaseIds: Set<String> = emptySet(),
    val quizBestScore: Int? = null,
    val quizLastScore: Int? = null,
    val quizAttempts: Int = 0,
    val evalBestScore: Int? = null,
    val evalLastScore: Int? = null,
    val evalAttempts: Int = 0,
    val simulationBestScore: Int? = null,
    val simulationRuns: Int = 0,
    val reflectionAnswers: Map<String, String> = emptyMap(),
    val customVideoUrls: Map<String, String> = emptyMap(),
    val history: List<LearningHistoryEntry> = emptyList(),
    val publicShareUrl: String = ""
) {
    val overallProgressPercent: Int
        get() {
            // 6 chapters + 1 quiz + 1 eval + 1 simulation + 1 reflection = 10 milestones
            var completed = completedChapters.size
            if (quizAttempts > 0) completed++
            if (evalAttempts > 0) completed++
            if (simulationRuns > 0) completed++
            if (reflectionAnswers.values.any { it.isNotBlank() }) completed++
            return ((completed / 10f) * 100).toInt().coerceIn(0, 100)
        }
}
