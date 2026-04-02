package ua.kpi.spscs.retrofitrestapiclient.ui

import ua.kpi.spscs.retrofitrestapiclient.data.model.Photo

data class PhotoListUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val items: List<Photo> = emptyList(),
    val errorMessage: String? = null,
)
