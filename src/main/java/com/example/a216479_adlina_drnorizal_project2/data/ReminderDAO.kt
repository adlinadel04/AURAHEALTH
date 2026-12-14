package com.example.a216479_adlina_drnorizal_project2.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE) //add new reminder row
    suspend fun insert(reminder: ReminderEntity)

    @Query("SELECT * FROM reminders")
    fun getAll(): Flow<List<ReminderEntity>> //getAll() automatically pushes the updated list to the UI.

    @Query("UPDATE reminders SET isEnabled = :enabled WHERE id = :id")
    suspend fun setEnabled(id: String, enabled: Boolean) //true or false

    @Query("SELECT COUNT(*) FROM reminders") //how many reminders are saved
    suspend fun count(): Int
}