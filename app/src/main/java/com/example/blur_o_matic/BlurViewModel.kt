package com.example.blur_o_matic


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.work.WorkInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class BlurUiState(
    val blurLevel: Int = 1,
    val outputUri: String? = null,
    val isWorking: Boolean = false
)

class BlurViewModel(private val repository: BlurRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(BlurUiState())
    val uiState: StateFlow<BlurUiState> = _uiState

    init {
        observeWork()
    }

    private fun observeWork() {
        viewModelScope.launch {
            repository.outputWorkInfo.collect { workInfo ->
                _uiState.value = _uiState.value.copy(
                    isWorking = workInfo?.state == WorkInfo.State.RUNNING,
                    outputUri = if (workInfo?.state == WorkInfo.State.SUCCEEDED) {
                        workInfo.outputData.getString("KEY_IMAGE_URI")
                    } else null
                )
            }
        }
    }

    fun setBlurLevel(level: Int) {
        _uiState.value = _uiState.value.copy(blurLevel = level)
    }

    fun startBlur() {
        repository.applyBlur(_uiState.value.blurLevel)
    }

    fun cancelWork() {
        repository.cancelWork()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as BlurApp)
                BlurViewModel(app.repository)
            }
        }
    }
}