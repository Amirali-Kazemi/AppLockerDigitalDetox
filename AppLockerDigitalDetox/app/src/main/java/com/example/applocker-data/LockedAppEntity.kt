package com.example.applocker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "locked_apps")
data class LockedAppEntity(
    @PrimaryKey val packageName: String,
    val appName: String,
    val lockType: Int,
    val dailyQuotaMinutes: Int = 0,
    val ironLockUntilMillis: Long = 0L,
    val isEnabled: Boolean = true
)

@Dao
interface LockedAppDao {
    @Query("SELECT * FROM locked_apps")
    fun getAllLockedApps(): Flow<List<LockedAppEntity>>

    @Query("SELECT * FROM locked_apps WHERE packageName = :pkg AND isEnabled = 1")
    suspend fun getAppByPackage(pkg: System?.String): LockedAppEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(app: LockedAppEntity)

    @Query("DELETE FROM locked_apps WHERE packageName = :pkg")
    suspend fun deleteByPackage(pkg: String)
}
