//package com.kpmg.test
//
//import androidx.compose.animation.AnimatedContent
//import androidx.compose.animation.fadeIn
//import androidx.compose.animation.fadeOut
//import androidx.compose.animation.slideInVertically
//import androidx.compose.animation.slideOutVertically
//import androidx.compose.animation.togetherWith
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//
//private val Navy = Color(0xFF071D3A)
//private val Blue = Color(0xFF1769D2)
//
//private const val MOCK_USERNAME = "testuser"
//private const val MOCK_PASSWORD = "Password123"
//
//private enum class AppScreen {
//    SPLASH, LOGIN, HOME
//}
//
//@Composable
//fun MyBankApp() {
//
//    var currentScreen by remember {
//        mutableStateOf(AppScreen.SPLASH)
//    }
//
//    LaunchedEffect(Unit) {
//        delay(1000)
//        currentScreen = AppScreen.LOGIN
//    }
//
//    AnimatedContent(
//        targetState = currentScreen,
//        transitionSpec = {
//            (
//                    fadeIn() + slideInVertically { it / 12 }
//                    ) togetherWith (
//                    fadeOut() + slideOutVertically { -it / 12 }
//                    )
//        },
//        label = "ScreenTransition"
//    ) { screen ->
//
//        when (screen) {
//
//            AppScreen.SPLASH -> {
//                SplashScreen()
//            }
//
//            AppScreen.LOGIN -> {
//                LoginScreen(
//                    onLoginSuccess = {
//                        currentScreen = AppScreen.HOME
//                    }
//                )
//            }
//
//            AppScreen.HOME -> {
//                HomeScreen(
//                    onLogout = {
//                        currentScreen = AppScreen.LOGIN
//                    }
//                )
//            }
//        }
//    }
//}
//
//// ---------------- SPLASH SCREEN ----------------
//
//@Composable
//fun SplashScreen() {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Navy),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Surface(
//            modifier = Modifier.size(88.dp),
//            shape = RoundedCornerShape(24.dp),
//            color = Color.White
//        ) {
//            Box(contentAlignment = Alignment.Center) {
//                Text(
//                    text = "M",
//                    fontSize = 48.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Blue
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Text(
//            text = "My Bank",
//            fontSize = 30.sp,
//            fontWeight = FontWeight.Bold,
//            color = Color.White
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        Text(
//            text = "Banking made simpler.",
//            fontSize = 14.sp,
//            color = Color.LightGray
//        )
//
//        Spacer(modifier = Modifier.height(80.dp))
//
//        Text(
//            text = "SECURE • SIMPLE • SMART",
//            fontSize = 11.sp,
//            color = Color.LightGray
//        )
//    }
//}
//
//// ---------------- LOGIN SCREEN ----------------
//
//@Composable
//fun LoginScreen(
//    onLoginSuccess: () -> Unit
//) {
//
//    var username by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//
//    var usernameError by remember { mutableStateOf<String?>(null) }
//    var passwordError by remember { mutableStateOf<String?>(null) }
//    var loginError by remember { mutableStateOf<String?>(null) }
//
//    // Snackbar state
//    val snackbarHostState = remember {
//        SnackbarHostState()
//    }
//
//    val scope = rememberCoroutineScope()
//
//    Scaffold(
//        snackbarHost = {
//            SnackbarHost(hostState = snackbarHostState)
//        },
//        containerColor = Color.White
//    ) { paddingValues ->
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color.White)
//                .padding(paddingValues)
//                .padding(24.dp),
//            verticalArrangement = Arrangement.Center
//        ) {
//
//            Text(
//                text = "My Bank",
//                fontSize = 18.sp,
//                fontWeight = FontWeight.Bold,
//                color = Blue
//            )
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            Text(
//                text = "Welcome Back!",
//                fontSize = 30.sp,
//                fontWeight = FontWeight.Bold,
//                color = Navy
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Text(
//                text = "Login to your My Bank account",
//                color = Color.Gray,
//                fontSize = 15.sp
//            )
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            // Username
//
//            OutlinedTextField(
//                value = username,
//                onValueChange = {
//                    username = it
//                    usernameError = null
//                    loginError = null
//                },
//                modifier = Modifier.fillMaxWidth(),
//                label = { Text("Username") },
//                singleLine = true,
//                isError = usernameError != null,
//                keyboardOptions = KeyboardOptions(
//                    keyboardType = KeyboardType.Text
//                )
//            )
//
//            if (usernameError != null) {
//                Text(
//                    text = usernameError!!,
//                    color = MaterialTheme.colorScheme.error,
//                    fontSize = 12.sp
//                )
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Password
//
//            OutlinedTextField(
//                value = password,
//                onValueChange = {
//                    password = it
//                    passwordError = null
//                    loginError = null
//                },
//                modifier = Modifier.fillMaxWidth(),
//                label = { Text("Password") },
//                singleLine = true,
//                isError = passwordError != null,
//                visualTransformation = PasswordVisualTransformation(),
//                keyboardOptions = KeyboardOptions(
//                    keyboardType = KeyboardType.Password
//                )
//            )
//
//            if (passwordError != null) {
//                Text(
//                    text = passwordError!!,
//                    color = MaterialTheme.colorScheme.error,
//                    fontSize = 12.sp
//                )
//            }
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            // Authentication error
//
//            if (loginError != null) {
//                Text(
//                    text = loginError!!,
//                    color = MaterialTheme.colorScheme.error,
//                    fontSize = 13.sp
//                )
//
//                Spacer(modifier = Modifier.height(12.dp))
//            }
//
//            // Login button
//
//            Button(
//                onClick = {
//
//                    usernameError = null
//                    passwordError = null
//                    loginError = null
//
//                    when {
//                        username.isBlank() -> {
//                            usernameError = "Username is required"
//                        }
//
//                        password.isBlank() -> {
//                            passwordError = "Password is required"
//                        }
//
//                        username == MOCK_USERNAME &&
//                                password == MOCK_PASSWORD -> {
//                            onLoginSuccess()
//                        }
//
//                        else -> {
//                            loginError = "Invalid username or password"
//                        }
//                    }
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(54.dp),
//                shape = RoundedCornerShape(12.dp),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Blue
//                )
//            ) {
//                Text(
//                    text = "Login",
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.SemiBold
//                )
//            }
//
//            Spacer(modifier = Modifier.height(20.dp))
//
//            // Forgot Password
//
//            Text(
//                text = "Forgot Password?",
//                modifier = Modifier
//                    .align(Alignment.CenterHorizontally)
//                    .clickable {
//                        scope.launch {
//                            snackbarHostState.showSnackbar(
//                                message = "Forgot Password feature is in progress"
//                            )
//                        }
//                    },
//                color = Blue,
//                fontSize = 14.sp,
//                fontWeight = FontWeight.Medium
//            )
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            HorizontalDivider()
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Text(
//                text = "Demo Credentials",
//                modifier = Modifier.align(Alignment.CenterHorizontally),
//                fontWeight = FontWeight.Bold,
//                color = Navy
//            )
//
//            Text(
//                text = "Username: testuser",
//                modifier = Modifier.align(Alignment.CenterHorizontally),
//                color = Color.Gray,
//                fontSize = 13.sp
//            )
//
//            Text(
//                text = "Password: Password123",
//                modifier = Modifier.align(Alignment.CenterHorizontally),
//                color = Color.Gray,
//                fontSize = 13.sp
//            )
//        }
//    }
//}
//
//// ---------------- HOME SCREEN ----------------
//
//@Composable
//fun HomeScreen(
//    onLogout: () -> Unit
//) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFFF5F7FA))
//            .padding(24.dp)
//    ) {
//
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//
//            Text(
//                text = "My Bank",
//                fontSize = 24.sp,
//                fontWeight = FontWeight.Bold,
//                color = Navy
//            )
//
//            TextButton(onClick = onLogout) {
//                Text(
//                    text = "Logout",
//                    color = Blue
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(32.dp))
//
//        Text(
//            text = "Hello, $MOCK_USERNAME!",
//            fontSize = 26.sp,
//            fontWeight = FontWeight.Bold,
//            color = Navy
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        Text(
//            text = "Welcome to your banking dashboard.",
//            fontSize = 14.sp,
//            color = Color.Gray
//        )
//
//        Spacer(modifier = Modifier.height(32.dp))
//
//        Card(
//            modifier = Modifier.fillMaxWidth(),
//            colors = CardDefaults.cardColors(
//                containerColor = Navy
//            ),
//            shape = RoundedCornerShape(20.dp)
//        ) {
//
//            Column(
//                modifier = Modifier.padding(24.dp)
//            ) {
//
//                Text(
//                    text = "Available Balance",
//                    color = Color.LightGray,
//                    fontSize = 14.sp
//                )
//
//                Spacer(modifier = Modifier.height(12.dp))
//
//                Text(
//                    text = "₹ 00,000.00",
//                    color = Color.White,
//                    fontSize = 30.sp,
//                    fontWeight = FontWeight.Bold
//                )
//
//                Spacer(modifier = Modifier.height(8.dp))
//
//                Text(
//                    text = "Demo account",
//                    color = Color.LightGray,
//                    fontSize = 12.sp
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(
//            text = "Quick Services",
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
//            color = Navy
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Card(
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(16.dp)
//        ) {
//            Column(
//                modifier = Modifier.padding(20.dp)
//            ) {
//                Text("Transfer Money", fontWeight = FontWeight.SemiBold)
//                Text(
//                    "Send money securely",
//                    color = Color.Gray,
//                    fontSize = 13.sp
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Card(
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(16.dp)
//        ) {
//            Column(
//                modifier = Modifier.padding(20.dp)
//            ) {
//                Text("Transaction History", fontWeight = FontWeight.SemiBold)
//                Text(
//                    "View your recent transactions",
//                    color = Color.Gray,
//                    fontSize = 13.sp
//                )
//            }
//        }
//    }
//}