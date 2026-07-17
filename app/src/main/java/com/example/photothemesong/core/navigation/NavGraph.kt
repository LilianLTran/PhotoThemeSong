package com.example.photothemesong.core.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.photothemesong.feature_capture.ui.CaptureScreen
import com.example.photothemesong.feature_results.ui.ResultsScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destinations.CAPTURE
    ) {
        composable(Destinations.CAPTURE) {
            CaptureScreen(
                onPhotoReady = { photoUriString ->
                    val encoded = Uri.encode(photoUriString)
                    navController.navigate("${Destinations.RESULTS}?photoUri=$encoded")
                }
            )
        }

        composable(
            route = "${Destinations.RESULTS}?photoUri={photoUri}",
            arguments = listOf(navArgument("photoUri") {
                type = NavType.StringType
                defaultValue = ""
            })
        ) { backStackEntry ->
            val photoUri = backStackEntry.arguments?.getString("photoUri").orEmpty()
            ResultsScreen(
                photoUriString = photoUri,
                onBack = { navController.popBackStack() }
            )
        }
    }
}