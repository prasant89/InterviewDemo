package com.prasant.interviewdemo.core.model

data class Account(
    val id: String,
    val accountNumber: String,
    val accountType: String, // e.g. "Checking", "Savings"
    val balance: Double,
    val currency: String = "$"
)

data class Transaction(
    val id: String,
    val title: String,
    val amount: Double,
    val date: String,
    val type: TransactionType
)

enum class TransactionType {
    CREDIT, DEBIT
}
