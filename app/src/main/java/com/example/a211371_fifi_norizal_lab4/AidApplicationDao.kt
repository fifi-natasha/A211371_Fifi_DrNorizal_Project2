
package com.example.a211371_fifi_norizal_lab4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface AidApplicationDao {

    @Insert
    suspend fun insertApplication(
        application: AidApplication
    )

    @Query("SELECT * FROM aid_applications ORDER BY id DESC")
    fun getAllApplications(): Flow<List<AidApplication>>

    @Delete
    suspend fun deleteApplication(
        application: AidApplication
    )

    @Query("DELETE FROM aid_applications")
    suspend fun deleteAllApplications()
}
