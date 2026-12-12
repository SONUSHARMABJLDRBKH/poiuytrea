package com.example.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [Index(value = ["username"], unique = true)]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val username: String,
    val displayName: String,
    val passwordHash: String,
    val avatarColorIndex: Int = 0,
    val currentLevel: Int = 1,
    val xp: Int = 0,
    val highScore: Int = 0,
    val totalScore: Long = 0L,
    val coins: Long = 200L,
    val totalCoinsEarned: Long = 200L,
    val gamesPlayed: Int = 0,
    val correctAnswers: Int = 0,
    val bestStreak: Int = 0,
    val lastDailyClaimDay: Long = 0L,
    val isNpc: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "withdrawals")
data class WithdrawalRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val userId: Long,
    val method: String,
    val coinsSpent: Long,
    val amountInr: Int,
    val destinationSummary: String,
    val status: String = "Pending Review",
    val createdAt: Long = System.currentTimeMillis()
)
