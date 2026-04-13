package com.catllery.model

import com.google.gson.annotations.SerializedName

data class FavouriteRequest(
    @SerializedName("image_id") val imageId: String,
    @SerializedName("sub_id") val subId: String? = null
)

data class FavouriteResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("message") val message: String? = null
)
