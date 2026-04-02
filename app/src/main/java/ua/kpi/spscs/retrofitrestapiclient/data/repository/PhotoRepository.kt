package ua.kpi.spscs.retrofitrestapiclient.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ua.kpi.spscs.retrofitrestapiclient.data.model.Photo
import ua.kpi.spscs.retrofitrestapiclient.data.network.PhotoApiService
import ua.kpi.spscs.retrofitrestapiclient.data.network.PhotoDto

interface PhotoRepository {
    suspend fun getPhotos(): Result<List<Photo>>
}

class NetworkPhotoRepository(
    private val photoApiService: PhotoApiService,
) : PhotoRepository {

    override suspend fun getPhotos(): Result<List<Photo>> = withContext(Dispatchers.IO) {
        runCatching {
            photoApiService.getPhotos().map(PhotoDto::toPhoto)
        }
    }
}
