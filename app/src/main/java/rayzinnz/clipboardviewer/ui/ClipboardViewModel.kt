package rayzinnz.clipboardviewer.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import rayzinnz.clipboardviewer.data.ClipboardRepository

data class ClipboardUiState(
    val mimeTypes: List<String> = emptyList(),
    val selectedMimeType: String? = null,
    val content: String? = null,
    val info: String? = null,
    val isEmpty: Boolean = true
)

class ClipboardViewModel(private val repository: ClipboardRepository) : ViewModel() {
    private val _uiState = mutableStateOf(ClipboardUiState())
    val uiState: State<ClipboardUiState> = _uiState

    init {
        refresh()
    }

    fun refresh() {
        val mimeTypes = repository.getMimeTypes()
        val isEmpty = mimeTypes.isEmpty()
        val firstMimeType = if (isEmpty) null else mimeTypes[0]
        
        _uiState.value = ClipboardUiState(
            mimeTypes = mimeTypes,
            selectedMimeType = firstMimeType,
            content = firstMimeType?.let { repository.getContentForMimeType(it) },
            info = firstMimeType?.let { repository.getInfoForMimeType(it) },
            isEmpty = isEmpty
        )
    }

    fun onMimeTypeSelected(mimeType: String) {
        _uiState.value = _uiState.value.copy(
            selectedMimeType = mimeType,
            content = repository.getContentForMimeType(mimeType),
            info = repository.getInfoForMimeType(mimeType)
        )
    }
}
