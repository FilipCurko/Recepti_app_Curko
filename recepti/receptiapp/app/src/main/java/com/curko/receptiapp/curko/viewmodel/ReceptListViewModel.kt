package com.curko.receptiapp.curko.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.curko.receptiapp.curko.data.model.Recept
import com.curko.receptiapp.curko.data.repository.ReceptRepository
import kotlinx.coroutines.launch

class ReceptListViewModel(private val repository: ReceptRepository) : ViewModel() {

    val allRecepti = repository.allRecepti.asLiveData()

    fun delete(recept: Recept) = viewModelScope.launch {
        repository.delete(recept)
    }
}

class ReceptListViewModelFactory(private val repository: ReceptRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReceptListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReceptListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}