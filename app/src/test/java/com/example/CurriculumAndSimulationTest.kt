package com.example

import com.example.data.ChaptersData
import com.example.data.ConceptMapAndCasesData
import com.example.data.QuizAndEvalData
import com.example.data.SimulationData
import com.example.model.DifficultyLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumAndSimulationTest {

    @Test
    fun curriculumCountsMatchRequirements() {
        assertEquals(6, ChaptersData.chapters.size)
        assertEquals(7, ConceptMapAndCasesData.supplyChainStages.size)
        assertEquals(7, ConceptMapAndCasesData.learningIndicators.size)
        assertEquals(6, ConceptMapAndCasesData.videos.size)
        assertEquals(3, ConceptMapAndCasesData.caseStudies.size)
        assertEquals(15, QuizAndEvalData.quizQuestions.size)
        assertEquals(20, QuizAndEvalData.evaluationQuestions.size)
        assertEquals(9, SimulationData.steps.size)
    }

    @Test
    fun finalEvaluationHasRequiredDifficultyDistribution() {
        val eval = QuizAndEvalData.evaluationQuestions
        val easy = eval.count { it.difficulty == DifficultyLevel.MUDAH }
        val medium = eval.count { it.difficulty == DifficultyLevel.SEDANG }
        val hard = eval.count { it.difficulty == DifficultyLevel.SULIT }
        assertEquals(6, easy)    // 30%
        assertEquals(8, medium)  // 40%
        assertEquals(6, hard)    // 30%
    }

    @Test
    fun simulationSummaryCalculatesOptimalEfficiency() {
        val bestSelections = SimulationData.steps.associate { step ->
            step.index to step.options.first()
        }
        val summary = SimulationData.calculateSummary(bestSelections)
        assertTrue(summary.totalEfficiencyScore >= 85)
        assertEquals("Rantai Pasok Sangat Efisien", summary.tierLabel)
    }
}
