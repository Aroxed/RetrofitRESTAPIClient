package ua.kpi.spscs.retrofitrestapiclient.data.network

import com.google.gson.annotations.SerializedName
import ua.kpi.spscs.retrofitrestapiclient.data.model.Photo

data class PhotoDto(
    @SerializedName("albumId") val albumId: Int,
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("url") val url: String,
    @SerializedName("thumbnailUrl") val thumbnailUrl: String,
) {
    fun toPhoto(): Photo = Photo(
        albumId = albumId,
        id = id,
        title = title,
        url = url,
        thumbnailUrl = thumbnailUrl,
    )
}
