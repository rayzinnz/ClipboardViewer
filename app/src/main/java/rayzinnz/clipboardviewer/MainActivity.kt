package rayzinnz.clipboardviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import rayzinnz.clipboardviewer.data.ClipboardRepository
import rayzinnz.clipboardviewer.ui.ClipboardScreen
import rayzinnz.clipboardviewer.ui.ClipboardViewModel
import rayzinnz.clipboardviewer.ui.theme.ClipboardViewerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val repository = ClipboardRepository(this)
        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ClipboardViewModel(repository) as T
            }
        }

        setContent {
            ClipboardViewerTheme {
                val viewModel: ClipboardViewModel = viewModel(factory = factory)
                ClipboardScreen(viewModel = viewModel)
            }
        }
    }
}

