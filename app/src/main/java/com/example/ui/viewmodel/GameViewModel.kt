package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffectPlayer
import com.example.data.local.AppDatabase
import com.example.data.local.AppLanguage
import com.example.data.local.PreferencesManager
import com.example.data.local.UserEntity
import com.example.data.local.UserPreferences
import com.example.data.local.WithdrawalRequestEntity
import com.example.data.questions.PuzzleBank
import com.example.data.questions.PuzzleChallenge
import com.example.data.questions.QuizCategory
import com.example.data.questions.QuizQuestion
import com.example.data.questions.QuizQuestionBank
import com.example.data.repository.GameRepository
import com.example.data.repository.RewardTier
import com.example.data.repository.WithdrawalMethod
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AnswerFeedback {
    CORRECT, WRONG, TIMEOUT
}

enum class MainTab {
    HOME, LEADERBOARD, WALLET, PROFILE
}

enum class AppScreen {
    MAIN_TABS, QUIZ_GAME, GAME_OVER, SETTINGS
}

data class QuizSessionState(
    val category: QuizCategory = QuizCategory.GK,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val answeredInGame: Int = 0,
    val timeLeftSeconds: Int = 15,
    val lives: Int = 3,
    val score: Int = 0,
    val coinsEarned: Long = 0L,
    val xpEarned: Int = 0,
    val streak: Int = 0,
    val bestStreak: Int = 0,
    val correctCount: Int = 0,
    val usedFiftyFifty: Boolean = false,
    val usedSkip: Boolean = false,
    val eliminatedOptions: Set<Int> = emptySet(),
    val selectedOption: Int? = null,
    val feedback: AnswerFeedback? = null,
    val activePuzzle: PuzzleChallenge? = null,
    val puzzleCounter: Int = 0,
    val puzzleResultCorrect: Boolean? = null,
    val isVictoryClear: Boolean = false,
    val isNewHighScore: Boolean = false,
    val previousLevel: Int = 1,
    val updatedLevel: Int = 1
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

data class AuthUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getInstance(application)
    private val prefsManager = PreferencesManager(application)
    private val repository = GameRepository(database.gameDao(), prefsManager)
    val soundPlayer = SoundEffectPlayer()

    val preferences: StateFlow<UserPreferences> = repository.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserPreferences())

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentUser: StateFlow<UserEntity?> = preferences
        .flatMapLatest { prefs ->
            val id = prefs.activeUserId
            if (id == null) flowOf(null) else repository.observeUser(id)
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val localAccounts: StateFlow<List<UserEntity>> = repository.localAccountsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val leaderboardByLevel: StateFlow<List<UserEntity>> = repository.leaderboardByLevel
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val leaderboardByScore: StateFlow<List<UserEntity>> = repository.leaderboardByScore
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val leaderboardByCoins: StateFlow<List<UserEntity>> = repository.leaderboardByCoins
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val withdrawals: StateFlow<List<WithdrawalRequestEntity>> = preferences
        .flatMapLatest { prefs ->
            val id = prefs.activeUserId
            if (id == null) flowOf(emptyList()) else repository.observeWithdrawals(id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activeTab = MutableStateFlow(MainTab.HOME)
    val activeTab: StateFlow<MainTab> = _activeTab.asStateFlow()

    private val _currentScreen = MutableStateFlow(AppScreen.MAIN_TABS)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _authUiState = MutableStateFlow(AuthUiState())
    val authUiState: StateFlow<AuthUiState> = _authUiState.asStateFlow()

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.ensureSeededChallengers()
        }
        viewModelScope.launch {
            preferences.collect { prefs ->
                soundPlayer.isEnabled = prefs.soundEnabled
            }
        }
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun clearAuthError() {
        _authUiState.update { it.copy(errorMessage = null) }
    }

    fun selectTab(tab: MainTab) {
        soundPlayer.playTap()
        _activeTab.value = tab
    }

    fun openSettings() {
        soundPlayer.playTap()
        _currentScreen.value = AppScreen.SETTINGS
    }

    fun navigateBackToTabs() {
        timerJob?.cancel()
        soundPlayer.playTap()
        _currentScreen.value = AppScreen.MAIN_TABS
    }

    fun cycleLanguage() {
        soundPlayer.playTap()
        viewModelScope.launch {
            repository.setLanguage(preferences.value.language.next())
        }
    }

    fun setLanguage(lang: AppLanguage) {
        soundPlayer.playTap()
        viewModelScope.launch {
            repository.setLanguage(lang)
        }
    }

    fun toggleSound(enabled: Boolean) {
        viewModelScope.launch {
            repository.setSoundEnabled(enabled)
            if (enabled) soundPlayer.playTap()
        }
    }

    fun toggleHaptics(enabled: Boolean) {
        soundPlayer.playTap()
        viewModelScope.launch {
            repository.setHapticsEnabled(enabled)
        }
    }

    fun signUp(displayName: String, username: String, password: String) {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true)
            val result = repository.signUp(displayName, username, password)
            result.onSuccess {
                soundPlayer.playLevelUp()
                _authUiState.value = AuthUiState(isLoading = false)
                _toastMessage.value = "Swagat hai, ${it.displayName}! +250 Welcome Coins mile!"
            }.onFailure { err ->
                _authUiState.value = AuthUiState(isLoading = false, errorMessage = err.message)
            }
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true)
            val result = repository.login(username, password)
            result.onSuccess {
                soundPlayer.playCorrect()
                _authUiState.value = AuthUiState(isLoading = false)
                _toastMessage.value = "Welcome back, ${it.displayName}!"
            }.onFailure { err ->
                soundPlayer.playWrong()
                _authUiState.value = AuthUiState(isLoading = false, errorMessage = err.message)
            }
        }
    }

    fun switchAccount(userId: Long) {
        soundPlayer.playTap()
        viewModelScope.launch {
            repository.switchToExistingLocalAccount(userId)
        }
    }

    fun continueAsGuest() {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true)
            val result = repository.continueAsGuest()
            _authUiState.value = AuthUiState(isLoading = false)
            result.onSuccess { soundPlayer.playTap() }
        }
    }

    fun logout() {
        timerJob?.cancel()
        soundPlayer.playTap()
        viewModelScope.launch {
            repository.logout()
            _currentScreen.value = AppScreen.MAIN_TABS
            _activeTab.value = MainTab.HOME
        }
    }

    fun claimDailyBonus() {
        val user = currentUser.value ?: return
        viewModelScope.launch {
            val result = repository.claimDailyBonus(user.id)
            result.onSuccess { coins ->
                soundPlayer.playCoin()
                _toastMessage.value = "Daily Bonus claimed! +$coins Coins added!"
            }.onFailure { err ->
                _toastMessage.value = err.message
            }
        }
    }

    fun submitWithdrawal(method: WithdrawalMethod, tier: RewardTier, destinationSummary: String) {
        val user = currentUser.value ?: return
        viewModelScope.launch {
            val result = repository.submitWithdrawal(user.id, method, tier, destinationSummary)
            result.onSuccess { req ->
                soundPlayer.playCoin()
                _toastMessage.value =
                    "Request #${req.id} saved! ₹${req.amountInr} via ${req.method} (Pending Review)"
            }.onFailure { err ->
                soundPlayer.playWrong()
                _toastMessage.value = err.message ?: "Withdrawal failed"
            }
        }
    }

    fun startQuiz(category: QuizCategory) {
        val user = currentUser.value
        val questions = QuizQuestionBank.questionsForCategory(category).take(15)
        timerJob?.cancel()
        soundPlayer.playTap()
        _quizState.value = QuizSessionState(
            category = category,
            questions = questions,
            currentIndex = 0,
            answeredInGame = 0,
            timeLeftSeconds = 15,
            lives = 3,
            score = 0,
            coinsEarned = 0L,
            xpEarned = 0,
            streak = 0,
            bestStreak = 0,
            correctCount = 0,
            previousLevel = user?.currentLevel ?: 1,
            updatedLevel = user?.currentLevel ?: 1
        )
        _currentScreen.value = AppScreen.QUIZ_GAME
        startQuestionTimer()
    }

    private fun startQuestionTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            var remaining = 15
            while (remaining > 0) {
                delay(1000L)
                val state = _quizState.value
                if (state.feedback != null || state.activePuzzle != null || _currentScreen.value != AppScreen.QUIZ_GAME) {
                    return@launch
                }
                remaining -= 1
                _quizState.update { it.copy(timeLeftSeconds = remaining) }
                if (remaining in 1..5) {
                    soundPlayer.playTick()
                }
            }
            onTimeExpired()
        }
    }

    private fun onTimeExpired() {
        val state = _quizState.value
        if (state.feedback != null || state.activePuzzle != null) return
        soundPlayer.playWrong()
        val newLives = (state.lives - 1).coerceAtLeast(0)
        _quizState.update {
            it.copy(
                lives = newLives,
                streak = 0,
                feedback = AnswerFeedback.TIMEOUT
            )
        }
        viewModelScope.launch {
            delay(1100L)
            advanceAfterQuestion(wasSkip = false)
        }
    }

    fun selectAnswer(optionIndex: Int) {
        val state = _quizState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null || state.activePuzzle != null) return
        if (optionIndex in state.eliminatedOptions) return

        timerJob?.cancel()
        val isCorrect = optionIndex == question.correctIndex
        if (isCorrect) {
            soundPlayer.playCorrect()
            val newStreak = state.streak + 1
            val streakBonus = if (newStreak >= 2) (newStreak - 1) * 15 else 0
            val speedBonus = state.timeLeftSeconds * 4
            val points = 100 + streakBonus + speedBonus
            val coins = 30L + (if (newStreak >= 3) 20L else 0L)
            val xp = 25 + (if (newStreak >= 3) 10 else 0)
            _quizState.update {
                it.copy(
                    selectedOption = optionIndex,
                    feedback = AnswerFeedback.CORRECT,
                    score = it.score + points,
                    coinsEarned = it.coinsEarned + coins,
                    xpEarned = it.xpEarned + xp,
                    streak = newStreak,
                    bestStreak = maxOf(it.bestStreak, newStreak),
                    correctCount = it.correctCount + 1
                )
            }
        } else {
            soundPlayer.playWrong()
            val newLives = (state.lives - 1).coerceAtLeast(0)
            _quizState.update {
                it.copy(
                    selectedOption = optionIndex,
                    feedback = AnswerFeedback.WRONG,
                    lives = newLives,
                    streak = 0
                )
            }
        }

        viewModelScope.launch {
            delay(1000L)
            advanceAfterQuestion(wasSkip = false)
        }
    }

    fun useFiftyFifty() {
        val state = _quizState.value
        val question = state.currentQuestion ?: return
        if (state.usedFiftyFifty || state.feedback != null || state.activePuzzle != null) return
        soundPlayer.playTap()
        val wrongIndices = (0..3).filter { it != question.correctIndex }.shuffled().take(2).toSet()
        _quizState.update {
            it.copy(
                usedFiftyFifty = true,
                eliminatedOptions = wrongIndices
            )
        }
    }

    fun useSkip() {
        val state = _quizState.value
        if (state.usedSkip || state.feedback != null || state.activePuzzle != null) return
        timerJob?.cancel()
        soundPlayer.playTap()
        _quizState.update { it.copy(usedSkip = true) }
        advanceAfterQuestion(wasSkip = true)
    }

    private fun advanceAfterQuestion(wasSkip: Boolean) {
        val state = _quizState.value
        if (state.lives <= 0) {
            finishGame(isVictory = false)
            return
        }

        val nextAnswered = if (wasSkip) state.answeredInGame else state.answeredInGame + 1
        val nextIndex = state.currentIndex + 1

        // Trigger puzzle round after every 5 answered questions (e.g. after Q5, Q10)
        if (!wasSkip && nextAnswered > 0 && nextAnswered % 5 == 0 && nextIndex < state.questions.size) {
            val puzzle = PuzzleBank.nextPuzzle(state.puzzleCounter)
            _quizState.update {
                it.copy(
                    currentIndex = nextIndex,
                    answeredInGame = nextAnswered,
                    selectedOption = null,
                    feedback = null,
                    eliminatedOptions = emptySet(),
                    activePuzzle = puzzle,
                    puzzleCounter = it.puzzleCounter + 1,
                    puzzleResultCorrect = null
                )
            }
            return
        }

        if (nextIndex >= state.questions.size) {
            finishGame(isVictory = true)
            return
        }

        _quizState.update {
            it.copy(
                currentIndex = nextIndex,
                answeredInGame = nextAnswered,
                timeLeftSeconds = 15,
                selectedOption = null,
                feedback = null,
                eliminatedOptions = emptySet()
            )
        }
        startQuestionTimer()
    }

    fun completePuzzle(solvedCorrectly: Boolean) {
        val state = _quizState.value
        if (state.activePuzzle == null || state.puzzleResultCorrect != null) return

        if (solvedCorrectly) {
            soundPlayer.playLevelUp()
            _quizState.update {
                it.copy(
                    puzzleResultCorrect = true,
                    score = it.score + 150,
                    coinsEarned = it.coinsEarned + 75L,
                    xpEarned = it.xpEarned + 40
                )
            }
        } else {
            soundPlayer.playWrong()
            _quizState.update {
                it.copy(puzzleResultCorrect = false)
            }
        }

        viewModelScope.launch {
            delay(1100L)
            val current = _quizState.value
            if (current.currentIndex >= current.questions.size) {
                finishGame(isVictory = true)
            } else {
                _quizState.update {
                    it.copy(
                        activePuzzle = null,
                        puzzleResultCorrect = null,
                        timeLeftSeconds = 15
                    )
                }
                startQuestionTimer()
            }
        }
    }

    private fun finishGame(isVictory: Boolean) {
        timerJob?.cancel()
        val state = _quizState.value
        val victoryCoins = if (isVictory) 100L else 0L
        val victoryScore = if (isVictory) 200 else 0
        val victoryXp = if (isVictory) 50 else 10

        val finalScore = state.score + victoryScore
        val finalCoins = state.coinsEarned + victoryCoins
        val finalXp = state.xpEarned + victoryXp

        val user = currentUser.value
        val isNewHigh = user != null && finalScore > user.highScore && finalScore > 0

        if (isVictory || isNewHigh) {
            soundPlayer.playLevelUp()
        }

        viewModelScope.launch {
            var updatedLevel = user?.currentLevel ?: 1
            if (user != null) {
                val updatedUser = repository.recordGameResult(
                    userId = user.id,
                    scoreEarned = finalScore,
                    coinsEarned = finalCoins,
                    xpEarned = finalXp,
                    correctCount = state.correctCount,
                    bestGameStreak = state.bestStreak
                )
                if (updatedUser != null) {
                    updatedLevel = updatedUser.currentLevel
                }
            }
            _quizState.update {
                it.copy(
                    score = finalScore,
                    coinsEarned = finalCoins,
                    xpEarned = finalXp,
                    isVictoryClear = isVictory,
                    isNewHighScore = isNewHigh,
                    updatedLevel = updatedLevel,
                    activePuzzle = null
                )
            }
            _currentScreen.value = AppScreen.GAME_OVER
        }
    }
}
