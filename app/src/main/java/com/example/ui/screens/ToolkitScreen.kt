package com.example.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.KaghazBackground
import com.example.ui.theme.KaghazOnBackground
import com.example.ui.theme.ReaderThemeMode
import com.example.ui.theme.SepiaBackground
import com.example.ui.theme.SepiaOnBackground
import com.example.ui.theme.ShabBackground
import com.example.ui.theme.ShabOnBackground
import com.example.ui.viewmodel.BookUiState
import kotlin.math.roundToInt

private data class GroundingStage(
    val count: String,
    val title: String,
    val instruction: String
)

private val groundingStages = listOf(
    GroundingStage(
        count = "0",
        title = "Sakoon Mashq Shuru Karein",
        instruction = "Jab overthinking ya ghabrahat barh jaye, toh apni aankhon ke samne maujood haqeeqat par wapas aane ke liye 5-4-3-2-1 mashq karein."
    ),
    GroundingStage(
        count = "5",
        title = "5 Cheezein Dekhein",
        instruction = "Apne ird-gird nazar daurayein aur 5 aisi cheezein dekhein jo abhi aapke samne hain (maslan: deewar ka rang, darwaza, khidki ki roshni)."
    ),
    GroundingStage(
        count = "4",
        title = "4 Cheezein Chhooyein",
        instruction = "Apne haath se 4 cheezein mehsoos karein: kapde ki narmi, phone ka thanda hissa, kursi ka sahara, ya apne ghutne."
    ),
    GroundingStage(
        count = "3",
        title = "3 Awazein Sunein",
        instruction = "Khamosh ho kar 3 awazein pehchanein: pankhe ki awaz, door traffic ka shor, ya apni hi saans ki aamad-o-raft."
    ),
    GroundingStage(
        count = "2",
        title = "2 Khushbu Ya Bo Soonghein",
        instruction = "Hawa mein maujood 2 khushbu ya bo mehsoos karein — chai, sabun, barish ki mitti, ya taaza hawa."
    ),
    GroundingStage(
        count = "1",
        title = "1 Gehri Saans Aur Shukr",
        instruction = "4 second naak se gehri saans andar lein, 4 second rokein, aur 6 second munh se dheere se chhodein. Aap is lamhe mein mehfooz hain."
    )
)

@Composable
fun ToolkitScreen(
    uiState: BookUiState,
    onAdvanceGrounding: () -> Unit,
    onResetGrounding: () -> Unit,
    onSelectBias: (Int) -> Unit,
    onSetReaderTheme: (ReaderThemeMode) -> Unit,
    onSetReaderFontSize: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 840.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "AMLI NAFSIYAT",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "Nafsiyati Auzar",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Kitab ke usoolon ko rozmarra zindagi mein aazmane ke interactive tareeqe",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                JourneyStatsCard(uiState = uiState)
            }

            item {
                GroundingExerciseCard(
                    step = uiState.groundingStep,
                    onAdvance = onAdvanceGrounding,
                    onReset = onResetGrounding
                )
            }

            item {
                CognitiveBiasExplorerCard(
                    uiState = uiState,
                    onSelectBias = onSelectBias
                )
            }

            item {
                ReaderSettingsCard(
                    currentTheme = uiState.readerTheme,
                    currentFontSizeSp = uiState.readerFontSizeSp,
                    onSelectTheme = onSetReaderTheme,
                    onChangeFontSize = onSetReaderFontSize
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun JourneyStatsCard(uiState: BookUiState) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                RoundedCornerShape(20.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatPill(
                value = "${uiState.completedChapterIds.size}/${uiState.allChapters.size}",
                label = "Abwab Padhe"
            )
            StatPill(
                value = "${uiState.savedInsights.size}",
                label = "Mehfooz Nukat"
            )
            StatPill(
                value = "${uiState.answeredReflections.size}/${uiState.allChapters.size}",
                label = "Khud-Jayeza"
            )
        }
    }
}

@Composable
private fun StatPill(value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun GroundingExerciseCard(
    step: Int,
    onAdvance: () -> Unit,
    onReset: () -> Unit
) {
    val stage = groundingStages[step.coerceIn(0, groundingStages.lastIndex)]
    val infiniteTransition = rememberInfiniteTransition(label = "breathing_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                RoundedCornerShape(24.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.SelfImprovement,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "5-4-3-2-1 Sakoon Mashq",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                if (step > 0) {
                    IconButton(
                        onClick = onReset,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "Dobara shuru karein"
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .size(92.dp)
                    .scale(pulseScale)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (step == 0) "5-1" else stage.count,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            Text(
                text = stage.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Text(
                text = stage.instruction,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Button(
                onClick = onAdvance,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("grounding_next_button")
            ) {
                Text(
                    text = when (step) {
                        0 -> "Mashq Shuru Karein"
                        5 -> "Mashq Mukammal — Dobara Karein"
                        else -> "Agla Marhala"
                    }
                )
            }
        }
    }
}

@Composable
private fun CognitiveBiasExplorerCard(
    uiState: BookUiState,
    onSelectBias: (Int) -> Unit
) {
    val biases = uiState.cognitiveBiases
    if (biases.isEmpty()) return
    val activeBias = biases[uiState.activeBiasIndex.coerceIn(0, biases.lastIndex)]

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                RoundedCornerShape(24.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Psychology,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Dimaghi Dhoka Pehchanein",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                itemsIndexed(biases) { idx, bias ->
                    FilterChip(
                        selected = idx == uiState.activeBiasIndex,
                        onClick = { onSelectBias(idx) },
                        label = { Text(bias.title) },
                        modifier = Modifier.testTag("bias_chip_${bias.id}")
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = activeBias.englishName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "Misal: ${activeBias.dailyExample}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = activeBias.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Tadbeer (Antidote)",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = activeBias.antidote,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReaderSettingsCard(
    currentTheme: ReaderThemeMode,
    currentFontSizeSp: Float,
    onSelectTheme: (ReaderThemeMode) -> Unit,
    onChangeFontSize: (Float) -> Unit
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                RoundedCornerShape(24.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Kitab Ki Poshak (Appearance)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ReaderThemeMode.entries.forEach { mode ->
                    val swatchBg = when (mode) {
                        ReaderThemeMode.KAGHAZ -> KaghazBackground
                        ReaderThemeMode.SEPIA -> SepiaBackground
                        ReaderThemeMode.SHAB -> ShabBackground
                    }
                    val swatchFg = when (mode) {
                        ReaderThemeMode.KAGHAZ -> KaghazOnBackground
                        ReaderThemeMode.SEPIA -> SepiaOnBackground
                        ReaderThemeMode.SHAB -> ShabOnBackground
                    }
                    val isSelected = mode == currentTheme

                    Surface(
                        color = swatchBg,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(
                                width = if (isSelected) 2.5.dp else 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outline
                                },
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectTheme(mode) }
                            .minimumInteractiveComponentSize()
                            .testTag("toolkit_theme_${mode.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = mode.label,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = swatchFg
                            )
                            Text(
                                text = mode.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = swatchFg.copy(alpha = 0.75f)
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Mutala Alfaaz Size",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${currentFontSizeSp.roundToInt()} pt",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Slider(
                    value = currentFontSizeSp,
                    onValueChange = onChangeFontSize,
                    valueRange = 15f..23f,
                    steps = 7
                )
            }
        }
    }
}
