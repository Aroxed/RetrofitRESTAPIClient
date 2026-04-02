package ua.kpi.spscs.retrofitrestapiclient

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import ua.kpi.spscs.retrofitrestapiclient.data.network.NetworkModule
import ua.kpi.spscs.retrofitrestapiclient.data.repository.NetworkPhotoRepository
import ua.kpi.spscs.retrofitrestapiclient.databinding.ActivityMainBinding
import ua.kpi.spscs.retrofitrestapiclient.ui.PhotoAdapter
import ua.kpi.spscs.retrofitrestapiclient.ui.PhotoListUiState
import ua.kpi.spscs.retrofitrestapiclient.ui.PhotoListViewModel
import ua.kpi.spscs.retrofitrestapiclient.ui.PhotoListViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val photoAdapter = PhotoAdapter()

    private val viewModel: PhotoListViewModel by viewModels {
        PhotoListViewModelFactory(
            repository = NetworkPhotoRepository(NetworkModule.photoApiService)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBar)
        setupList()
        setupInteractions()
        observeUiState()
    }

    private fun setupList() {
        binding.photoList.apply {
            adapter = photoAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
            setHasFixedSize(true)
        }
    }

    private fun setupInteractions() {
        binding.swipeRefresh.setOnRefreshListener(viewModel::refresh)
        binding.retryButton.setOnClickListener { viewModel.refresh() }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect(::render)
            }
        }
    }

    private fun render(state: PhotoListUiState) {
        binding.loadingIndicator.isVisible = state.isLoading
        binding.swipeRefresh.isRefreshing = state.isRefreshing
        binding.photoList.isVisible = state.items.isNotEmpty()
        binding.errorState.isVisible = state.items.isEmpty() && state.errorMessage != null
        photoAdapter.submitList(state.items)

        binding.errorMessage.text = state.errorMessage ?: getString(R.string.error_message)
    }
}
