package com.prasant.interviewdemo.feature.transactions

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.prasant.interviewdemo.core.model.Transaction
import com.prasant.interviewdemo.core.model.TransactionType
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TransactionsViewModel @Inject constructor() : ViewModel() {
    val transactions = listOf(
        Transaction("1", "Grocery Store", 45.50, "2025-02-20", TransactionType.DEBIT),
        Transaction("2", "Salary Deposit", 3500.00, "2025-02-19", TransactionType.CREDIT),
        Transaction("3", "Electric Bill", 85.20, "2025-02-18", TransactionType.DEBIT)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionsScreen(
    onBack: () -> Unit,
    viewModel: TransactionsViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Transaction History") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Back") }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.transactions) { tx ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = tx.title, style = MaterialTheme.typography.bodyLarge)
                            Text(text = tx.date, style = MaterialTheme.typography.bodySmall)
                        }
                        Text(
                            text = "${if (tx.type == TransactionType.CREDIT) "+" else "-"}$${tx.amount}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = if (tx.type == TransactionType.CREDIT) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}
