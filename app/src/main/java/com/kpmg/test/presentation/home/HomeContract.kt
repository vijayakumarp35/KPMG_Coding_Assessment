package com.kpmg.test.presentation.home

import com.kpmg.test.domain.model.BankAccount
import com.kpmg.test.domain.model.Customer

sealed interface HomeIntent {
    data object LoadCustomer : HomeIntent
    data object Retry : HomeIntent
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val customer: Customer? = null,
    val accounts: List<BankAccount> = emptyList(),
    val error: String? = null
)