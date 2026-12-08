package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.QuizAndEvalData
import com.example.model.LocalProgressState
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.WarmCreamBackground
import com.example.utils.CertificatePdfHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ReflectionScreen(
    savedAnswers: Map<String, String>,
    onSaveReflections: (Map<String, String>) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val draftAnswers = remember(savedAnswers) {
        mutableStateMapOf<String, String>().apply {
            QuizAndEvalData.reflectionPrompts.forEach { p ->
                this[p.id] = savedAnswers[p.id] ?: ""
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Refleksi Pembelajaran",
            subtitle = "Catatan Pengalaman & Pemahaman Diri",
            onBack = onBack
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        text = "Refleksi membantumu mengaitkan teori rantai pasok agribisnis ternak dengan peluang nyata di sekitar kita. Jawaban tersimpan secara lokal di perangkatmu.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(14.dp)
                    )
                }

                QuizAndEvalData.reflectionPrompts.forEach { prompt ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = prompt.question,
                                style = MaterialTheme.typography.titleSmall
                            )
                            OutlinedTextField(
                                value = draftAnswers[prompt.id] ?: "",
                                onValueChange = { draftAnswers[prompt.id] = it },
                                placeholder = { Text(prompt.hint) },
                                minLines = 3,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("reflection_input_${prompt.id}")
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        onSaveReflections(draftAnswers.toMap())
                        Toast.makeText(context, "Refleksi berhasil disimpan di perangkat!", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("save_reflection_button")
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Simpan Jawaban Refleksi", fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun CertificateScreen(
    progressState: LocalProgressState,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var participantName by remember { mutableStateOf("") }
    val completionDate = remember { CertificatePdfHelper.currentIndonesianDate() }

    val completedSummary = remember(progressState) {
        val parts = mutableListOf<String>()
        parts.add("${progressState.completedChapters.size}/6 Bab Materi")
        progressState.quizBestScore?.let { parts.add("Kuis $it") }
        progressState.evalBestScore?.let { parts.add("Evaluasi $it") }
        progressState.simulationBestScore?.let { parts.add("Simulasi $it%") }
        parts.joinToString(" • ")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Sertifikat Pembelajaran",
            subtitle = "Cetak & Simpan Bukti Belajar PDF",
            onBack = onBack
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        text = "Pengisian nama bersifat sukarela hanya untuk dicantumkan pada sertifikat digital. Seluruh materi aplikasi tetap dapat diakses bebas tanpa mengisi nama.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                OutlinedTextField(
                    value = participantName,
                    onValueChange = { participantName = it },
                    label = { Text("Nama Peserta (Opsional / Sukarela)") },
                    placeholder = { Text("Contoh: Andi Pratama — X Agribisnis Ternak") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("certificate_name_input")
                )

                // Live Certificate Preview
                Card(
                    colors = CardDefaults.cardColors(containerColor = WarmCreamBackground),
                    border = BorderStroke(3.dp, DeepForestGreen),
                    shape = MaterialTheme.shapes.large
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(6.dp)
                    ) {
                        Surface(
                            color = WarmCreamBackground,
                            border = BorderStroke(1.5.dp, BrightGold),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.WorkspacePremium,
                                    contentDescription = null,
                                    tint = BrightGold,
                                    modifier = Modifier.size(40.dp)
                                )
                                Text(
                                    text = "RANTAI TERNAK",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DeepForestGreen
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = "SERTIFIKAT PENYELESAIAN PEMBELAJARAN",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DeepForestGreen,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = "Diberikan kepada:",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = participantName.ifBlank { "Peserta Pembelajaran Terbuka" },
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DeepForestGreen,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                                HorizontalDivider(
                                    color = BrightGold,
                                    thickness = 1.5.dp,
                                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                                )
                                Text(
                                    text = "Telah mempelajari materi Alur Rantai Pasok Agribisnis Ternak (Dasar-Dasar Agribisnis Ternak Kelas X Fase E SMK).",
                                    style = MaterialTheme.typography.bodySmall,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = "Capaian: $completedSummary",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(16.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text("Tanggal:", style = MaterialTheme.typography.labelSmall)
                                        Text(completionDate, style = MaterialTheme.typography.labelMedium)
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text("Guru Pengembang:", style = MaterialTheme.typography.labelSmall)
                                        Text("RAHMA NINGSI, S.Pt.", style = MaterialTheme.typography.labelLarge, color = DeepForestGreen)
                                        Text("SMK NEGERI 9 BONE", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    text = "Sertifikat ini merupakan bukti penyelesaian pembelajaran digital, bukan sertifikat kompetensi resmi.",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            CertificatePdfHelper.printCertificatePdf(
                                context = context,
                                participantName = participantName,
                                completedSummary = completedSummary,
                                completionDate = completionDate
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("print_certificate_button")
                    ) {
                        Icon(Icons.Default.Print, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Cetak / Simpan PDF", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = {
                            CertificatePdfHelper.shareCertificatePdf(
                                context = context,
                                participantName = participantName,
                                completedSummary = completedSummary,
                                completionDate = completionDate
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("share_certificate_button")
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Bagikan PDF", maxLines = 1)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun ProgressHistoryScreen(
    progressState: LocalProgressState,
    onResetAllProgress: () -> Unit,
    onBack: () -> Unit
) {
    var showResetConfirm by remember { mutableStateOf(false) }
    val formatter = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID")) }

    if (showResetConfirm) {
        ResetProgressDialog(
            onConfirmReset = {
                onResetAllProgress()
                showResetConfirm = false
            },
            onDismiss = { showResetConfirm = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Riwayat & Progres Lokal",
            subtitle = "Tersimpan hanya di perangkat ini",
            onBack = onBack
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
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        text = "Setiap perangkat menyimpan progres belajarmu sendiri secara lokal tanpa akun. Data tidak dikirim ke server atau ditampilkan ke pengguna lain.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Button(
                    onClick = { showResetConfirm = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("open_reset_dialog_button")
                ) {
                    Icon(Icons.Default.DeleteForever, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Reset Semua Progres Belajar")
                }

                Text(
                    text = "Riwayat Aktivitas Terbaru",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 6.dp)
                )

                if (progressState.history.isEmpty()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Belum ada aktivitas belajar tercatat.",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Mulailah membaca Bab 1 atau kerjakan kuis untuk mencatat progresmu.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    progressState.history.forEach { item ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = item.title, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        text = item.detail,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = formatter.format(Date(item.timestampMillis)),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
