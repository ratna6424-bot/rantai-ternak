package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ConceptMapAndCasesData
import com.example.data.SimulationData
import com.example.model.LocalProgressState
import com.example.model.SimulationOption
import com.example.model.VideoResource
import com.example.ui.theme.AgriLeafGreen
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.ErrorContainerLight
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningContainerLight
import com.example.ui.theme.WarningOrange
import com.example.utils.ShareHelper

@Composable
fun PracticeHubScreen(
    progressState: LocalProgressState,
    onOpenSimulation: () -> Unit,
    onOpenCaseStudies: () -> Unit,
    onOpenVideos: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Praktik & Media",
            subtitle = "Simulasi Usaha, Studi Kasus & Video"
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
                PracticeOptionCard(
                    title = "Simulasi Interaktif Ayam Pedaging",
                    description = "Berperan sebagai manajer peternakan broiler! Ambil 9 keputusan dari pemasok bibit hingga target pasar dan lihat dampak biaya, waktu, mutu, risiko, serta grafik efisiensi.",
                    badge = if (progressState.simulationBestScore != null) {
                        "Skor Terbaik: ${progressState.simulationBestScore}/100"
                    } else {
                        "9 Tahap Keputusan"
                    },
                    icon = Icons.Default.Science,
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenSimulation,
                    testTag = "hub_simulation_card"
                )

                PracticeOptionCard(
                    title = "Studi Kasus Agribisnis Ternak",
                    description = "Analisis 3 kasus nyata (ayam pedaging, sapi potong, dan telur ayam) lengkap dengan akar masalah, dampak rantai pasok, dan panduan solusi.",
                    badge = "${progressState.completedCaseIds.size}/3 Kasus Selesai",
                    icon = Icons.Default.BusinessCenter,
                    accentColor = MaterialTheme.colorScheme.primary,
                    onClick = onOpenCaseStudies,
                    testTag = "hub_cases_card"
                )

                PracticeOptionCard(
                    title = "Video Pembelajaran Peternakan",
                    description = "6 kategori video edukasi YouTube (pengenalan, broiler, sapi potong, kambing, pengolahan hasil, dan distribusi). Tautan dapat diperbarui oleh guru.",
                    badge = "6 Kategori Video",
                    icon = Icons.Default.PlayCircle,
                    accentColor = MaterialTheme.colorScheme.secondary,
                    onClick = onOpenVideos,
                    testTag = "hub_videos_card"
                )
            }
        }
    }
}

@Composable
private fun PracticeOptionCard(
    title: String,
    description: String,
    badge: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = accentColor, modifier = Modifier.size(26.dp))
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            Text(text = title, style = MaterialTheme.typography.titleLarge)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    text = "Buka Sekarang",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.width(4.dp))
                Icon(
                    Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun SimulationScreen(
    selections: Map<Int, SimulationOption>,
    isCompleted: Boolean,
    onSelectOption: (Int, SimulationOption) -> Unit,
    onFinish: () -> Unit,
    onReset: () -> Unit,
    onBack: () -> Unit
) {
    val steps = SimulationData.steps
    var currentStepIndex by remember { mutableIntStateOf(0) }
    val currentStep = steps[currentStepIndex]
    val selectedForCurrent = selections[currentStep.index]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Simulasi Ayam Pedaging",
            subtitle = if (isCompleted) "Hasil Analisis Efisiensi" else "Tahap ${currentStepIndex + 1} dari ${steps.size}",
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
                        text = SimulationData.disclaimerNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                if (!isCompleted) {
                    LinearProgressIndicator(
                        progress = { (currentStepIndex + 1) / steps.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )

                    Text(
                        text = currentStep.stageTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = currentStep.prompt,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    currentStep.options.forEach { option ->
                        val isSelected = selectedForCurrent?.id == option.id
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectOption(currentStep.index, option) }
                                .testTag("sim_option_${option.id}"),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.surface
                                }
                            ),
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                            ),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = option.label,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = option.description,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    SimMetricTag("Biaya", option.costScore)
                                    SimMetricTag("Waktu", option.timeScore)
                                    SimMetricTag("Kualitas", option.qualityScore)
                                    SimMetricTag("Aman", option.riskScore)
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = selectedForCurrent != null) {
                        selectedForCurrent?.let { chosen ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Column(Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Konsekuensi Keputusan:",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = chosen.consequenceNote,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { if (currentStepIndex > 0) currentStepIndex-- },
                            enabled = currentStepIndex > 0,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) {
                            Text("Sebelumnya")
                        }

                        if (currentStepIndex < steps.lastIndex) {
                            Button(
                                onClick = { currentStepIndex++ },
                                enabled = selectedForCurrent != null,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("sim_next_button")
                            ) {
                                Text("Lanjut")
                            }
                        } else {
                            Button(
                                onClick = onFinish,
                                enabled = selections.size == steps.size,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("sim_finish_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                )
                            ) {
                                Text("Lihat Hasil")
                            }
                        }
                    }
                } else {
                    val summary = remember(selections) { SimulationData.calculateSummary(selections) }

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
                                text = "SKOR EFISIENSI USAHA",
                                style = MaterialTheme.typography.labelLarge,
                                color = BrightGold
                            )
                            Text(
                                text = "${summary.totalEfficiencyScore} / 100",
                                style = MaterialTheme.typography.displayLarge,
                                color = Color.White
                            )
                            Spacer(Modifier.height(4.dp))
                            Surface(
                                color = BrightGold,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = summary.tierLabel,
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
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Estimasi Biaya", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.8f))
                                    Text(summary.estimatedCostPerKgLabel, style = MaterialTheme.typography.labelLarge, color = Color.White)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Siklus Panen", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.8f))
                                    Text("${summary.estimatedCycleDays} Hari", style = MaterialTheme.typography.labelLarge, color = Color.White)
                                }
                            }
                        }
                    }

                    // Custom Compose Canvas Bar Chart
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                text = "Grafik Dampak Rantai Pasok",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(Modifier.height(12.dp))
                            SimulationBarChart(
                                metrics = listOf(
                                    Triple("Efisiensi Biaya", summary.costControlAvg, DeepForestGreen),
                                    Triple("Ketepatan Waktu", summary.timeAvg, AgriLeafGreen),
                                    Triple("Kualitas Produk", summary.qualityAvg, BrightGold),
                                    Triple("Keamanan Risiko", summary.safetyAvg, Color(0xFF3B82A6))
                                )
                            )
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Rekomendasi Perbaikan",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            summary.recommendations.forEach { rec ->
                                Text(text = "• $rec", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }

                    Button(
                        onClick = {
                            currentStepIndex = 0
                            onReset()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("sim_retry_button")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Ulangi Simulasi dengan Strategi Baru")
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SimMetricTag(label: String, score: Int) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(6.dp)
    ) {
        Text(
            text = "$label: $score",
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun SimulationBarChart(metrics: List<Triple<String, Int, Color>>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        metrics.forEach { (label, value, color) ->
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = label, style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = "$value / 100",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(16.dp)
                ) {
                    drawRoundRect(
                        color = color.copy(alpha = 0.16f),
                        topLeft = Offset.Zero,
                        size = Size(size.width, size.height),
                        cornerRadius = CornerRadius(16f, 16f)
                    )
                    val filledWidth = (size.width * (value.coerceIn(0, 100) / 100f))
                    drawRoundRect(
                        color = color,
                        topLeft = Offset.Zero,
                        size = Size(filledWidth, size.height),
                        cornerRadius = CornerRadius(16f, 16f)
                    )
                }
            }
        }
    }
}

@Composable
fun CaseStudiesScreen(
    completedCaseIds: Set<String>,
    onMarkCaseCompleted: (String) -> Unit,
    onBack: () -> Unit
) {
    val cases = ConceptMapAndCasesData.caseStudies
    var selectedCaseIndex by remember { mutableIntStateOf(0) }
    val currentCase = cases[selectedCaseIndex]
    val notesMap = remember { mutableStateMapOf<String, String>() }
    val guideVisibleMap = remember { mutableStateMapOf<String, Boolean>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Studi Kasus Agribisnis",
            subtitle = "Analisis Masalah & Solusi Nyata",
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    cases.forEachIndexed { idx, cs ->
                        val active = idx == selectedCaseIndex
                        val done = completedCaseIds.contains(cs.id)
                        Button(
                            onClick = { selectedCaseIndex = idx },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = if (active) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Text(
                                text = if (done) "✓ ${idx + 1}" else "Kasus ${idx + 1}",
                                maxLines = 1
                            )
                        }
                    }
                }

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = currentCase.illustrationRes),
                            contentDescription = currentCase.commodity,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(175.dp),
                            contentScale = ContentScale.Crop
                        )
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = currentCase.commodity,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(text = currentCase.title, style = MaterialTheme.typography.titleLarge)
                            Text(text = currentCase.scenario, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                CaseDetailBlock("Permasalahan Utama", currentCase.problems, ErrorContainerLight, ErrorCrimson)
                CaseDetailBlock("Penyebab Akar Masalah", currentCase.causes, WarningContainerLight, WarningOrange)
                CaseDetailBlock("Dampak terhadap Rantai Pasok", currentCase.impacts, MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurface)

                Text(text = "Pertanyaan Analisis", style = MaterialTheme.typography.titleMedium)

                currentCase.analysisQuestions.forEachIndexed { idx, q ->
                    val showGuide = guideVisibleMap[q.id] == true
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "${idx + 1}. ${q.prompt}",
                                style = MaterialTheme.typography.titleSmall
                            )
                            OutlinedTextField(
                                value = notesMap[q.id] ?: "",
                                onValueChange = { notesMap[q.id] = it },
                                label = { Text("Tulis jawaban analisismu...") },
                                minLines = 2,
                                modifier = Modifier.fillMaxWidth()
                            )
                            TextButton(
                                onClick = { guideVisibleMap[q.id] = !showGuide }
                            ) {
                                Text(if (showGuide) "Sembunyikan Pembahasan" else "Lihat Pembahasan Analisis")
                            }
                            AnimatedVisibility(visible = showGuide) {
                                Surface(
                                    color = SuccessContainer,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = q.sampleGuide,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                val isDone = completedCaseIds.contains(currentCase.id)
                Button(
                    onClick = { onMarkCaseCompleted(currentCase.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("mark_case_done_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDone) SuccessGreen else MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (isDone) "Studi Kasus Ini Selesai" else "Tandai Studi Kasus Selesai")
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun CaseDetailBlock(
    title: String,
    items: List<String>,
    containerColor: Color,
    titleColor: Color
) {
    Surface(color = containerColor, shape = MaterialTheme.shapes.medium) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = title, style = MaterialTheme.typography.titleSmall, color = titleColor)
            items.forEach { item ->
                Text(text = "• $item", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun VideosScreen(
    customVideoUrls: Map<String, String>,
    onUpdateVideoUrl: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var editingVideo by remember { mutableStateOf<VideoResource?>(null) }
    var draftUrl by remember { mutableStateOf("") }

    if (editingVideo != null) {
        val target = editingVideo!!
        AlertDialog(
            onDismissRequest = { editingVideo = null },
            title = { Text("Perbarui Tautan YouTube") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Tempel tautan video YouTube khusus untuk materi \"${target.category}\", atau kosongkan untuk kembali ke pencarian default.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(
                        value = draftUrl,
                        onValueChange = { draftUrl = it },
                        label = { Text("URL YouTube") },
                        placeholder = { Text("https://www.youtube.com/watch?v=...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateVideoUrl(target.id, draftUrl)
                    editingVideo = null
                }) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingVideo = null }) {
                    Text("Batal")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        RantaiTopBar(
            title = "Video Pembelajaran",
            subtitle = "6 Topik Peternakan (YouTube)",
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
                        text = "Catatan: Pemutaran video YouTube membutuhkan koneksi internet. Guru atau pengguna dapat memperbarui tautan video tiap kategori kapan saja.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                ConceptMapAndCasesData.videos.forEach { video ->
                    val effectiveUrl = customVideoUrls[video.id]?.takeIf { it.isNotBlank() }
                        ?: video.defaultYoutubeUrl

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .clickable { ShareHelper.openExternalUrl(context, effectiveUrl) }
                            ) {
                                Image(
                                    painter = painterResource(id = video.thumbnailRes),
                                    contentDescription = video.title,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color.Black.copy(alpha = 0.28f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PlayCircle,
                                        contentDescription = "Putar Video",
                                        tint = Color.White,
                                        modifier = Modifier.size(56.dp)
                                    )
                                }
                            }
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.tertiaryContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = video.category,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            draftUrl = customVideoUrls[video.id] ?: ""
                                            editingVideo = video
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Edit,
                                            contentDescription = "Perbarui Tautan Video"
                                        )
                                    }
                                }
                                Text(text = video.title, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = video.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Button(
                                    onClick = { ShareHelper.openExternalUrl(context, effectiveUrl) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("play_video_${video.id}")
                                ) {
                                    Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Tonton Video di YouTube")
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
