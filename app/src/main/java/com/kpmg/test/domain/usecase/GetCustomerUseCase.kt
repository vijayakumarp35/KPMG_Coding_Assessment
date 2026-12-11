package com.kpmg.test.domain.usecase

import com.kpmg.test.domain.model.Customer
import com.kpmg.test.domain.repository.CustomerRepository

class GetCustomerUseCase(
    private val repository: CustomerRepository
) {
    suspend operator fun invoke(): Result<Customer> {
        return repository.getCustomer()
    }
}