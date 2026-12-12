package com.example.data.repository

import com.example.data.local.AppLanguage
import com.example.data.local.GameDao
import com.example.data.local.PreferencesManager
import com.example.data.local.UserEntity
import com.example.data.local.UserPreferences
import com.example.data.local.WithdrawalRequestEntity
import java.security.MessageDigest
import java.security.SecureRandom
import kotlin.math.min
import kotlinx.coroutines.flow.Flow

enum class RewardTier(val coinsRequired: Long, val amountInr: Int, val labelEn: String, val labelHi: String) {
    TIER_5K(5_000L, 10, "5,000 Coins → ₹10 INR", "5,000 कॉइन → ₹10 INR"),
    TIER_25K(25_000L, 40, "25,000 Coins → ₹40 INR", "25,000 कॉइन → ₹40 INR"),
    TIER_100K(100_000L, 100, "1,00,000 Coins → ₹100 INR", "1,00,000 कॉइन → ₹100 INR")
}

enum class WithdrawalMethod(val code: String, val labelEn: String, val labelHi: String) {
    UPI("UPI", "UPI ID", "UPI आईडी"),
    BANK("BANK", "Bank Account", "बैंक खाता"),
    GIFT("GIFT", "Gift Voucher", "गिफ्ट वाउचर")
}

object PasswordHasher {
    private val random = SecureRandom()

    fun hashPassword(password: String): String {
        val salt = ByteArray(16)
        random.nextBytes(salt)
        val saltHex = salt.joinToString("") { "%02x".format(it) }
        val digest = sha256("$saltHex:$password")
        return "$saltHex:$digest"
    }

    fun verifyPassword(password: String, stored: String): Boolean {
        val parts = stored.split(":")
        if (parts.size != 2) return false
        val saltHex = parts[0]
        val expectedHash = parts[1]
        return sha256("$saltHex:$password") == expectedHash
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }
}

class GameRepository(
    private val gameDao: GameDao,
    private val preferencesManager: PreferencesManager
) {
    companion object {
        const val MAX_LEVEL = 999
        const val XP_PER_LEVEL = 100
        const val DAILY_BONUS_COINS = 150L
    }

    val preferencesFlow: Flow<UserPreferences> = preferencesManager.preferencesFlow
    val localAccountsFlow: Flow<List<UserEntity>> = gameDao.observeLocalAccounts()
    val leaderboardByLevel: Flow<List<UserEntity>> = gameDao.observeLeaderboardByLevel()
    val leaderboardByScore: Flow<List<UserEntity>> = gameDao.observeLeaderboardByScore()
    val leaderboardByCoins: Flow<List<UserEntity>> = gameDao.observeLeaderboardByCoins()

    fun observeUser(userId: Long): Flow<UserEntity?> = gameDao.observeUser(userId)

    fun observeWithdrawals(userId: Long): Flow<List<WithdrawalRequestEntity>> =
        gameDao.observeWithdrawals(userId)

    suspend fun ensureSeededChallengers() {
        val existingCount = gameDao.getUserCount()
        if (existingCount == 0) {
            val challengers = listOf(
                UserEntity(username = "patna_king", displayName = "Aarav Patna", passwordHash = "NPC", avatarColorIndex = 0, currentLevel = 420, xp = 50, highScore = 2450, totalScore = 48000, coins = 96400, totalCoinsEarned = 140000, gamesPlayed = 180, correctAnswers = 1420, bestStreak = 18, isNpc = true),
                UserEntity(username = "cricket_guru", displayName = "Rohit Sharma Fan", passwordHash = "NPC", avatarColorIndex = 1, currentLevel = 315, xp = 20, highScore = 1980, totalScore = 36500, coins = 64200, totalCoinsEarned = 88000, gamesPlayed = 134, correctAnswers = 1050, bestStreak = 15, isNpc = true),
                UserEntity(username = "bolly_queen", displayName = "Ananya Filmy", passwordHash = "NPC", avatarColorIndex = 2, currentLevel = 210, xp = 80, highScore = 1720, totalScore = 24800, coins = 41500, totalCoinsEarned = 55000, gamesPlayed = 95, correctAnswers = 760, bestStreak = 14, isNpc = true),
                UserEntity(username = "science_ninja", displayName = "Vikram Astro", passwordHash = "NPC", avatarColorIndex = 3, currentLevel = 145, xp = 40, highScore = 1490, totalScore = 18200, coins = 29800, totalCoinsEarned = 36000, gamesPlayed = 72, correctAnswers = 540, bestStreak = 12, isNpc = true),
                UserEntity(username = "mithila_mind", displayName = "Priya Darbhanga", passwordHash = "NPC", avatarColorIndex = 4, currentLevel = 88, xp = 60, highScore = 1150, totalScore = 11200, coins = 16500, totalCoinsEarned = 21000, gamesPlayed = 48, correctAnswers = 360, bestStreak = 11, isNpc = true),
                UserEntity(username = "dahi_master", displayName = "Raju Bhaiya", passwordHash = "NPC", avatarColorIndex = 5, currentLevel = 45, xp = 10, highScore = 880, totalScore = 6200, coins = 9400, totalCoinsEarned = 12000, gamesPlayed = 28, correctAnswers = 210, bestStreak = 9, isNpc = true),
                UserEntity(username = "gaya_genius", displayName = "Sneha Kumari", passwordHash = "NPC", avatarColorIndex = 0, currentLevel = 22, xp = 70, highScore = 640, totalScore = 3100, coins = 5200, totalCoinsEarned = 6400, gamesPlayed = 15, correctAnswers = 112, bestStreak = 7, isNpc = true),
                UserEntity(username = "quiz_chotu", displayName = "Bunty Babua", passwordHash = "NPC", avatarColorIndex = 2, currentLevel = 8, xp = 30, highScore = 380, totalScore = 1200, coins = 1850, totalCoinsEarned = 2100, gamesPlayed = 7, correctAnswers = 48, bestStreak = 5, isNpc = true)
            )
            gameDao.insertUsersIgnore(challengers)
        }
    }

    suspend fun signUp(displayName: String, usernameRaw: String, password: String): Result<UserEntity> {
        val cleanName = displayName.trim()
        val cleanUsername = usernameRaw.trim().lowercase().replace(" ", "")
        if (cleanName.length < 2) {
            return Result.failure(IllegalArgumentException("Name kam se kam 2 letters ka ho"))
        }
        if (cleanUsername.length < 3) {
            return Result.failure(IllegalArgumentException("Username kam se kam 3 characters ka ho"))
        }
        if (password.length < 4) {
            return Result.failure(IllegalArgumentException("Password kam se kam 4 characters ka ho"))
        }
        val existing = gameDao.getUserByUsername(cleanUsername)
        if (existing != null) {
            return Result.failure(IllegalArgumentException("Ye username pehle se registered hai. Login karein!"))
        }
        val newUser = UserEntity(
            username = cleanUsername,
            displayName = cleanName,
            passwordHash = PasswordHasher.hashPassword(password),
            avatarColorIndex = (cleanUsername.hashCode() and 0x7fffffff) % 6,
            currentLevel = 1,
            xp = 0,
            coins = 250L, // Signup welcome bonus!
            totalCoinsEarned = 250L,
            isNpc = false
        )
        val id = gameDao.insertUser(newUser)
        val saved = newUser.copy(id = id)
        preferencesManager.setActiveUserId(id)
        return Result.success(saved)
    }

    suspend fun login(usernameRaw: String, password: String): Result<UserEntity> {
        val cleanUsername = usernameRaw.trim().lowercase().replace(" ", "")
        if (cleanUsername.isEmpty() || password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Username aur password dono daalein"))
        }
        val user = gameDao.getUserByUsername(cleanUsername)
            ?: return Result.failure(IllegalArgumentException("Account nahi mila. Naya Sign Up karein!"))
        if (user.isNpc || !PasswordHasher.verifyPassword(password, user.passwordHash)) {
            return Result.failure(IllegalArgumentException("Galat password! Dobara try karein"))
        }
        preferencesManager.setActiveUserId(user.id)
        return Result.success(user)
    }

    suspend fun switchToExistingLocalAccount(userId: Long) {
        val user = gameDao.getUserById(userId) ?: return
        if (!user.isNpc) {
            preferencesManager.setActiveUserId(user.id)
        }
    }

    suspend fun continueAsGuest(): Result<UserEntity> {
        val existingGuest = gameDao.getUserByUsername("guest_player")
        if (existingGuest != null) {
            preferencesManager.setActiveUserId(existingGuest.id)
            return Result.success(existingGuest)
        }
        val guest = UserEntity(
            username = "guest_player",
            displayName = "Guest Khiladi",
            passwordHash = "GUEST",
            avatarColorIndex = 4,
            currentLevel = 1,
            coins = 200L,
            totalCoinsEarned = 200L,
            isNpc = false
        )
        val id = gameDao.insertUser(guest)
        val saved = guest.copy(id = id)
        preferencesManager.setActiveUserId(id)
        return Result.success(saved)
    }

    suspend fun logout() {
        preferencesManager.setActiveUserId(null)
    }

    suspend fun setLanguage(language: AppLanguage) = preferencesManager.setLanguage(language)
    suspend fun setSoundEnabled(enabled: Boolean) = preferencesManager.setSoundEnabled(enabled)
    suspend fun setHapticsEnabled(enabled: Boolean) = preferencesManager.setHapticsEnabled(enabled)

    suspend fun recordGameResult(
        userId: Long,
        scoreEarned: Int,
        coinsEarned: Long,
        xpEarned: Int,
        correctCount: Int,
        bestGameStreak: Int
    ): UserEntity? {
        val user = gameDao.getUserById(userId) ?: return null
        val totalXp = user.xp + xpEarned
        val levelsGained = totalXp / XP_PER_LEVEL
        val newLevel = min(MAX_LEVEL, user.currentLevel + levelsGained)
        val remainingXp = if (newLevel >= MAX_LEVEL) 0 else totalXp % XP_PER_LEVEL
        val levelUpCoinBonus = if (newLevel > user.currentLevel) (newLevel - user.currentLevel) * 100L else 0L
        val totalCoinsGain = coinsEarned + levelUpCoinBonus

        val updated = user.copy(
            currentLevel = newLevel,
            xp = remainingXp,
            highScore = maxOf(user.highScore, scoreEarned),
            totalScore = user.totalScore + scoreEarned,
            coins = user.coins + totalCoinsGain,
            totalCoinsEarned = user.totalCoinsEarned + totalCoinsGain,
            gamesPlayed = user.gamesPlayed + 1,
            correctAnswers = user.correctAnswers + correctCount,
            bestStreak = maxOf(user.bestStreak, bestGameStreak)
        )
        gameDao.updateUser(updated)
        return updated
    }

    suspend fun claimDailyBonus(userId: Long): Result<Long> {
        val user = gameDao.getUserById(userId)
            ?: return Result.failure(IllegalStateException("User not found"))
        val today = System.currentTimeMillis() / 86_400_000L
        if (user.lastDailyClaimDay >= today) {
            return Result.failure(IllegalStateException("Aaj ka Daily Bonus pehle hi claim ho chuka hai!"))
        }
        val updated = user.copy(
            coins = user.coins + DAILY_BONUS_COINS,
            totalCoinsEarned = user.totalCoinsEarned + DAILY_BONUS_COINS,
            lastDailyClaimDay = today
        )
        gameDao.updateUser(updated)
        return Result.success(DAILY_BONUS_COINS)
    }

    suspend fun submitWithdrawal(
        userId: Long,
        method: WithdrawalMethod,
        tier: RewardTier,
        destinationSummary: String
    ): Result<WithdrawalRequestEntity> {
        val cleanDest = destinationSummary.trim()
        if (cleanDest.length < 4) {
            return Result.failure(IllegalArgumentException("Valid payment details enter karein"))
        }
        return try {
            val result = gameDao.redeemCoinsTransaction(
                userId = userId,
                method = method.code,
                coinsToSpend = tier.coinsRequired,
                amountInr = tier.amountInr,
                destinationSummary = cleanDest
            )
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
