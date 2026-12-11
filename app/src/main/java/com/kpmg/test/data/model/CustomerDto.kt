package com.kpmg.test.data.model

import com.kpmg.test.domain.model.Customer

data class CustomerDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
)

fun CustomerDto.toDomain(): Customer {
    return Customer(
        id = id,
        name = name,
        username = username,
        email = email
    )
}