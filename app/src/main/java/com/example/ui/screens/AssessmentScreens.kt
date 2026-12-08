package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.DifficultyLevel
import com.example.model.LocalProgressState
import com.example.model.QuizQuestion
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.ErrorContainerLight
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningContainerLight
import com.example.ui.theme.WarningOrange

@Composable
fun EvaluationHubScreen(
    progressState: LocalProgressState,
    onOpenQuiz: () -> Unit,
    onOpenFinalEval: () -> Unit,
    onOpenReflection: () -> Unit,
    onOpenCertificate: () -> Unit,
    onOpenHistory: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Evaluasi & Sertifikat",
            subtitle = "Kuis, Evaluasi Akhir, Refleksi & Sertifikat PDF"
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                EvalHubCard(
                    title = "Kuis Interaktif (15 Soal)",
                    subtitle = "Soal pilihan ganda teracak otomatis setiap sesi, dilengkapi skor dan pembahasan langsung.",
                    stat = progressState.quizBestScore?.let { "Nilai Terbaik: $it" } ?: "Belum dikerjakan",
                    icon = Icons.Default.Quiz,
                    accent = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenQuiz,
                    tag = "evalhub_quiz_card"
                )

                EvalHubCard(
                    title = "Evaluasi Akhir (20 Soal)",
                    subtitle = "Ujian komprehensif (30% Mudah, 40% Sedang, 30% Sulit) dengan kategori pencapaian & rekomendasi belajar.",
                    stat = progressState.evalBestScore?.let { "Nilai Terbaik: $it" } ?: "Belum dikerjakan",
                    icon = Icons.Default.AssignmentTurnedIn,
                    accent = MaterialTheme.colorScheme.primary,
                    onClick = onOpenFinalEval,
                    tag = "evalhub_final_card"
                )

                EvalHubCard(
                    title = "Refleksi Pembelajaran",
                    subtitle = "Tuliskan kesimpulan, strategi efisiensi, dan pengalaman belajarmu dari Bab 1 hingga Bab 6.",
                    stat = if (progressState.reflectionAnswers.values.any { it.isNotBlank() }) "Sudah diisi" else "Belum diisi",
                    icon = Icons.Default.EditNote,
                    accent = MaterialTheme.colorScheme.secondary,
                    onClick = onOpenReflection,
                    tag = "evalhub_reflection_card"
                )

                EvalHubCard(
                    title = "Sertifikat Pembelajaran Digital",
                    subtitle = "Buat, cetak, atau bagikan bukti penyelesaian pembelajaran dalam format PDF.",
                    stat = "Siap Cetak PDF",
                    icon = Icons.Default.WorkspacePremium,
                    accent = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenCertificate,
                    tag = "evalhub_cert_card"
                )

                EvalHubCard(
                    title = "Riwayat Belajar & Reset Progres",
                    subtitle = "Pantau riwayat aktivitas belajarmu atau hapus progres lokal di perangkat ini.",
                    stat = "${progressState.history.size} aktivitas",
                    icon = Icons.Default.History,
                    accent = MaterialTheme.colorScheme.primary,
                    onClick = onOpenHistory,
                    tag = "evalhub_history_card"
                )

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun EvalHubCard(
    title: String,
    subtitle: String,
    stat: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    onClick: () -> Unit,
    tag: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(tag),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = MaterialTheme.shapes.large
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(26.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = stat,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun QuizScreen(
    questions: List<QuizQuestion>,
    answers: Map<String, Int>,
    isSubmitted: Boolean,
    onSelectAnswer: (String, Int) -> Unit,
    onSubmit: () -> Unit,
    onReset: () -> Unit,
    onBack: () -> Unit
) {
    AssessmentScaffold(
        topTitle = "Kuis Interaktif",
        topSubtitle = "15 Soal Acak • Pembahasan Otomatis",
        isFinalEvaluation = false,
        questions = questions,
        answers = answers,
        isSubmitted = isSubmitted,
        onSelectAnswer = onSelectAnswer,
        onSubmit = onSubmit,
        onReset = onReset,
        onBack = onBack
    )
}

@Composable
fun FinalEvaluationScreen(
    questions: List<QuizQuestion>,
    answers: Map<String, Int>,
    isSubmitted: Boolean,
    onSelectAnswer: (String, Int) -> Unit,
    onSubmit: () -> Unit,
    onReset: () -> Unit,
    onBack: () -> Unit
) {
    AssessmentScaffold(
        topTitle = "Evaluasi Akhir",
        topSubtitle = "20 Soal (Mudah 30% • Sedang 40% • Sulit 30%)",
        isFinalEvaluation = true,
        questions = questions,
        answers = answers,
        isSubmitted = isSubmitted,
        onSelectAnswer = onSelectAnswer,
        onSubmit = onSubmit,
        onReset = onReset,
        onBack = onBack
    )
}

@Composable
private fun AssessmentScaffold(
    topTitle: String,
    topSubtitle: String,
    isFinalEvaluation: Boolean,
    questions: List<QuizQuestion>,
    answers: Map<String, Int>,
    isSubmitted: Boolean,
    onSelectAnswer: (String, Int) -> Unit,
    onSubmit: () -> Unit,
    onReset: () -> Unit,
    onBack: () -> Unit
) {
    val total = questions.size
    val correctCount = questions.count { answers[it.id] == it.correctIndex }
    val wrongCount = total - correctCount
    val score = ((correctCount.toFloat() / total.toFloat()) * 100f).toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(title = topTitle, subtitle = topSubtitle, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (isSubmitted) {
                    val achievement = when {
                        score >= 90 -> "Sangat Baik (Istimewa)"
                        score >= 75 -> "Baik (Tuntas)"
                        score >= 60 -> "Cukup (Perlu Penguatan)"
                        else -> "Perlu Bimbingan Lanjut"
                    }

                    val missedChapters = questions
                        .filter { answers[it.id] != it.correctIndex }
                        .map { it.chapterRef }
                        .distinct()
                        .sorted()

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "HASIL ${topTitle.uppercase()}",
                                style = MaterialTheme.typography.labelLarge,
                                color = BrightGold
                            )
                            Text(
                                text = "$score",
                                style = MaterialTheme.typography.displayLarge,
                                color = Color.White
                            )
                            Surface(
                                color = BrightGold,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = achievement,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DeepForestGreen,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Text("Benar: $correctCount", style = MaterialTheme.typography.titleSmall, color = Color.White)
                                Text("Salah: $wrongCount", style = MaterialTheme.typography.titleSmall, color = Color.White)
                                Text("Total: $total", style = MaterialTheme.typography.titleSmall, color = Color.White)
                            }
                        }
                    }

                    if (isFinalEvaluation) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(
                                    text = "Rekomendasi Belajar",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = if (missedChapters.isEmpty()) {
                                        "Selamat! Kamu menguasai seluruh materi Bab 1–6 dengan sempurna. Silakan lanjutkan ke Sertifikat Pembelajaran Digital."
                                    } else {
                                        "Disarankan mengulas kembali materi pada Bab ${missedChapters.joinToString(", ")} serta mencoba kembali Peta Konsep dan Simulasi untuk memperkuat pemahaman."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = onReset,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("retry_assessment_button")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (isFinalEvaluation) "Ulangi Evaluasi Akhir" else "Ulangi Kuis (Acak Soal Baru)")
                    }
                } else {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Terjawab: ${answers.size} dari $total soal",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Skor otomatis",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }

                questions.forEachIndexed { idx, q ->
                    val chosen = answers[q.id]
                    val isRight = chosen == q.correctIndex

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = if (isSubmitted) {
                            BorderStroke(1.5.dp, if (isRight) SuccessGreen else ErrorCrimson)
                        } else null,
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Soal ${idx + 1} • Bab ${q.chapterRef}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                val diffBg = when (q.difficulty) {
                                    DifficultyLevel.MUDAH -> SuccessContainer
                                    DifficultyLevel.SEDANG -> WarningContainerLight
                                    DifficultyLevel.SULIT -> ErrorContainerLight
                                }
                                val diffFg = when (q.difficulty) {
                                    DifficultyLevel.MUDAH -> SuccessGreen
                                    DifficultyLevel.SEDANG -> WarningOrange
                                    DifficultyLevel.SULIT -> ErrorCrimson
                                }
                                Surface(color = diffBg, shape = RoundedCornerShape(6.dp)) {
                                    Text(
                                        text = q.difficulty.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = diffFg,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Text(text = q.question, style = MaterialTheme.typography.titleSmall)

                            q.options.forEachIndexed { optIdx, optText ->
                                val isChosenOpt = chosen == optIdx
                                val isCorrectOpt = q.correctIndex == optIdx
                                val rowBg = when {
                                    isSubmitted && isCorrectOpt -> SuccessContainer
                                    isSubmitted && isChosenOpt && !isCorrectOpt -> ErrorContainerLight
                                    isChosenOpt -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                                    else -> Color.Transparent
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(rowBg)
                                        .clickable(enabled = !isSubmitted) {
                                            onSelectAnswer(q.id, optIdx)
                                        }
                                        .padding(vertical = 4.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = isChosenOpt,
                                        onClick = { if (!isSubmitted) onSelectAnswer(q.id, optIdx) }
                                    )
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            if (isSubmitted) {
                                Surface(
                                    color = if (isRight) SuccessContainer else ErrorContainerLight,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Column(Modifier.padding(12.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = if (isRight) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                                contentDescription = null,
                                                tint = if (isRight) SuccessGreen else ErrorCrimson,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = if (isRight) "Benar" else "Salah — Jawaban tepat: ${q.options[q.correctIndex]}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (isRight) SuccessGreen else ErrorCrimson
                                            )
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = "Pembahasan: ${q.explanation}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (!isSubmitted) {
                    Button(
                        onClick = onSubmit,
                        enabled = answers.size == total,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("submit_assessment_button")
                    ) {
                        Text(
                            text = if (answers.size == total) {
                                "Kumpulkan & Lihat Nilai"
                            } else {
                                "Jawab Semua Soal (${answers.size}/$total)"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
