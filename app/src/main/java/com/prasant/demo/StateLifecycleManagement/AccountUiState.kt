package com.prasant.demo.StateLifecycleManagement

data class AccountUiState(
    val isLoading: Boolean = false,
    val accountName: String = "",
    val balance: Double = 0.0,
    val error: String? = null
)
