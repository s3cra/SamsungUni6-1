package com.samsung.uni6_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.samsung.uni6_1.presentation.AppViewModelFactory
import com.samsung.uni6_1.presentation.detail.PhotoDetailScreen
import com.samsung.uni6_1.presentation.detail.PhotoDetailViewModel
import com.samsung.uni6_1.presentation.list.PhotoListScreen
import com.samsung.uni6_1.presentation.list.PhotoListViewModel
import com.samsung.uni6_1.ui.theme.Uni61Theme
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Uni61Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val appContainer = (application as Uni61Application).container
                    val viewModelFactory = AppViewModelFactory(appContainer.photoRepository)
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "list") {
                        composable("list") {
                            val viewModel: PhotoListViewModel = viewModel(factory = viewModelFactory)
                            PhotoListScreen(
                                viewModel = viewModel,
                                onPhotoClick = { photo ->
                                    val encodedUrl = URLEncoder.encode(photo.downloadUrl, StandardCharsets.UTF_8.toString())
                                    navController.navigate("detail/${photo.author}/${photo.width}/${photo.height}/$encodedUrl")
                                }
                            )
                        }
                        composable(
                            route = "detail/{author}/{width}/{height}/{url}",
                            arguments = listOf(
                                navArgument("author") { type = NavType.StringType },
                                navArgument("width") { type = NavType.IntType },
                                navArgument("height") { type = NavType.IntType },
                                navArgument("url") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val author = backStackEntry.arguments?.getString("author") ?: ""
                            val width = backStackEntry.arguments?.getInt("width") ?: 0
                            val height = backStackEntry.arguments?.getInt("height") ?: 0
                            val encodedUrl = backStackEntry.arguments?.getString("url") ?: ""
                            val url = URLDecoder.decode(encodedUrl, StandardCharsets.UTF_8.toString())

                            val viewModel: PhotoDetailViewModel = viewModel(factory = viewModelFactory)
                            PhotoDetailScreen(
                                viewModel = viewModel,
                                author = author,
                                width = width,
                                height = height,
                                downloadUrl = url,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}