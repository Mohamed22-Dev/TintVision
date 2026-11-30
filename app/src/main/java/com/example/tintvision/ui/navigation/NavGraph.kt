package com.example.tintvision.ui.navigation

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tintvision.ui.screens.HomeScreen
import com.example.tintvision.ui.screens.OnboardingScreen
import com.example.tintvision.ui.screens.SplashScreen

@Composable
private fun Placeholder(name: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(name)
    }
}

@Composable
fun NavGraph() {
    val nav = rememberNavController()
    val context = LocalContext.current

    // قراءة وحفظ حالة شاشة الترحيب في SharedPreferences
    val prefs = remember(context) {
        context.getSharedPreferences("tintvision_prefs", Context.MODE_PRIVATE)
    }
    val isOnboardingCompleted = remember(prefs) {
        prefs.getBoolean("onboarding_completed", false)
    }

    NavHost(navController = nav, startDestination = Routes.SPLASH) {

        composable(Routes.SPLASH) {
            SplashScreen(onFinished = {
                val nextRoute = if (isOnboardingCompleted) Routes.HOME else Routes.ONBOARDING
                nav.navigate(nextRoute) {
                    popUpTo(Routes.SPLASH) { inclusive = true }
                }
            })
        }

        composable(Routes.ONBOARDING) {
            OnboardingScreen(onFinished = {
                prefs.edit().putBoolean("onboarding_completed", true).apply()
                nav.navigate(Routes.HOME) {
                    popUpTo(Routes.ONBOARDING) { inclusive = true }
                }
            })
        }

        composable(Routes.HOME) {
            HomeScreen(
                onStartAnalysis = { nav.navigate(Routes.CAPTURE) },
                onUploadGallery = { nav.navigate(Routes.CAPTURE) },
                onNavigateToHistory = { nav.navigate(Routes.HISTORY) },
                onNavigateToSettings = { nav.navigate(Routes.SETTINGS) }
            )
        }

        composable(Routes.CAPTURE) { Placeholder("Capture") }
        composable(Routes.PREVIEW) { Placeholder("Preview") }
        composable(Routes.ANALYZING) { Placeholder("Analyzing") }
        composable(Routes.RESULT) { Placeholder("Result") }
        composable(Routes.HISTORY) { Placeholder("History") }
        composable(Routes.SETTINGS) { Placeholder("Settings") }
    }
}