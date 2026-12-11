
package com.kpmg.test.presentation.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*

import com.kpmg.test.presentation.home.HomeScreen
import com.kpmg.test.presentation.home.HomeViewModel

private sealed class BottomTab(
    val route: String,
    val title: String,
    val symbol: String
) {
    data object Home : BottomTab("home_tab", "Home", "⌂")
    data object Payments : BottomTab("payments", "Payments", "⇄")
    data object Cards : BottomTab("cards", "Cards", "▣")
    data object Profile : BottomTab("profile", "Profile", "●")
}

@Composable
fun MainScreen(
    viewModel: HomeViewModel,
    onLogout: () -> Unit
) {
    val navController = rememberNavController()

    val tabs = listOf(
        BottomTab.Home,
        BottomTab.Payments,
        BottomTab.Cards,
        BottomTab.Profile
    )

    val navBackStackEntry by
        navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->

                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Text(tab.symbol)
                        },
                        label = {
                            Text(tab.title)
                        }
                    )
                }
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = BottomTab.Home.route,
            modifier = Modifier.padding(padding)
        ) {

            composable(BottomTab.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onLogout = onLogout
                )
            }

            composable(BottomTab.Payments.route) {
                PaymentsScreen()
            }

            composable(BottomTab.Cards.route) {
                CardsScreen()
            }

            composable(BottomTab.Profile.route) {
                ProfileScreen(viewModel)
            }
        }
    }
}

@Composable
private fun PaymentsScreen() {
    PlaceholderScreen(
        title = "Payments",
        message = "Payments feature is coming soon."
    )
}

@Composable
private fun CardsScreen() {
    PlaceholderScreen(
        title = "Cards",
        message = "Your cards will appear here."
    )
}

@Composable
private fun PlaceholderScreen(
    title: String,
    message: String
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Column(
            horizontalAlignment =
                androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(message)
        }
    }
}

@Composable
private fun ProfileScreen(viewModel: HomeViewModel) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "My Profile",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (state.customer != null) {
            Text("Name: ${state.customer!!.name}")
            Text("Username: ${state.customer!!.username}")
            Text("Email: ${state.customer!!.email}")
        } else if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Text("Customer information unavailable.")
        }
    }
}
