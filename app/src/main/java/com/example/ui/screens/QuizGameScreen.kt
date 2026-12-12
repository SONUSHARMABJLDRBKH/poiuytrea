package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Filter2
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.AppLanguage
import com.example.data.questions.PuzzleChallenge
import com.example.ui.components.LanguageToggleChip
import com.example.ui.components.tr
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.DeepCosmic
import com.example.ui.theme.DeepIndigo
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldCoin
import com.example.ui.theme.NeonCoral
import com.example.ui.theme.SurfaceBorder
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TimerAmber
import com.example.ui.theme.VioletGlow
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedBg
import com.example.ui.viewmodel.AnswerFeedback
import com.example.ui.viewmodel.QuizSessionState

@Composable
fun QuizGameScreen(
    state: QuizSessionState,
    language: AppLanguage,
    hapticsEnabled: Boolean,
    onExit: () -> Unit,
    onCycleLanguage: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onUseFiftyFifty: () -> Unit,
    onUseSkip: () -> Unit,
    onCompletePuzzle: (Boolean) -> Unit
) {
    BackHandler(onBack = onExit)
    val haptics = LocalHapticFeedback.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepCosmic, DeepIndigo, Color(0xFF191240))))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 580.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top HUD: Back, Lives, Streak, Score/Coins, Language
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onExit,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("quiz_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Exit Quiz",
                        tint = TextPrimary
                    )
                }

                // 3 Lives
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    for (i in 1..3) {
                        Icon(
                            imageVector = if (i <= state.lives) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = "Life $i",
                            tint = if (i <= state.lives) NeonCoral else TextMuted,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                // Streak + Coins
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (state.streak >= 2) {
                        Surface(
                            color = NeonCoral.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50),
                            border = androidx.compose.foundation.BorderStroke(1.dp, NeonCoral.copy(alpha = 0.6f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Rounded.LocalFireDepartment,
                                    contentDescription = "Streak",
                                    tint = GoldCoin,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "${state.streak}x",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = GoldCoin,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Surface(
                        color = SurfaceElevated,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.MonetizationOn,
                                contentDescription = "Earned coins",
                                tint = GoldCoin,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "+${state.coinsEarned}",
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldCoin,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    LanguageToggleChip(language = language, onClick = onCycleLanguage)
                }
            }

            Spacer(Modifier.height(6.dp))

            val activePuzzle = state.activePuzzle
            if (activePuzzle != null) {
                PuzzleRoundContent(
                    puzzle = activePuzzle,
                    puzzleResultCorrect = state.puzzleResultCorrect,
                    language = language,
                    onSubmitPuzzle = { ok ->
                        if (hapticsEnabled) {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                        onCompletePuzzle(ok)
                    },
                    modifier = Modifier.weight(1f)
                )
            } else {
                val question = state.currentQuestion
                if (question != null) {
                    // Timer Bar + Score Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Q ${state.currentIndex + 1} / ${state.questions.size} • ${state.category.title(language)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = ElectricCyan
                        )
                        Text(
                            text = "${tr(language, "Score", "स्कोर", "Score")}: ${state.score}",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldCoin,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(6.dp))

                    val timerColor = when {
                        state.timeLeftSeconds <= 5 -> WrongRed
                        state.timeLeftSeconds <= 9 -> TimerAmber
                        else -> ElectricCyan
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        LinearProgressIndicator(
                            progress = { (state.timeLeftSeconds / 15f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .weight(1f)
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = timerColor,
                            trackColor = SurfaceElevated,
                            strokeCap = StrokeCap.Round
                        )
                        Surface(
                            color = timerColor.copy(alpha = 0.2f),
                            shape = CircleShape,
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, timerColor)
                        ) {
                            Text(
                                text = "${state.timeLeftSeconds}s",
                                style = MaterialTheme.typography.labelLarge,
                                color = timerColor,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    // Question Card
                    AnimatedContent(
                        targetState = question.id,
                        modifier = Modifier.weight(0.9f),
                        label = "question_card"
                    ) { _ ->
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            color = SurfaceCard,
                            shape = RoundedCornerShape(24.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(18.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = question.text(language),
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = TextPrimary,
                                        textAlign = TextAlign.Center,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (state.feedback == AnswerFeedback.TIMEOUT) {
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            text = tr(language, "Time's Up!", "समय समाप्त!", "Time Khatam!"),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = WrongRed,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    // 4 Large Thumb-Friendly Option Buttons
                    val options = question.options(language)
                    val labels = listOf("A", "B", "C", "D")
                    Column(
                        verticalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        options.forEachIndexed { idx, optText ->
                            val isEliminated = idx in state.eliminatedOptions
                            val isSelected = state.selectedOption == idx
                            val isCorrectOption = idx == question.correctIndex
                            val revealColors = state.feedback != null

                            val targetBg = when {
                                revealColors && isCorrectOption -> CorrectGreenBg
                                revealColors && isSelected && !isCorrectOption -> WrongRedBg
                                else -> SurfaceCard
                            }
                            val targetBorder = when {
                                revealColors && isCorrectOption -> CorrectGreen
                                revealColors && isSelected && !isCorrectOption -> WrongRed
                                else -> SurfaceBorder
                            }

                            val bgColor by animateColorAsState(targetBg, tween(220), label = "opt_bg_$idx")
                            val borderColor by animateColorAsState(targetBorder, tween(220), label = "opt_bd_$idx")
                            val scale by animateFloatAsState(
                                targetValue = if (revealColors && (isSelected || isCorrectOption)) 1.02f else 1f,
                                animationSpec = spring(dampingRatio = 0.6f),
                                label = "opt_scale_$idx"
                            )

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 54.dp)
                                    .scale(scale)
                                    .alpha(if (isEliminated) 0.22f else 1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable(enabled = !isEliminated && state.feedback == null) {
                                        if (hapticsEnabled) {
                                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        }
                                        onSelectOption(idx)
                                    }
                                    .testTag("quiz_option_$idx"),
                                color = bgColor,
                                shape = RoundedCornerShape(16.dp),
                                border = androidx.compose.foundation.BorderStroke(1.5.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(30.dp)
                                                .clip(CircleShape)
                                                .background(borderColor.copy(alpha = 0.3f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = labels[idx],
                                                style = MaterialTheme.typography.labelLarge,
                                                color = TextPrimary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(Modifier.width(12.dp))
                                        Text(
                                            text = optText,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }

                                    if (revealColors && isCorrectOption) {
                                        Icon(
                                            Icons.Rounded.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = CorrectGreen,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    } else if (revealColors && isSelected && !isCorrectOption) {
                                        Icon(
                                            Icons.Rounded.Close,
                                            contentDescription = "Wrong",
                                            tint = WrongRed,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    // Lifelines Bar: 50-50 and Skip (1 per game each)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onUseFiftyFifty,
                            enabled = !state.usedFiftyFifty && state.feedback == null,
                            shape = RoundedCornerShape(16.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.5.dp,
                                if (!state.usedFiftyFifty) ElectricCyan else SurfaceBorder
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("lifeline_5050")
                        ) {
                            Icon(
                                Icons.Rounded.Filter2,
                                contentDescription = "50-50 lifeline",
                                tint = if (!state.usedFiftyFifty) ElectricCyan else TextMuted,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "50-50",
                                color = if (!state.usedFiftyFifty) ElectricCyan else TextMuted,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedButton(
                            onClick = onUseSkip,
                            enabled = !state.usedSkip && state.feedback == null,
                            shape = RoundedCornerShape(16.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.5.dp,
                                if (!state.usedSkip) GoldCoin else SurfaceBorder
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("lifeline_skip")
                        ) {
                            Icon(
                                Icons.Rounded.SkipNext,
                                contentDescription = "Skip lifeline",
                                tint = if (!state.usedSkip) GoldCoin else TextMuted,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = tr(language, "Skip", "स्किप", "Skip"),
                                color = if (!state.usedSkip) GoldCoin else TextMuted,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PuzzleRoundContent(
    puzzle: PuzzleChallenge,
    puzzleResultCorrect: Boolean?,
    language: AppLanguage,
    onSubmitPuzzle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = VioletGlow.copy(alpha = 0.25f),
            shape = RoundedCornerShape(50),
            border = androidx.compose.foundation.BorderStroke(1.dp, VioletGlow)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.Extension, contentDescription = null, tint = GoldCoin, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = tr(
                        language,
                        "BONUS PUZZLE ROUND (+75 Coins!)",
                        "बोनस पहेली राउंड (+75 कॉइन!)",
                        "BONUS PUZZLE ROUND (+75 Coins!)"
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    color = GoldCoin,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        when (puzzle) {
            is PuzzleChallenge.WordJumble -> {
                val letters = remember(puzzle.id) {
                    puzzle.answerWord.mapIndexed { i, c -> i to c }.shuffled()
                }
                val selectedTileIndices = remember(puzzle.id) { mutableStateListOf<Int>() }
                val formedWord = selectedTileIndices.joinToString("") { idx -> letters[idx].second.toString() }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SurfaceCard,
                    shape = RoundedCornerShape(24.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = tr(language, "Unscramble the Word!", "अक्षरों को सही क्रम में जोड़ें!", "Letters jodo aur Word banao!"),
                            style = MaterialTheme.typography.titleLarge,
                            color = ElectricCyan,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "${tr(language, "Hint", "संकेत", "Hint")}: ${puzzle.hint(language)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(16.dp))

                        // Answer slots
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            for (i in puzzle.answerWord.indices) {
                                val ch = formedWord.getOrNull(i)?.toString() ?: "_"
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            when (puzzleResultCorrect) {
                                                true -> CorrectGreenBg
                                                false -> WrongRedBg
                                                null -> SurfaceElevated
                                            }
                                        )
                                        .border(
                                            1.5.dp,
                                            when (puzzleResultCorrect) {
                                                true -> CorrectGreen
                                                false -> WrongRed
                                                null -> ElectricCyan.copy(alpha = 0.6f)
                                            },
                                            RoundedCornerShape(10.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = ch,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                // Tappable Letter Tiles
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    letters.forEachIndexed { idx, (_, char) ->
                        val isUsed = idx in selectedTileIndices
                        Surface(
                            modifier = Modifier
                                .size(52.dp)
                                .alpha(if (isUsed) 0.25f else 1f)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(enabled = !isUsed && puzzleResultCorrect == null) {
                                    selectedTileIndices.add(idx)
                                }
                                .testTag("jumble_tile_$idx"),
                            color = SurfaceElevated,
                            shape = RoundedCornerShape(14.dp),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, GoldCoin.copy(alpha = 0.65f))
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = char.toString(),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = GoldCoin,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Action Row: Backspace + Submit
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            if (selectedTileIndices.isNotEmpty()) {
                                selectedTileIndices.removeAt(selectedTileIndices.lastIndex)
                            }
                        },
                        enabled = selectedTileIndices.isNotEmpty() && puzzleResultCorrect == null,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                    ) {
                        Icon(Icons.Rounded.Backspace, contentDescription = "Undo", modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(tr(language, "Undo", "हटाएं", "Undo"))
                    }

                    Button(
                        onClick = {
                            onSubmitPuzzle(formedWord.equals(puzzle.answerWord, ignoreCase = true))
                        },
                        enabled = formedWord.length == puzzle.answerWord.length && puzzleResultCorrect == null,
                        colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1.4f)
                            .height(52.dp)
                            .testTag("puzzle_submit_button")
                    ) {
                        Text(
                            text = tr(language, "CHECK WORD", "चेक करें", "CHECK KARO"),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            is PuzzleChallenge.NumberSequence -> {
                var chosenIndex by remember(puzzle.id) { mutableStateOf<Int?>(null) }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SurfaceCard,
                    shape = RoundedCornerShape(24.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = puzzle.prompt(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = puzzle.sequenceDisplay,
                            style = MaterialTheme.typography.headlineMedium,
                            color = GoldCoin,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    puzzle.options.chunked(2).forEachIndexed { rowIdx, pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEachIndexed { colIdx, num ->
                                val idx = rowIdx * 2 + colIdx
                                val isChosen = chosenIndex == idx
                                val isRight = idx == puzzle.correctIndex
                                val bg = when {
                                    puzzleResultCorrect != null && isRight -> CorrectGreenBg
                                    puzzleResultCorrect != null && isChosen && !isRight -> WrongRedBg
                                    else -> SurfaceCard
                                }
                                val border = when {
                                    puzzleResultCorrect != null && isRight -> CorrectGreen
                                    puzzleResultCorrect != null && isChosen && !isRight -> WrongRed
                                    else -> ElectricCyan.copy(alpha = 0.5f)
                                }
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(64.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .clickable(enabled = puzzleResultCorrect == null) {
                                            chosenIndex = idx
                                            onSubmitPuzzle(idx == puzzle.correctIndex)
                                        }
                                        .testTag("sequence_opt_$idx"),
                                    color = bg,
                                    shape = RoundedCornerShape(18.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.5.dp, border)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = num.toString(),
                                            style = MaterialTheme.typography.headlineSmall,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
            }

            is PuzzleChallenge.MatchPair -> {
                val pairs = remember(puzzle.id, language) { puzzle.pairs(language) }
                val rightItems = remember(puzzle.id, language) { pairs.map { it.second }.shuffled() }
                var selectedLeft by remember(puzzle.id) { mutableStateOf<Int?>(null) }
                val matchedLeftIndices = remember(puzzle.id) { mutableStateMapOf<Int, String>() }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SurfaceCard,
                    shape = RoundedCornerShape(24.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = puzzle.title(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = ElectricCyan,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = tr(
                                language,
                                "Tap left item, then tap its match on right",
                                "बाएं आइटम को दबाएं, फिर दाएं से सही जोड़ी मिलाएं",
                                "Left tap karo, fir Right se sahi match chuno"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Left Column
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                pairs.forEachIndexed { idx, (leftText, _) ->
                                    val isMatched = idx in matchedLeftIndices
                                    val isSelected = selectedLeft == idx
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(54.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable(enabled = !isMatched && puzzleResultCorrect == null) {
                                                selectedLeft = idx
                                            }
                                            .testTag("match_left_$idx"),
                                        color = when {
                                            isMatched -> CorrectGreenBg
                                            isSelected -> ElectricCyan.copy(alpha = 0.25f)
                                            else -> SurfaceElevated
                                        },
                                        shape = RoundedCornerShape(14.dp),
                                        border = androidx.compose.foundation.BorderStroke(
                                            1.5.dp,
                                            when {
                                                isMatched -> CorrectGreen
                                                isSelected -> ElectricCyan
                                                else -> SurfaceBorder
                                            }
                                        )
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 8.dp)
                                        ) {
                                            Text(
                                                text = leftText,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = TextPrimary,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }

                            // Right Column
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rightItems.forEachIndexed { rIdx, rightText ->
                                    val isMatched = matchedLeftIndices.values.contains(rightText)
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(54.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable(enabled = !isMatched && selectedLeft != null && puzzleResultCorrect == null) {
                                                val lIdx = selectedLeft ?: return@clickable
                                                if (pairs[lIdx].second == rightText) {
                                                    matchedLeftIndices[lIdx] = rightText
                                                    selectedLeft = null
                                                    if (matchedLeftIndices.size == pairs.size) {
                                                        onSubmitPuzzle(true)
                                                    }
                                                } else {
                                                    selectedLeft = null
                                                    onSubmitPuzzle(false)
                                                }
                                            }
                                            .testTag("match_right_$rIdx"),
                                        color = if (isMatched) CorrectGreenBg else SurfaceElevated,
                                        shape = RoundedCornerShape(14.dp),
                                        border = androidx.compose.foundation.BorderStroke(
                                            1.5.dp,
                                            if (isMatched) CorrectGreen else GoldCoin.copy(alpha = 0.5f)
                                        )
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 8.dp)
                                        ) {
                                            Text(
                                                text = rightText,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = TextPrimary,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}
