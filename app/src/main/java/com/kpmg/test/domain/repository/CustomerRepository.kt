package com.kpmg.test.domain.repository

import com.kpmg.test.domain.model.Customer

interface CustomerRepository {
    suspend fun getCustomer(): Result<Customer>
}