package com.kpmg.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.kpmg.test.presentation.navigation.AppNavigation
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        installSplashScreen()

        super.onCreate(savedInstanceState)

        android.util.Log.d("API_TEST", "MainActivity started")
        testApi()

        setContent {
            AppNavigation()
        }
    }
}

private fun testApi() {
    kotlinx.coroutines.CoroutineScope(
        kotlinx.coroutines.Dispatchers.IO
    ).launch {
        try {
            val users = com.kpmg.test.data.remote.ApiClient.customerApi.getUsers()

            android.util.Log.d(
                "API_TEST",
                "SUCCESS: ${users.firstOrNull()}"
            )
        } catch (e: Exception) {
            android.util.Log.e(
                "API_TEST",
                "FAILED: ${e.message}",
                e
            )
        }
    }
}
