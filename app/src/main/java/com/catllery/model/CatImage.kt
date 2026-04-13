package com.catllery.model

import com.google.gson.annotations.SerializedName

data class CatImage(
    @SerializedName("id") val id: String,
    @SerializedName("url") val url: String,
    @SerializedName("width") val width: Int,
    @SerializedName("height") val height: Int,
    @SerializedName("breeds") val breeds: List<Breed>? = null,
    @SerializedName("categories") val categories: List<Category>? = null,
    @SerializedName("favourite") val favourite: FavouriteInfo? = null
)

data class Category(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String
)

data class FavouriteInfo(
    @SerializedName("id") val id: Int? = null
)
