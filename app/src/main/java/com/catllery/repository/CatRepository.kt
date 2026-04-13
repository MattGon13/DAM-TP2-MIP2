package com.catllery.repository

import com.catllery.api.CatApiService
import com.catllery.api.RetrofitClient
import com.catllery.model.Breed
import com.catllery.model.CatImage
import com.catllery.model.Favourite
import com.catllery.model.FavouriteRequest
import com.catllery.model.FavouriteResponse

class CatRepository(
    private val apiService: CatApiService = RetrofitClient.instance
) {

    suspend fun searchImages(limit: Int = 10, breedId: String? = null): Result<List<CatImage>> {
        return try {
            val response = apiService.searchImages(
                limit = limit,
                breedIds = breedId
            )
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getBreeds(): Result<List<Breed>> {
        return try {
            val response = apiService.getBreeds()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getFavourites(): Result<List<Favourite>> {
        return try {
            val response = apiService.getFavourites()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addFavourite(imageId: String): Result<FavouriteResponse> {
        return try {
            val response = apiService.addFavourite(FavouriteRequest(imageId = imageId))
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeFavourite(favouriteId: Int): Result<Unit> {
        return try {
            val response = apiService.removeFavourite(favouriteId)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
