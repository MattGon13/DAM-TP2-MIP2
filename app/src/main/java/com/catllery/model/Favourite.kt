package com.catllery.model

import com.google.gson.annotations.SerializedName

data class Favourite(
    @SerializedName("id") val id: Int,
    @SerializedName("image_id") val imageId: String,
    @SerializedName("sub_id") val subId: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("image") val image: FavouriteImage? = null
)

data class FavouriteImage(
    @SerializedName("id") val id: String,
    @SerializedName("url") val url: String
)
