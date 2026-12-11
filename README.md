# My Bank – Android Coding Assessment

## Overview
A sample banking application developed using Kotlin and Jetpack Compose, demonstrating MVI, Clean Architecture, API integration and bottom navigation.

## Tech Stack
- Kotlin
- Jetpack Compose & Material 3
- MVI + Clean Architecture
- Retrofit + Gson
- Kotlin Coroutines & StateFlow
- Navigation Compose
- Android ViewModel
- JUnit & Coroutines Test

## Features

### 1. Splash Screen
- My Bank branding and splash navigation.

### 2. Login
- Username/password validation.
- Mock authentication.
- Forgot Password informational message.

**Test Credentials**
- Username: `testuser`
- Password: `Password123`

### 3. Account Summary
- Fetches customer information using JSONPlaceholder API.
- Displays customer name, username and email.
- Shows three locally mocked banking accounts:

| Account | Number | Balance |
|---|---|---:|
| Current | **** 1234 | £5,250.00 |
| Savings | **** 5678 | £12,750.00 |
| Credit Card | **** 9012 | £1,200.00 |

- Loading, error and retry handling.

**API:** `GET https://jsonplaceholder.typicode.com/users`

### 4. Bottom Navigation
- **Home:** Account summary.
- **Payments:** Placeholder screen.
- **Cards:** Placeholder screen.
- **Profile:** Customer information.

Supports tab selection, state restoration and shared ViewModel to avoid unnecessary API requests.

### 5. Unit Tests
Two HomeViewModel test cases:
- **Success:** Verifies customer details and bank accounts are loaded successfully.
- **Failure:** Verifies error state when customer loading fails.

Run tests using `HomeViewModelTest` in Android Studio.

## Architecture

```text
Presentation → Domain → Data
     UI          UseCase    Repository
     ViewModel              Retrofit API
```

- **Presentation:** Compose screens, MVI intents and StateFlow.
- **Domain:** Models, repository contracts and use cases.
- **Data:** Retrofit API, DTO mapping and repository implementation.

## Setup
1. Clone the repository.
2. Open in Android Studio.
3. Sync Gradle.
4. Run on an emulator or Android device.

**Permission:** Internet access is required for customer API integration.

## Notes
- Authentication is mocked.
- Customer details are fetched from JSONPlaceholder.
- Banking accounts are locally mocked.
- Payments and Cards are placeholder screens.
- No real banking transactions are performed.