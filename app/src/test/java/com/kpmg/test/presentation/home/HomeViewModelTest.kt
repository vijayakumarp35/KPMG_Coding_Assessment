package com.kpmg.test.presentation.home

import com.kpmg.test.domain.model.Customer
import com.kpmg.test.domain.repository.CustomerRepository
import com.kpmg.test.domain.usecase.GetCustomerUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `load customer success updates UI state`() = runTest {
        val customer = Customer(
            id = 1,
            name = "Leanne Graham",
            username = "Bret",
            email = "Sincere@april.biz"
        )

        val repository = FakeCustomerRepository(Result.success(customer))
        val useCase = GetCustomerUseCase(repository)

        viewModel = HomeViewModel(useCase)

        viewModel.onIntent(HomeIntent.LoadCustomer)
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertEquals(customer, state.customer)
        assertEquals(3, state.accounts.size)
        assertNull(state.error)
    }

    @Test
    fun `load customer failure updates error state`() = runTest {
        val repository = FakeCustomerRepository(
            Result.failure(Exception("Network error"))
        )
        val useCase = GetCustomerUseCase(repository)

        viewModel = HomeViewModel(useCase)

        viewModel.onIntent(HomeIntent.LoadCustomer)
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.customer)
        assertNotNull(state.error)
    }

    private class FakeCustomerRepository(
        private val result: Result<Customer>
    ) : CustomerRepository {

        override suspend fun getCustomer(): Result<Customer> {
            return result
        }
    }
}