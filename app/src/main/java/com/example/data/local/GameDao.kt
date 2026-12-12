package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    fun observeUser(userId: Long): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    suspend fun getUserById(userId: Long): UserEntity?

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): UserEntity?

    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int

    @Query("SELECT * FROM users WHERE isNpc = 0 ORDER BY id DESC")
    fun observeLocalAccounts(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users ORDER BY currentLevel DESC, highScore DESC LIMIT 50")
    fun observeLeaderboardByLevel(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users ORDER BY highScore DESC, currentLevel DESC LIMIT 50")
    fun observeLeaderboardByScore(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users ORDER BY coins DESC, currentLevel DESC LIMIT 50")
    fun observeLeaderboardByCoins(): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: UserEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUsersIgnore(users: List<UserEntity>)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("SELECT * FROM withdrawals WHERE userId = :userId ORDER BY createdAt DESC")
    fun observeWithdrawals(userId: Long): Flow<List<WithdrawalRequestEntity>>

    @Insert
    suspend fun insertWithdrawal(withdrawal: WithdrawalRequestEntity): Long

    @Transaction
    suspend fun redeemCoinsTransaction(
        userId: Long,
        method: String,
        coinsToSpend: Long,
        amountInr: Int,
        destinationSummary: String
    ): WithdrawalRequestEntity {
        val user = getUserById(userId) ?: throw IllegalStateException("User not found")
        if (user.coins < coinsToSpend) {
            throw IllegalStateException("Insufficient coins")
        }
        updateUser(user.copy(coins = user.coins - coinsToSpend))
        val request = WithdrawalRequestEntity(
            userId = userId,
            method = method,
            coinsSpent = coinsToSpend,
            amountInr = amountInr,
            destinationSummary = destinationSummary,
            status = "Pending Review (Local)"
        )
        val rowId = insertWithdrawal(request)
        return request.copy(id = rowId)
    }
}
