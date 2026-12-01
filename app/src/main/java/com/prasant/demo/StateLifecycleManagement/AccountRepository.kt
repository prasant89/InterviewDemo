package com.prasant.demo.StateLifecycleManagement

interface AccountRepository {
    suspend fun getAccount(): Account
}