package com.catllery.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catllery.model.Favourite
import com.catllery.repository.CatRepository
import kotlinx.coroutines.launch

class FavouritesViewModel(
    private val repository: CatRepository = CatRepository()
) : ViewModel() {

    private val _favourites = MutableLiveData<List<Favourite>>()
    val favourites: LiveData<List<Favourite>> = _favourites

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        loadFavourites()
    }

    fun loadFavourites() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.getFavourites()
            result.onSuccess { favourites ->
                _favourites.value = favourites
            }.onFailure { throwable ->
                _error.value = throwable.message ?: "Unknown error"
            }

            _isLoading.value = false
        }
    }

    fun removeFavourite(favouriteId: Int) {
        viewModelScope.launch {
            val result = repository.removeFavourite(favouriteId)
            result.onSuccess {
                // Refresh the list after removal
                loadFavourites()
            }.onFailure { throwable ->
                _error.value = "Failed to remove favourite: ${throwable.message}"
            }
        }
    }
}
