package com.curko.receptiapp.curko.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.curko.receptiapp.curko.data.model.Recept
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceptDao {
    @Query("SELECT * FROM recepti ORDER BY datumKreiranja DESC")
    fun getAllRecepti(): Flow<List<Recept>>

    @Query("SELECT * FROM recepti WHERE id = :id")
    fun getReceptById(id: Long): Flow<Recept?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecept(recept: Recept)

    @Update
    suspend fun updateRecept(recept: Recept)

    @Delete
    suspend fun deleteRecept(recept: Recept)
}