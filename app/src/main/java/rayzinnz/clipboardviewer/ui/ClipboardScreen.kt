package rayzinnz.clipboardviewer.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClipboardScreen(viewModel: ClipboardViewModel) {
    val state = viewModel.uiState.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Clipboard Viewer") },
                actions = {
                    Button(onClick = { viewModel.refresh() }) {
                        Text("Refresh")
                    }
                }
            )
        }
    ) { padding ->
        if (state.isEmpty) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Clipboard is empty", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                MimeTypeTabs(
                    mimeTypes = state.mimeTypes,
                    selectedMimeType = state.selectedMimeType,
                    onMimeTypeSelected = { viewModel.onMimeTypeSelected(it) }
                )

                HorizontalDivider()

                ContentPreview(
                    mimeType = state.selectedMimeType,
                    content = state.content,
                    info = state.info
                )
            }
        }
    }
}

@Composable
fun MimeTypeTabs(
    mimeTypes: List<String>,
    selectedMimeType: String?,
    onMimeTypeSelected: (String) -> Unit
) {
    ScrollableTabRow(
        selectedTabIndex = selectedMimeType?.let { mimeTypes.indexOf(it) }?.takeIf { it >= 0 } ?: 0,
        edgePadding = 16.dp,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.primary
    ) {
        mimeTypes.forEach { mimeType ->
            Tab(
                selected = selectedMimeType == mimeType,
                onClick = { onMimeTypeSelected(mimeType) },
                text = {
                    Text(
                        text = mimeType,
                        maxLines = 1
                    )
                }
            )
        }
    }
}

@Composable
fun ContentPreview(
    mimeType: String?,
    content: String?,
    info: String?
) {
    SelectionContainer {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            if (content != null) {
                item {
                    Text(
                        text = "Content:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = content,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            item {
                Text(
                    text = "Info:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = info ?: "No info available",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
