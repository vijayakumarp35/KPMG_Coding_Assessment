
package com.kpmg.test.data.repository

import com.kpmg.test.data.model.toDomain
import com.kpmg.test.data.remote.CustomerApi
import com.kpmg.test.domain.model.Customer
import com.kpmg.test.domain.repository.CustomerRepository
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

class CustomerRepositoryImpl(
    private val api: CustomerApi
) : CustomerRepository {

    override suspend fun getCustomer(): Result<Customer> {
        return try {
            val users = api.getUsers()

            val customer = users.firstOrNull()
                ?: throw Exception("No customer information found.")

            Result.success(customer.toDomain())

        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: IOException) {
            Result.failure(Exception("Network connection failed. Check your internet connection."))
        } catch (exception: HttpException) {
            Result.failure(Exception("Server error: ${exception.code()}"))
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}
