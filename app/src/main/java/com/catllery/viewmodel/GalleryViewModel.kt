package com.catllery.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catllery.model.Breed
import com.catllery.model.CatImage
import com.catllery.repository.CatRepository
import kotlinx.coroutines.launch

class GalleryViewModel(
    private val repository: CatRepository = CatRepository()
) : ViewModel() {

    private val _images = MutableLiveData<List<CatImage>>()
    val images: LiveData<List<CatImage>> = _images

    private val _breeds = MutableLiveData<List<Breed>>()
    val breeds: LiveData<List<Breed>> = _breeds

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    // Keep track of favourited image IDs for toggling the star icon
    private val _favouriteIds = MutableLiveData<Set<String>>(emptySet())
    val favouriteIds: LiveData<Set<String>> = _favouriteIds

    init {
        loadImages()
        loadBreeds()
        loadFavouriteIds()
    }

    fun loadImages(breedId: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.searchImages(limit = 20, breedId = breedId)
            result.onSuccess { images ->
                _images.value = images
            }.onFailure { throwable ->
                _error.value = throwable.message ?: "Unknown error"
            }

            _isLoading.value = false
        }
    }

    fun loadBreeds() {
        viewModelScope.launch {
            val result = repository.getBreeds()
            result.onSuccess { breeds ->
                _breeds.value = breeds
            }
        }
    }

    private fun loadFavouriteIds() {
        viewModelScope.launch {
            val result = repository.getFavourites()
            result.onSuccess { favourites ->
                _favouriteIds.value = favourites.mapNotNull { it.imageId }.toSet()
            }
        }
    }

    fun addFavourite(imageId: String) {
        viewModelScope.launch {
            val result = repository.addFavourite(imageId)
            result.onSuccess {
                val current = _favouriteIds.value.orEmpty().toMutableSet()
                current.add(imageId)
                _favouriteIds.value = current
            }.onFailure { throwable ->
                _error.value = "Failed to add favourite: ${throwable.message}"
            }
        }
    }

    fun removeFavouriteByImageId(imageId: String) {
        viewModelScope.launch {
            // First find the favourite ID for this image
            val favsResult = repository.getFavourites()
            favsResult.onSuccess { favourites ->
                val fav = favourites.find { it.imageId == imageId }
                if (fav != null) {
                    val removeResult = repository.removeFavourite(fav.id)
                    removeResult.onSuccess {
                        val current = _favouriteIds.value.orEmpty().toMutableSet()
                        current.remove(imageId)
                        _favouriteIds.value = current
                    }.onFailure { throwable ->
                        _error.value = "Failed to remove favourite: ${throwable.message}"
                    }
                }
            }
        }
    }

    fun toggleFavourite(imageId: String) {
        val currentFavs = _favouriteIds.value.orEmpty()
        if (currentFavs.contains(imageId)) {
            removeFavouriteByImageId(imageId)
        } else {
            addFavourite(imageId)
        }
    }
}
