package com.samsung.uni6_1.presentation.detail

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoDetailScreen(
    viewModel: PhotoDetailViewModel,
    author: String,
    width: Int,
    height: Int,
    downloadUrl: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val downloadState by viewModel.downloadState.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/jpeg")
    ) { uri: Uri? ->
        uri?.let {
            viewModel.downloadPhoto(downloadUrl, it.toString())
        }
    }

    LaunchedEffect(downloadState) {
        when (downloadState) {
            is DownloadUiState.Success -> {
                Toast.makeText(context, "Фото сохранено", Toast.LENGTH_SHORT).show()
                viewModel.resetDownloadState()
            }
            is DownloadUiState.Error -> {
                Toast.makeText(
                    context,
                    "Ошибка: ${(downloadState as DownloadUiState.Error).message}",
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.resetDownloadState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Фото") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            AsyncImage(
                model = downloadUrl,
                contentDescription = author,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Автор: $author")
            Text(text = "Размер: ${width}x${height}")
            Text(text = "Ссылка: $downloadUrl")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    launcher.launch("photo_${author.replace(" ", "_")}.jpg")
                },
                enabled = downloadState != DownloadUiState.Downloading,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (downloadState == DownloadUiState.Downloading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Скачать фото")
                }
            }
        }
    }
}
