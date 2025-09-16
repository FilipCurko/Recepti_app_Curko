package com.curko.receptiapp.curko.data.repository

import com.curko.receptiapp.curko.data.local.ReceptDao
import com.curko.receptiapp.curko.data.model.Recept
import kotlinx.coroutines.flow.Flow

class ReceptRepository(private val receptDao: ReceptDao) {

    val allRecepti: Flow<List<Recept>> = receptDao.getAllRecepti()

    fun getReceptById(id: Long): Flow<Recept?> {
        return receptDao.getReceptById(id)
    }

    suspend fun insert(recept: Recept) {
        receptDao.insertRecept(recept)
    }

    suspend fun update(recept: Recept) {
        receptDao.updateRecept(recept)
    }

    suspend fun delete(recept: Recept) {
        receptDao.deleteRecept(recept)
    }
}