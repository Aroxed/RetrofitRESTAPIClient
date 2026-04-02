package ua.kpi.spscs.retrofitrestapiclient.ui

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import ua.kpi.spscs.retrofitrestapiclient.MainDispatcherRule
import ua.kpi.spscs.retrofitrestapiclient.data.model.Photo
import ua.kpi.spscs.retrofitrestapiclient.data.repository.PhotoRepository

@OptIn(ExperimentalCoroutinesApi::class)
class PhotoListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `init loads photos into ui state`() = runTest {
        val photos = listOf(
            Photo(
                albumId = 1,
                id = 7,
                title = "Sample photo",
                url = "https://example.com/photo.jpg",
                thumbnailUrl = "https://example.com/thumb.jpg",
            )
        )

        val viewModel = PhotoListViewModel(
            repository = FakePhotoRepository(Result.success(photos))
        )

        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertFalse(uiState.isRefreshing)
        assertEquals(photos, uiState.items)
        assertNull(uiState.errorMessage)
    }

    private class FakePhotoRepository(
        private val result: Result<List<Photo>>,
    ) : PhotoRepository {
        override suspend fun getPhotos(): Result<List<Photo>> = result
    }
}
