package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.UserEntity
import com.example.ui.components.AvatarCircle
import com.example.ui.components.formatIndianNumber
import com.example.ui.components.tr
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldCoin
import com.example.ui.theme.NeonCoral
import com.example.ui.theme.SurfaceBorder
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LeaderboardScreen(
    currentUser: UserEntity,
    byLevel: List<UserEntity>,
    byScore: List<UserEntity>,
    byCoins: List<UserEntity>,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableIntStateOf(0) } // 0=Level, 1=Score, 2=Coins
    val players = when (selectedFilter) {
        0 -> byLevel
        1 -> byScore
        else -> byCoins
    }
    val myRank = players.indexOfFirst { it.id == currentUser.id }.let { if (it >= 0) it + 1 else null }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = tr(language, "Leaderboard", "लीडरबोर्ड", "Leaderboard"),
                        style = MaterialTheme.typography.headlineMedium,
                        color = GoldCoin,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (myRank != null) {
                            tr(language, "Your Rank: #$myRank", "आपकी रैंक: #$myRank", "Aapki Rank: #$myRank")
                        } else {
                            tr(language, "Top 50 Khiladi", "टॉप 50 खिलाड़ी", "Top 50 Khiladi")
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = ElectricCyan
                    )
                }
                Icon(
                    imageVector = Icons.Rounded.EmojiEvents,
                    contentDescription = "Leaderboard Trophy",
                    tint = GoldCoin,
                    modifier = Modifier.size(34.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            TabRow(
                selectedTabIndex = selectedFilter,
                containerColor = SurfaceElevated,
                contentColor = ElectricCyan,
                modifier = Modifier.clip(RoundedCornerShape(14.dp))
            ) {
                Tab(
                    selected = selectedFilter == 0,
                    onClick = { selectedFilter = 0 },
                    modifier = Modifier.testTag("lb_tab_level"),
                    text = { Text(tr(language, "Level", "लेवल", "Level")) }
                )
                Tab(
                    selected = selectedFilter == 1,
                    onClick = { selectedFilter = 1 },
                    modifier = Modifier.testTag("lb_tab_score"),
                    text = { Text(tr(language, "Score", "स्कोर", "Score")) }
                )
                Tab(
                    selected = selectedFilter == 2,
                    onClick = { selectedFilter = 2 },
                    modifier = Modifier.testTag("lb_tab_coins"),
                    text = { Text(tr(language, "Coins", "कॉइन्स", "Coins")) }
                )
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(players, key = { _, item -> item.id }) { index, player ->
                    val rank = index + 1
                    val isMe = player.id == currentUser.id
                    val rankColor = when (rank) {
                        1 -> GoldCoin
                        2 -> Color(0xFFE2E8F0)
                        3 -> Color(0xFFCD7F32)
                        else -> TextSecondary
                    }
                    Surface(
                        color = if (isMe) ElectricCyan.copy(alpha = 0.16f) else SurfaceCard,
                        shape = RoundedCornerShape(18.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            width = if (isMe) 1.5.dp else 1.dp,
                            color = if (isMe) ElectricCyan else SurfaceBorder
                        )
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
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(rankColor.copy(alpha = 0.16f))
                                        .border(1.dp, rankColor.copy(alpha = 0.5f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "#$rank",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = rankColor,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                AvatarCircle(player.displayName, player.avatarColorIndex, size = 40.dp)
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = player.displayName,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if (isMe) {
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = tr(language, "(You)", "(आप)", "(Aap)"),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = NeonCoral,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Text(
                                        text = "Lv.${player.currentLevel}/999 • ${formatIndianNumber(player.highScore.toLong())} pts",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary
                                    )
                                }
                            }

                            val statText = when (selectedFilter) {
                                0 -> "Lv.${player.currentLevel}"
                                1 -> formatIndianNumber(player.highScore.toLong())
                                else -> "${formatIndianNumber(player.coins)}c"
                            }
                            Text(
                                text = statText,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (rank <= 3) rankColor else GoldCoin,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
