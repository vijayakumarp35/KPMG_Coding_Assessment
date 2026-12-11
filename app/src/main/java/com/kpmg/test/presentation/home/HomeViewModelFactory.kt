package com.kpmg.test.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.kpmg.test.domain.usecase.GetCustomerUseCase

class HomeViewModelFactory(
    private val getCustomerUseCase: GetCustomerUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(getCustomerUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}