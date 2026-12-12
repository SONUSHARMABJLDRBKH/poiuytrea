package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SportsCricket
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.AppLanguage
import com.example.data.local.UserEntity
import com.example.data.questions.QuizCategory
import com.example.data.repository.GameRepository
import com.example.ui.components.AvatarCircle
import com.example.ui.components.CoinPill
import com.example.ui.components.LanguageToggleChip
import com.example.ui.components.LevelBadge
import com.example.ui.components.formatIndianNumber
import com.example.ui.components.tr
import com.example.ui.theme.CatBollywoodColor
import com.example.ui.theme.CatCricketColor
import com.example.ui.theme.CatGkColor
import com.example.ui.theme.CatIndiaBiharColor
import com.example.ui.theme.CatScienceColor
import com.example.ui.theme.DeepCosmic
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldCoin
import com.example.ui.theme.NeonCoral
import com.example.ui.theme.SurfaceBorder
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletGlow

@Composable
fun HomeScreen(
    user: UserEntity,
    language: AppLanguage,
    onCycleLanguage: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenWallet: () -> Unit,
    onStartCategory: (QuizCategory) -> Unit,
    onClaimDailyBonus: () -> Unit,
    modifier: Modifier = Modifier
) {
    val today = System.currentTimeMillis() / 86_400_000L
    val canClaimDaily = user.lastDailyClaimDay < today

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Bar: Profile + Coins + Language + Settings
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        AvatarCircle(user.displayName, user.avatarColorIndex, size = 44.dp)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(
                                text = user.displayName,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            LevelBadge(level = user.currentLevel)
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CoinPill(coins = user.coins, onClick = onOpenWallet)
                        LanguageToggleChip(language = language, onClick = onCycleLanguage)
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "Settings",
                                tint = TextSecondary
                            )
                        }
                    }
                }
            }

            // Hero Level Mode Card (1 - 999)
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = SurfaceCard,
                    border = androidx.compose.foundation.BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box {
                        Image(
                            painter = painterResource(id = R.drawable.img_quiz_hero),
                            contentDescription = stringResource(id = R.string.hero_banner_desc),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(195.dp),
                            alpha = 0.35f
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(195.dp)
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            DeepCosmic.copy(alpha = 0.92f),
                                            DeepCosmic.copy(alpha = 0.55f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "DIMAAG KA DAHI",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = GoldCoin,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = tr(
                                            language,
                                            "Level ${user.currentLevel} of ${GameRepository.MAX_LEVEL}",
                                            "लेवल ${user.currentLevel} / ${GameRepository.MAX_LEVEL}",
                                            "Level ${user.currentLevel} / ${GameRepository.MAX_LEVEL}"
                                        ),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = ElectricCyan
                                    )
                                }

                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable(enabled = canClaimDaily, onClick = onClaimDailyBonus)
                                        .testTag("daily_bonus_button"),
                                    color = if (canClaimDaily) GoldCoin else SurfaceElevated,
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CardGiftcard,
                                            contentDescription = "Daily Bonus",
                                            tint = if (canClaimDaily) Color.Black else TextSecondary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = if (canClaimDaily) "+150c" else tr(language, "Claimed", "लिया", "Done"),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (canClaimDaily) Color.Black else TextSecondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(10.dp))

                            // XP Progress towards next level
                            val xpProgress = (user.xp.toFloat() / GameRepository.XP_PER_LEVEL).coerceIn(0f, 1f)
                            LinearProgressIndicator(
                                progress = { xpProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = ElectricCyan,
                                trackColor = SurfaceElevated,
                                strokeCap = StrokeCap.Round
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "${user.xp} / ${GameRepository.XP_PER_LEVEL} XP to Level ${(user.currentLevel + 1).coerceAtMost(999)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )

                            Spacer(Modifier.height(12.dp))

                            Button(
                                onClick = { onStartCategory(QuizCategory.ALL_LEVEL) },
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = NeonCoral),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("play_level_mode_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = tr(
                                        language,
                                        "PLAY LEVEL ${user.currentLevel}",
                                        "लेवल ${user.currentLevel} खेलें",
                                        "KHELO LEVEL ${user.currentLevel}"
                                    ),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Stats Strip: High Score, Best Streak, Games
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMiniCard(
                        icon = Icons.Rounded.EmojiEvents,
                        iconTint = GoldCoin,
                        label = tr(language, "High Score", "हाई स्कोर", "High Score"),
                        value = formatIndianNumber(user.highScore.toLong()),
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        icon = Icons.Rounded.LocalFireDepartment,
                        iconTint = NeonCoral,
                        label = tr(language, "Best Streak", "बेस्ट स्ट्रीक", "Best Streak"),
                        value = "${user.bestStreak}x",
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        icon = Icons.Rounded.AutoAwesome,
                        iconTint = ElectricCyan,
                        label = tr(language, "Win Rate", "सही जवाब", "Correct"),
                        value = "${user.correctAnswers}",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Categories Section Header
            item {
                Text(
                    text = tr(
                        language,
                        "Choose Category (16 Questions Each)",
                        "विषय चुनें (हर विषय में 16 सवाल)",
                        "Category Chuno (Har ek mein 16 Sawal)"
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            // 5 Categories + Puzzle hint
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CategoryCard(
                            category = QuizCategory.GK,
                            icon = Icons.Rounded.Public,
                            accent = CatGkColor,
                            language = language,
                            onClick = { onStartCategory(QuizCategory.GK) },
                            modifier = Modifier.weight(1f)
                        )
                        CategoryCard(
                            category = QuizCategory.CRICKET,
                            icon = Icons.Rounded.SportsCricket,
                            accent = CatCricketColor,
                            language = language,
                            onClick = { onStartCategory(QuizCategory.CRICKET) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CategoryCard(
                            category = QuizCategory.BOLLYWOOD,
                            icon = Icons.Rounded.Movie,
                            accent = CatBollywoodColor,
                            language = language,
                            onClick = { onStartCategory(QuizCategory.BOLLYWOOD) },
                            modifier = Modifier.weight(1f)
                        )
                        CategoryCard(
                            category = QuizCategory.SCIENCE,
                            icon = Icons.Rounded.Science,
                            accent = CatScienceColor,
                            language = language,
                            onClick = { onStartCategory(QuizCategory.SCIENCE) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    CategoryCardWide(
                        category = QuizCategory.BIHAR_INDIA,
                        icon = Icons.Rounded.TempleHindu,
                        accent = CatIndiaBiharColor,
                        language = language,
                        onClick = { onStartCategory(QuizCategory.BIHAR_INDIA) }
                    )
                }
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    icon: ImageVector,
    iconTint: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = SurfaceCard,
        shape = RoundedCornerShape(18.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = label, tint = iconTint, modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CategoryCard(
    category: QuizCategory,
    icon: ImageVector,
    accent: Color,
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(118.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("category_${category.id}"),
        color = SurfaceCard,
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.18f))
                        .border(1.dp, accent.copy(alpha = 0.5f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = category.title(language), tint = accent, modifier = Modifier.size(20.dp))
                }
                Text(
                    text = "16 Qs",
                    style = MaterialTheme.typography.labelSmall,
                    color = accent,
                    fontWeight = FontWeight.Bold
                )
            }
            Column {
                Text(
                    text = category.title(language),
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = category.subtitle(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun CategoryCardWide(
    category: QuizCategory,
    icon: ImageVector,
    accent: Color,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("category_${category.id}"),
        color = SurfaceCard,
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, accent.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.18f))
                        .border(1.dp, accent.copy(alpha = 0.55f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = category.title(language), tint = accent, modifier = Modifier.size(24.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = category.title(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = category.subtitle(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
            Surface(
                color = accent.copy(alpha = 0.2f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = tr(language, "PLAY →", "खेलें →", "KHELO →"),
                    style = MaterialTheme.typography.labelLarge,
                    color = accent,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}
