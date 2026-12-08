package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ChaptersData
import com.example.data.ConceptMapAndCasesData
import com.example.data.QuizAndEvalData
import com.example.data.SimulationData
import com.example.model.LocalProgressState
import com.example.model.QuizQuestion
import com.example.model.SimulationOption
import com.example.persistence.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RantaiTernakViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application.applicationContext)

    val progressState: StateFlow<LocalProgressState> = repository.progressFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = LocalProgressState()
        )

    private val _showSplash = MutableStateFlow(true)
    val showSplash: StateFlow<Boolean> = _showSplash.asStateFlow()

    // Active Quiz State (15 shuffled questions)
    private val _quizQuestions = MutableStateFlow(QuizAndEvalData.quizQuestions.shuffled())
    val quizQuestions: StateFlow<List<QuizQuestion>> = _quizQuestions.asStateFlow()

    private val _quizAnswers = MutableStateFlow<Map<String, Int>>(emptyMap())
    val quizAnswers: StateFlow<Map<String, Int>> = _quizAnswers.asStateFlow()

    private val _quizSubmitted = MutableStateFlow(false)
    val quizSubmitted: StateFlow<Boolean> = _quizSubmitted.asStateFlow()

    // Active Final Evaluation State (20 questions: 30% Mudah, 40% Sedang, 30% Sulit)
    private val _evalQuestions = MutableStateFlow(QuizAndEvalData.evaluationQuestions)
    val evalQuestions: StateFlow<List<QuizQuestion>> = _evalQuestions.asStateFlow()

    private val _evalAnswers = MutableStateFlow<Map<String, Int>>(emptyMap())
    val evalAnswers: StateFlow<Map<String, Int>> = _evalAnswers.asStateFlow()

    private val _evalSubmitted = MutableStateFlow(false)
    val evalSubmitted: StateFlow<Boolean> = _evalSubmitted.asStateFlow()

    // Active Simulation State (9 decisions)
    private val _simulationSelections = MutableStateFlow<Map<Int, SimulationOption>>(emptyMap())
    val simulationSelections: StateFlow<Map<Int, SimulationOption>> = _simulationSelections.asStateFlow()

    private val _simulationCompleted = MutableStateFlow(false)
    val simulationCompleted: StateFlow<Boolean> = _simulationCompleted.asStateFlow()

    fun dismissSplash() {
        _showSplash.value = false
    }

    fun markChapterRead(chapterId: Int) {
        val chapter = ChaptersData.chapters.find { it.id == chapterId } ?: return
        viewModelScope.launch {
            repository.markChapterCompleted(chapterId, "${chapter.numberLabel}: ${chapter.title}")
        }
    }

    fun markPracticeDone(chapterId: Int) {
        viewModelScope.launch {
            repository.markPracticeCompleted(chapterId)
        }
    }

    fun markCaseCompleted(caseId: String) {
        val caseStudy = ConceptMapAndCasesData.caseStudies.find { it.id == caseId } ?: return
        viewModelScope.launch {
            repository.markCaseCompleted(caseId, caseStudy.commodity)
        }
    }

    fun selectQuizAnswer(questionId: String, optionIndex: Int) {
        if (_quizSubmitted.value) return
        _quizAnswers.value = _quizAnswers.value + (questionId to optionIndex)
    }

    fun submitQuiz() {
        if (_quizSubmitted.value) return
        _quizSubmitted.value = true
        val questions = _quizQuestions.value
        val answers = _quizAnswers.value
        val correct = questions.count { q -> answers[q.id] == q.correctIndex }
        val score = ((correct.toFloat() / questions.size.toFloat()) * 100f).toInt()
        viewModelScope.launch {
            repository.recordQuizResult(score, correct, questions.size)
        }
    }

    fun resetQuiz() {
        _quizQuestions.value = QuizAndEvalData.quizQuestions.shuffled()
        _quizAnswers.value = emptyMap()
        _quizSubmitted.value = false
    }

    fun selectEvalAnswer(questionId: String, optionIndex: Int) {
        if (_evalSubmitted.value) return
        _evalAnswers.value = _evalAnswers.value + (questionId to optionIndex)
    }

    fun submitEvaluation() {
        if (_evalSubmitted.value) return
        _evalSubmitted.value = true
        val questions = _evalQuestions.value
        val answers = _evalAnswers.value
        val correct = questions.count { q -> answers[q.id] == q.correctIndex }
        val score = ((correct.toFloat() / questions.size.toFloat()) * 100f).toInt()
        viewModelScope.launch {
            repository.recordEvaluationResult(score, correct, questions.size)
        }
    }

    fun resetEvaluation() {
        _evalAnswers.value = emptyMap()
        _evalSubmitted.value = false
    }

    fun selectSimulationOption(stepIndex: Int, option: SimulationOption) {
        _simulationSelections.value = _simulationSelections.value + (stepIndex to option)
    }

    fun finishSimulation() {
        val summary = SimulationData.calculateSummary(_simulationSelections.value)
        _simulationCompleted.value = true
        viewModelScope.launch {
            repository.recordSimulationResult(summary.totalEfficiencyScore, summary.tierLabel)
        }
    }

    fun resetSimulation() {
        _simulationSelections.value = emptyMap()
        _simulationCompleted.value = false
    }

    fun saveReflections(answers: Map<String, String>) {
        viewModelScope.launch {
            repository.saveReflectionAnswers(answers)
        }
    }

    fun updateVideoLink(videoId: String, url: String) {
        viewModelScope.launch {
            repository.updateVideoUrl(videoId, url)
        }
    }

    fun savePublicShareUrl(url: String) {
        viewModelScope.launch {
            repository.savePublicShareUrl(url)
        }
    }

    fun resetAllProgress() {
        resetQuiz()
        resetEvaluation()
        resetSimulation()
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }
}
