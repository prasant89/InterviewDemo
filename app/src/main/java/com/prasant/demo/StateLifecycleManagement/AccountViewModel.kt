package com.prasant.demo.StateLifecycleManagement

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class AccountViewModel(val accountRepository: AccountRepository) : ViewModel() {
    private val _uiStae = MutableStateFlow(AccountUiState())
    var uiStete: StateFlow<AccountUiState> = _uiStae.asStateFlow()

    fun loadAccount() {
        viewModelScope.launch {
            _uiStae.value = AccountUiState(isLoading = true, error = null)
            try {
                var account = accountRepository.getAccount()
                _uiStae.value = AccountUiState(
                    isLoading = false,
                    accountName = account.accountName,
                    balance = account.balance
                )
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                _uiStae.value = AccountUiState(error = e.message, isLoading = false)
            }
        }
    }
}