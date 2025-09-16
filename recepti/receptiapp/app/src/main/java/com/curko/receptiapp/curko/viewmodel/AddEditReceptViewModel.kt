package com.curko.receptiapp.curko.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.curko.receptiapp.curko.data.model.Kuhinja
import com.curko.receptiapp.curko.data.model.Recept
import com.curko.receptiapp.curko.data.repository.ReceptRepository
import kotlinx.coroutines.launch
import java.util.Date

class AddEditReceptViewModel(private val repository: ReceptRepository) : ViewModel() {

    private val _recept = MutableLiveData<Recept?>()
    val recept: LiveData<Recept?> = _recept

    fun loadRecept(id: Long) {
        viewModelScope.launch {
            repository.getReceptById(id).asLiveData().observeForever {
                _recept.value = it
            }
        }
    }

    fun saveRecept(
        naziv: String,
        autor: String,
        kuhinja: Kuhinja,
        slikaUri: String?
    ) {
        viewModelScope.launch {
            val currentRecept = _recept.value
            if (currentRecept != null) {
                // Update existing
                val updatedRecept = currentRecept.copy(
                    naziv = naziv,
                    autor = autor,
                    kuhinja = kuhinja,
                    slikaUri = slikaUri,
                    datumKreiranja = currentRecept.datumKreiranja // Keep original creation date
                )
                repository.update(updatedRecept)
            } else {
                // Insert new
                val newRecept = Recept(
                    naziv = naziv,
                    autor = autor,
                    kuhinja = kuhinja,
                    datumKreiranja = Date(), // Set current date for new recipes
                    slikaUri = slikaUri
                )
                repository.insert(newRecept)
            }
        }
    }
}

class AddEditReceptViewModelFactory(private val repository: ReceptRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddEditReceptViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddEditReceptViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}