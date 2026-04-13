package com.catllery.api

import com.catllery.model.Breed
import com.catllery.model.CatImage
import com.catllery.model.Favourite
import com.catllery.model.FavouriteRequest
import com.catllery.model.FavouriteResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface CatApiService {

    @GET("images/search")
    suspend fun searchImages(
        @Query("limit") limit: Int = 10,
        @Query("breed_ids") breedIds: String? = null,
        @Query("has_breeds") hasBreeds: Int? = null,
        @Query("order") order: String = "RANDOM",
        @Query("size") size: String = "med"
    ): Response<List<CatImage>>

    @GET("images/{id}")
    suspend fun getImage(
        @Path("id") imageId: String
    ): Response<CatImage>

    @GET("breeds")
    suspend fun getBreeds(): Response<List<Breed>>

    @GET("favourites")
    suspend fun getFavourites(
        @Query("limit") limit: Int = 100
    ): Response<List<Favourite>>

    @POST("favourites")
    suspend fun addFavourite(
        @Body request: FavouriteRequest
    ): Response<FavouriteResponse>

    @DELETE("favourites/{id}")
    suspend fun removeFavourite(
        @Path("id") favouriteId: Int
    ): Response<Unit>
}
