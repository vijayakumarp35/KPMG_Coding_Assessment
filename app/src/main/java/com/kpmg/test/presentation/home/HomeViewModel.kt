
package com.kpmg.test.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kpmg.test.domain.model.BankAccount
import com.kpmg.test.domain.usecase.GetCustomerUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getCustomerUseCase: GetCustomerUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val mockAccounts = listOf(
        BankAccount("Current Account", "**** 1234", "£5,250.00"),
        BankAccount("Savings Account", "**** 5678", "£12,750.00"),
        BankAccount("Credit Card", "**** 9012", "£1,200.00")
    )

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.LoadCustomer -> {
                if (!_uiState.value.isLoading &&
                    _uiState.value.customer == null
                ) {
                    loadCustomer()
                }
            }

            HomeIntent.Retry -> {
                if (!_uiState.value.isLoading) {
                    loadCustomer()
                }
            }
        }
    }

    private fun loadCustomer() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val result = getCustomerUseCase()

                result.fold(
                    onSuccess = { customer ->
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                customer = customer,
                                accounts = mockAccounts,
                                error = null
                            )
                        }
                    },
                    onFailure = { exception ->
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = "API Error: ${exception.message}"
                            )
                        }
                    }
                )
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Unexpected error: ${exception.message}"
                    )
                }
            }
        }
    }
}
