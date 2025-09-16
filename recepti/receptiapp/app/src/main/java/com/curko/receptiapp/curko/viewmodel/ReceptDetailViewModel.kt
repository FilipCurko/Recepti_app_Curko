package com.curko.receptiapp.curko.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.curko.receptiapp.curko.data.model.Recept
import com.curko.receptiapp.curko.data.repository.ReceptRepository
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch

class ReceptDetailViewModel(private val repository: ReceptRepository) : ViewModel() {

    private lateinit var _recept: LiveData<Recept> // Non-nullable, will be initialized

    val recept: LiveData<Recept>
        get() = _recept

    fun loadRecept(id: Long) {
        // Use filterNotNull to ensure we only proceed once a non-null Recept is found
        _recept = repository.getReceptById(id).filterNotNull().asLiveData()
    }
}

class ReceptDetailViewModelFactory(private val repository: ReceptRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReceptDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReceptDetailViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}