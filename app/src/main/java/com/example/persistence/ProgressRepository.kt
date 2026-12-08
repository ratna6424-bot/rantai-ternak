package com.example.persistence

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.LearningHistoryEntry
import com.example.model.LocalProgressState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "rantai_ternak_local_progress")

class ProgressRepository(private val context: Context) {

    private val stateJsonKey = stringPreferencesKey("progress_state_json")

    val progressFlow: Flow<LocalProgressState> = context.dataStore.data.map { prefs ->
        val raw = prefs[stateJsonKey]
        if (raw.isNullOrBlank()) {
            LocalProgressState()
        } else {
            decodeState(raw)
        }
    }

    suspend fun markChapterCompleted(chapterId: Int, chapterTitle: String) {
        updateState { current ->
            val updatedChapters = current.completedChapters + chapterId
            val entry = LearningHistoryEntry(
                timestampMillis = System.currentTimeMillis(),
                title = "Selesai Membaca $chapterTitle",
                detail = "Materi Bab $chapterId ditandai selesai"
            )
            current.copy(
                completedChapters = updatedChapters,
                history = (listOf(entry) + current.history).take(30)
            )
        }
    }

    suspend fun markPracticeCompleted(chapterId: Int) {
        updateState { current ->
            current.copy(
                completedPracticeChapterIds = current.completedPracticeChapterIds + chapterId
            )
        }
    }

    suspend fun markCaseCompleted(caseId: String, title: String) {
        updateState { current ->
            val entry = LearningHistoryEntry(
                timestampMillis = System.currentTimeMillis(),
                title = "Analisis Studi Kasus",
                detail = title
            )
            current.copy(
                completedCaseIds = current.completedCaseIds + caseId,
                history = (listOf(entry) + current.history).take(30)
            )
        }
    }

    suspend fun recordQuizResult(scorePercent: Int, correctCount: Int, total: Int) {
        updateState { current ->
            val best = maxOf(current.quizBestScore ?: 0, scorePercent)
            val entry = LearningHistoryEntry(
                timestampMillis = System.currentTimeMillis(),
                title = "Kuis Interaktif: Nilai $scorePercent",
                detail = "Benar $correctCount dari $total soal"
            )
            current.copy(
                quizBestScore = best,
                quizLastScore = scorePercent,
                quizAttempts = current.quizAttempts + 1,
                history = (listOf(entry) + current.history).take(30)
            )
        }
    }

    suspend fun recordEvaluationResult(scorePercent: Int, correctCount: Int, total: Int) {
        updateState { current ->
            val best = maxOf(current.evalBestScore ?: 0, scorePercent)
            val entry = LearningHistoryEntry(
                timestampMillis = System.currentTimeMillis(),
                title = "Evaluasi Akhir: Nilai $scorePercent",
                detail = "Benar $correctCount dari $total soal"
            )
            current.copy(
                evalBestScore = best,
                evalLastScore = scorePercent,
                evalAttempts = current.evalAttempts + 1,
                history = (listOf(entry) + current.history).take(30)
            )
        }
    }

    suspend fun recordSimulationResult(efficiencyScore: Int, tierLabel: String) {
        updateState { current ->
            val best = maxOf(current.simulationBestScore ?: 0, efficiencyScore)
            val entry = LearningHistoryEntry(
                timestampMillis = System.currentTimeMillis(),
                title = "Simulasi Ayam Pedaging: Skor $efficiencyScore/100",
                detail = tierLabel
            )
            current.copy(
                simulationBestScore = best,
                simulationRuns = current.simulationRuns + 1,
                history = (listOf(entry) + current.history).take(30)
            )
        }
    }

    suspend fun saveReflectionAnswers(answers: Map<String, String>) {
        updateState { current ->
            val entry = LearningHistoryEntry(
                timestampMillis = System.currentTimeMillis(),
                title = "Refleksi Pembelajaran Disimpan",
                detail = "${answers.values.count { it.isNotBlank() }} pertanyaan dijawab"
            )
            current.copy(
                reflectionAnswers = answers,
                history = (listOf(entry) + current.history).take(30)
            )
        }
    }

    suspend fun updateVideoUrl(videoId: String, newUrl: String) {
        updateState { current ->
            val updatedMap = current.customVideoUrls.toMutableMap()
            if (newUrl.isBlank()) {
                updatedMap.remove(videoId)
            } else {
                updatedMap[videoId] = newUrl.trim()
            }
            current.copy(customVideoUrls = updatedMap)
        }
    }

    suspend fun savePublicShareUrl(url: String) {
        updateState { current ->
            current.copy(publicShareUrl = url.trim())
        }
    }

    suspend fun resetAllProgress() {
        context.dataStore.edit { prefs ->
            prefs.remove(stateJsonKey)
        }
    }

    private suspend fun updateState(transform: (LocalProgressState) -> LocalProgressState) {
        context.dataStore.edit { prefs ->
            val current = prefs[stateJsonKey]?.let(::decodeState) ?: LocalProgressState()
            val updated = transform(current)
            prefs[stateJsonKey] = encodeState(updated)
        }
    }

    private fun encodeState(state: LocalProgressState): String {
        val obj = JSONObject()
        obj.put("completedChapters", JSONArray(state.completedChapters.toList()))
        obj.put("completedPracticeChapterIds", JSONArray(state.completedPracticeChapterIds.toList()))
        obj.put("completedCaseIds", JSONArray(state.completedCaseIds.toList()))
        if (state.quizBestScore != null) obj.put("quizBestScore", state.quizBestScore)
        if (state.quizLastScore != null) obj.put("quizLastScore", state.quizLastScore)
        obj.put("quizAttempts", state.quizAttempts)
        if (state.evalBestScore != null) obj.put("evalBestScore", state.evalBestScore)
        if (state.evalLastScore != null) obj.put("evalLastScore", state.evalLastScore)
        obj.put("evalAttempts", state.evalAttempts)
        if (state.simulationBestScore != null) obj.put("simulationBestScore", state.simulationBestScore)
        obj.put("simulationRuns", state.simulationRuns)
        obj.put("publicShareUrl", state.publicShareUrl)

        val reflObj = JSONObject()
        state.reflectionAnswers.forEach { (k, v) -> reflObj.put(k, v) }
        obj.put("reflectionAnswers", reflObj)

        val vidObj = JSONObject()
        state.customVideoUrls.forEach { (k, v) -> vidObj.put(k, v) }
        obj.put("customVideoUrls", vidObj)

        val histArr = JSONArray()
        state.history.forEach { h ->
            val item = JSONObject()
            item.put("ts", h.timestampMillis)
            item.put("title", h.title)
            item.put("detail", h.detail)
            histArr.put(item)
        }
        obj.put("history", histArr)
        return obj.toString()
    }

    private fun decodeState(raw: String): LocalProgressState {
        return try {
            val obj = JSONObject(raw)
            val chapters = mutableSetOf<Int>()
            obj.optJSONArray("completedChapters")?.let { arr ->
                for (i in 0 until arr.length()) chapters.add(arr.getInt(i))
            }
            val practices = mutableSetOf<Int>()
            obj.optJSONArray("completedPracticeChapterIds")?.let { arr ->
                for (i in 0 until arr.length()) practices.add(arr.getInt(i))
            }
            val cases = mutableSetOf<String>()
            obj.optJSONArray("completedCaseIds")?.let { arr ->
                for (i in 0 until arr.length()) cases.add(arr.getString(i))
            }
            val reflections = mutableMapOf<String, String>()
            obj.optJSONObject("reflectionAnswers")?.let { rObj ->
                val keys = rObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    reflections[key] = rObj.optString(key, "")
                }
            }
            val videos = mutableMapOf<String, String>()
            obj.optJSONObject("customVideoUrls")?.let { vObj ->
                val keys = vObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    videos[key] = vObj.optString(key, "")
                }
            }
            val history = mutableListOf<LearningHistoryEntry>()
            obj.optJSONArray("history")?.let { hArr ->
                for (i in 0 until hArr.length()) {
                    val item = hArr.getJSONObject(i)
                    history.add(
                        LearningHistoryEntry(
                            timestampMillis = item.optLong("ts", 0L),
                            title = item.optString("title", ""),
                            detail = item.optString("detail", "")
                        )
                    )
                }
            }
            LocalProgressState(
                completedChapters = chapters,
                completedPracticeChapterIds = practices,
                completedCaseIds = cases,
                quizBestScore = if (obj.has("quizBestScore")) obj.getInt("quizBestScore") else null,
                quizLastScore = if (obj.has("quizLastScore")) obj.getInt("quizLastScore") else null,
                quizAttempts = obj.optInt("quizAttempts", 0),
                evalBestScore = if (obj.has("evalBestScore")) obj.getInt("evalBestScore") else null,
                evalLastScore = if (obj.has("evalLastScore")) obj.getInt("evalLastScore") else null,
                evalAttempts = obj.optInt("evalAttempts", 0),
                simulationBestScore = if (obj.has("simulationBestScore")) obj.getInt("simulationBestScore") else null,
                simulationRuns = obj.optInt("simulationRuns", 0),
                reflectionAnswers = reflections,
                customVideoUrls = videos,
                history = history,
                publicShareUrl = obj.optString("publicShareUrl", "")
            )
        } catch (_: Exception) {
            LocalProgressState()
        }
    }
}
