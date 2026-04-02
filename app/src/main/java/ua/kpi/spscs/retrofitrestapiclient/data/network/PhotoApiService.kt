package ua.kpi.spscs.retrofitrestapiclient.data.network

import retrofit2.http.GET

interface PhotoApiService {
    @GET("photos")
    suspend fun getPhotos(): List<PhotoDto>
}
