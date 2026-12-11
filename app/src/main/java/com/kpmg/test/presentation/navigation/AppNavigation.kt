package com.kpmg.test.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kpmg.test.presentation.login.LoginScreen
import com.kpmg.test.presentation.home.HomeScreen
import com.kpmg.test.presentation.splash.SplashScreen
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kpmg.test.data.remote.ApiClient
import com.kpmg.test.data.repository.CustomerRepositoryImpl
import com.kpmg.test.domain.usecase.GetCustomerUseCase
import com.kpmg.test.presentation.home.HomeViewModel
import com.kpmg.test.presentation.home.HomeViewModelFactory
import com.kpmg.test.presentation.main.MainScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash.route
    ) {

        composable(AppRoute.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(AppRoute.Login.route) {
                        popUpTo(AppRoute.Splash.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(AppRoute.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(AppRoute.Home.route) {
                        popUpTo(AppRoute.Login.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }


        composable(AppRoute.Home.route) {

            val homeViewModel: HomeViewModel = viewModel(
                factory = remember {
                    HomeViewModelFactory(
                        GetCustomerUseCase(
                            CustomerRepositoryImpl(ApiClient.customerApi)
                        )
                    )
                }
            )

            MainScreen(
                viewModel = homeViewModel,
                onLogout = {
                    navController.navigate(AppRoute.Login.route) {
                        popUpTo(AppRoute.Home.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

    }
}