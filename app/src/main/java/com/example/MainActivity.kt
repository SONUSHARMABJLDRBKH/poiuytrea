package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.tr
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.GameOverScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LeaderboardScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizGameScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.WalletScreen
import com.example.ui.theme.DeepCosmic
import com.example.ui.theme.DeepIndigo
import com.example.ui.theme.DimaagKaDahiTheme
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.GameViewModel
import com.example.ui.viewmodel.MainTab

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DimaagKaDahiTheme {
                DimaagKaDahiApp()
            }
        }
    }
}

@Composable
fun DimaagKaDahiApp(viewModel: GameViewModel = viewModel()) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val localAccounts by viewModel.localAccounts.collectAsStateWithLifecycle()
    val authState by viewModel.authUiState.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val lbLevel by viewModel.leaderboardByLevel.collectAsStateWithLifecycle()
    val lbScore by viewModel.leaderboardByScore.collectAsStateWithLifecycle()
    val lbCoins by viewModel.leaderboardByCoins.collectAsStateWithLifecycle()
    val withdrawals by viewModel.withdrawals.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(toastMessage) {
        val msg = toastMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearToast()
    }

    val user = currentUser
    if (user == null) {
        Box(modifier = Modifier.fillMaxSize()) {
            AuthScreen(
                language = prefs.language,
                authState = authState,
                savedAccounts = localAccounts,
                onCycleLanguage = viewModel::cycleLanguage,
                onLogin = viewModel::login,
                onSignUp = viewModel::signUp,
                onSwitchSavedAccount = viewModel::switchAccount,
                onContinueAsGuest = viewModel::continueAsGuest,
                onClearError = viewModel::clearAuthError
            )
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            )
        }
        return
    }

    when (currentScreen) {
        AppScreen.QUIZ_GAME -> {
            QuizGameScreen(
                state = quizState,
                language = prefs.language,
                hapticsEnabled = prefs.hapticsEnabled,
                onExit = viewModel::navigateBackToTabs,
                onCycleLanguage = viewModel::cycleLanguage,
                onSelectOption = viewModel::selectAnswer,
                onUseFiftyFifty = viewModel::useFiftyFifty,
                onUseSkip = viewModel::useSkip,
                onCompletePuzzle = viewModel::completePuzzle
            )
        }

        AppScreen.GAME_OVER -> {
            GameOverScreen(
                state = quizState,
                language = prefs.language,
                onPlayAgain = { viewModel.startQuiz(quizState.category) },
                onGoHome = viewModel::navigateBackToTabs
            )
        }

        AppScreen.SETTINGS -> {
            SettingsScreen(
                preferences = prefs,
                onBack = viewModel::navigateBackToTabs,
                onSelectLanguage = viewModel::setLanguage,
                onToggleSound = viewModel::toggleSound,
                onToggleHaptics = viewModel::toggleHaptics
            )
        }

        AppScreen.MAIN_TABS -> {
            Scaffold(
                containerColor = Color.Transparent,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    NavigationBar(
                        containerColor = SurfaceCard,
                        contentColor = TextPrimary
                    ) {
                        val lang = prefs.language
                        NavigationBarItem(
                            selected = activeTab == MainTab.HOME,
                            onClick = { viewModel.selectTab(MainTab.HOME) },
                            icon = {
                                Icon(
                                    if (activeTab == MainTab.HOME) Icons.Rounded.Home else Icons.Outlined.Home,
                                    contentDescription = "Home"
                                )
                            },
                            label = { Text(tr(lang, "Home", "होम", "Home")) },
                            colors = navColors(),
                            modifier = Modifier.testTag("nav_home")
                        )
                        NavigationBarItem(
                            selected = activeTab == MainTab.LEADERBOARD,
                            onClick = { viewModel.selectTab(MainTab.LEADERBOARD) },
                            icon = {
                                Icon(
                                    if (activeTab == MainTab.LEADERBOARD) Icons.Rounded.EmojiEvents else Icons.Outlined.EmojiEvents,
                                    contentDescription = "Leaderboard"
                                )
                            },
                            label = { Text(tr(lang, "Ranks", "रैंक", "Ranks")) },
                            colors = navColors(),
                            modifier = Modifier.testTag("nav_leaderboard")
                        )
                        NavigationBarItem(
                            selected = activeTab == MainTab.WALLET,
                            onClick = { viewModel.selectTab(MainTab.WALLET) },
                            icon = {
                                Icon(
                                    if (activeTab == MainTab.WALLET) Icons.Rounded.AccountBalanceWallet else Icons.Outlined.AccountBalanceWallet,
                                    contentDescription = "Wallet"
                                )
                            },
                            label = { Text(tr(lang, "Wallet", "वॉलेट", "Wallet")) },
                            colors = navColors(),
                            modifier = Modifier.testTag("nav_wallet")
                        )
                        NavigationBarItem(
                            selected = activeTab == MainTab.PROFILE,
                            onClick = { viewModel.selectTab(MainTab.PROFILE) },
                            icon = {
                                Icon(
                                    if (activeTab == MainTab.PROFILE) Icons.Rounded.Person else Icons.Outlined.Person,
                                    contentDescription = "Profile"
                                )
                            },
                            label = { Text(tr(lang, "Profile", "प्रोफ़ाइल", "Profile")) },
                            colors = navColors(),
                            modifier = Modifier.testTag("nav_profile")
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(DeepCosmic, DeepIndigo)))
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (activeTab) {
                        MainTab.HOME -> HomeScreen(
                            user = user,
                            language = prefs.language,
                            onCycleLanguage = viewModel::cycleLanguage,
                            onOpenSettings = viewModel::openSettings,
                            onOpenWallet = { viewModel.selectTab(MainTab.WALLET) },
                            onStartCategory = viewModel::startQuiz,
                            onClaimDailyBonus = viewModel::claimDailyBonus
                        )

                        MainTab.LEADERBOARD -> LeaderboardScreen(
                            currentUser = user,
                            byLevel = lbLevel,
                            byScore = lbScore,
                            byCoins = lbCoins,
                            language = prefs.language
                        )

                        MainTab.WALLET -> WalletScreen(
                            user = user,
                            withdrawals = withdrawals,
                            language = prefs.language,
                            onSubmitWithdrawal = viewModel::submitWithdrawal
                        )

                        MainTab.PROFILE -> ProfileScreen(
                            user = user,
                            preferences = prefs,
                            onSelectLanguage = viewModel::setLanguage,
                            onToggleSound = viewModel::toggleSound,
                            onToggleHaptics = viewModel::toggleHaptics,
                            onLogout = viewModel::logout
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun navColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = ElectricCyan,
    selectedTextColor = ElectricCyan,
    indicatorColor = SurfaceElevated,
    unselectedIconColor = TextSecondary,
    unselectedTextColor = TextSecondary
)
