package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.InstallMobile
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ConceptMapAndCasesData
import com.example.model.LocalProgressState
import com.example.ui.theme.AgriLeafGreen
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepForestGreen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinish: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
        delay(2200)
        onFinish()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepForestGreen, AgriLeafGreen)
                )
            )
            .statusBarsPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + slideInVertically(initialOffsetY = { 40 })
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 480.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_art),
                    contentDescription = "Logo RANTAI TERNAK",
                    modifier = Modifier
                        .size(116.dp)
                        .clip(RoundedCornerShape(28.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(20.dp))
                Text(
                    text = "RANTAI TERNAK",
                    style = MaterialTheme.typography.displaySmall,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "\"Belajar Rantai Pasok, Membangun Agribisnis Ternak yang Efisien.\"",
                    style = MaterialTheme.typography.bodyLarge,
                    color = BrightGold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(20.dp))
                Image(
                    painter = painterResource(id = R.drawable.img_hero_peternakan),
                    contentDescription = "Ilustrasi Peternakan RANTAI TERNAK",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clip(RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(22.dp))
                Surface(
                    color = Color.White.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "RAHMA NINGSI, S.Pt.",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Text(
                            text = "SMK NEGERI 9 BONE",
                            style = MaterialTheme.typography.labelLarge,
                            color = BrightGold
                        )
                        Text(
                            text = "Dasar-Dasar Agribisnis Ternak • Kelas X Fase E",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = onFinish,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrightGold,
                        contentColor = DeepForestGreen
                    ),
                    modifier = Modifier.testTag("splash_enter_button")
                ) {
                    Text("Masuk ke Beranda", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    progressState: LocalProgressState,
    onStartLearning: () -> Unit,
    onOpenGuide: () -> Unit,
    onOpenGoals: () -> Unit,
    onOpenChapters: () -> Unit,
    onOpenConceptMap: () -> Unit,
    onOpenVideos: () -> Unit,
    onOpenSimulation: () -> Unit,
    onOpenCaseStudies: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenEvaluation: () -> Unit,
    onOpenReflection: () -> Unit,
    onOpenCertificate: () -> Unit,
    onOpenShareDialog: () -> Unit,
    onOpenProgressHistory: () -> Unit
) {
    var showInstallInfoDialog by remember { mutableStateOf(false) }

    val animatedProgress by animateFloatAsState(
        targetValue = progressState.overallProgressPercent / 100f,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "home_progress"
    )

    if (showInstallInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInstallInfoDialog = false },
            icon = { Icon(Icons.Default.InstallMobile, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
            title = { Text("Akses Aplikasi & Offline", style = MaterialTheme.typography.headlineMedium) },
            text = {
                Text(
                    text = "Aplikasi Android RANTAI TERNAK sudah terpasang langsung di perangkatmu.\n\n" +
                        "• Seluruh 6 Bab Materi, Peta Konsep Interaktif, Simulasi Ayam Pedaging, Studi Kasus, Kuis, Evaluasi, Refleksi, dan Sertifikat PDF dapat dibuka tanpa internet dan tanpa login.\n" +
                        "• Hanya pemutaran video YouTube eksternal yang memerlukan koneksi internet.\n" +
                        "• Untuk membagikan aplikasi ke teman atau guru lain, gunakan tombol BAGIKAN APLIKASI RANTAI TERNAK.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(onClick = { showInstallInfoDialog = false }) {
                    Text("Mengerti")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Hero Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(DeepForestGreen, AgriLeafGreen)
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp)
                    .align(Alignment.Center)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_launcher_art),
                            contentDescription = "Logo Rantai Ternak",
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "RANTAI TERNAK",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White
                            )
                            Text(
                                text = "SMK NEGERI 9 BONE",
                                style = MaterialTheme.typography.labelMedium,
                                color = BrightGold
                            )
                        }
                    }

                    Surface(
                        color = Color.White.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "Tanpa Login",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_hero_peternakan),
                                contentDescription = "Ekosistem Rantai Pasok Peternakan",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.55f))
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(14.dp)
                            ) {
                                Text(
                                    text = "Selamat Datang di RANTAI TERNAK",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White
                                )
                                Text(
                                    text = "Dasar-Dasar Agribisnis Ternak • Kelas X Fase E SMK",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BrightGold
                                )
                            }
                        }

                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Media pembelajaran interaktif alur rantai pasok (supply chain) agribisnis ternak dari penyediaan input produksi hingga konsumen akhir.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(10.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.School,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Guru Pengampu: RAHMA NINGSI, S.Pt.",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = "Tujuan: ${ConceptMapAndCasesData.mainLearningGoal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(14.dp))
                            Button(
                                onClick = onStartLearning,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("start_learning_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Text(
                                    text = "MULAI BELAJAR",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.width(8.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                            }
                        }
                    }
                }
            }
        }

        // Main Content Body
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 840.dp)
                .align(Alignment.CenterHorizontally)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Progres Belajar Lokal Card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Progres Belajar Lokal",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Tersimpan otomatis di perangkat ini",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "${progressState.overallProgressPercent}%",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.primaryContainer
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        ProgressMiniPill("Bab Selesai", "${progressState.completedChapters.size}/6")
                        ProgressMiniPill("Nilai Kuis", progressState.quizBestScore?.toString() ?: "-")
                        ProgressMiniPill("Evaluasi", progressState.evalBestScore?.toString() ?: "-")
                        ProgressMiniPill("Simulasi", progressState.simulationBestScore?.let { "$it%" } ?: "-")
                    }
                    Spacer(Modifier.height(8.dp))
                    TextButton(
                        onClick = onOpenProgressHistory,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.testTag("home_history_button")
                    ) {
                        Text("Lihat Riwayat Belajar & Pengaturan Reset")
                    }
                }
            }

            // Quick Guide & Goals Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onOpenGuide,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_guide_button")
                ) {
                    Icon(Icons.Default.HelpOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Petunjuk", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onOpenGoals,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_goals_button")
                ) {
                    Icon(Icons.Default.Flag, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Tujuan & Indikator", maxLines = 1)
                }
            }

            // Menu Pembelajaran Utama
            Text(
                text = "Menu Pembelajaran Utama",
                style = MaterialTheme.typography.titleMedium
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HomeMenuCard(
                        title = "Materi 6 Bab",
                        subtitle = "${progressState.completedChapters.size}/6 bab selesai",
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = onOpenChapters,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_materi_card")
                    )
                    HomeMenuCard(
                        title = "Peta Konsep",
                        subtitle = "7 tahap alur interaktif",
                        icon = Icons.Default.AccountTree,
                        accentColor = MaterialTheme.colorScheme.secondary,
                        onClick = onOpenConceptMap,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_peta_konsep_card")
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HomeMenuCard(
                        title = "Simulasi Usaha",
                        subtitle = "Ayam pedaging (9 tahap)",
                        icon = Icons.Default.Science,
                        accentColor = MaterialTheme.colorScheme.tertiary,
                        onClick = onOpenSimulation,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_simulasi_card")
                    )
                    HomeMenuCard(
                        title = "Studi Kasus",
                        subtitle = "Ayam, sapi & telur",
                        icon = Icons.Default.BusinessCenter,
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = onOpenCaseStudies,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_studi_kasus_card")
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HomeMenuCard(
                        title = "Video Belajar",
                        subtitle = "6 topik peternakan",
                        icon = Icons.Default.PlayCircle,
                        accentColor = MaterialTheme.colorScheme.secondary,
                        onClick = onOpenVideos,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_video_card")
                    )
                    HomeMenuCard(
                        title = "Kuis Interaktif",
                        subtitle = "15 soal acak + bahas",
                        icon = Icons.Default.Quiz,
                        accentColor = MaterialTheme.colorScheme.tertiary,
                        onClick = onOpenQuiz,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_kuis_card")
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HomeMenuCard(
                        title = "Evaluasi Akhir",
                        subtitle = "20 soal bertingkat",
                        icon = Icons.Default.AssignmentTurnedIn,
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = onOpenEvaluation,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_evaluasi_card")
                    )
                    HomeMenuCard(
                        title = "Refleksi",
                        subtitle = "Catatan pemahaman",
                        icon = Icons.Default.EditNote,
                        accentColor = MaterialTheme.colorScheme.secondary,
                        onClick = onOpenReflection,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("menu_refleksi_card")
                    )
                }
            }

            // Certificate Highlight Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                ),
                shape = MaterialTheme.shapes.large,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenCertificate)
                    .testTag("menu_sertifikat_card")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.tertiary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.WorkspacePremium,
                            contentDescription = "Sertifikat Pembelajaran",
                            tint = Color.White
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Sertifikat Pembelajaran Digital",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = "Cetak atau simpan bukti penyelesaian belajar dalam format PDF.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            // Share & Install Actions
            Button(
                onClick = onOpenShareDialog,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("share_app_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Icon(Icons.Default.Share, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "BAGIKAN APLIKASI RANTAI TERNAK",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            OutlinedButton(
                onClick = { showInstallInfoDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("install_info_button")
            ) {
                Icon(Icons.Default.InstallMobile, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("INSTAL & AKSES OFFLINE APLIKASI")
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ProgressMiniPill(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun HomeMenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
