package com.prasant.interviewdemo.feature.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.prasant.interviewdemo.core.model.Account
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {
    var account by mutableStateOf(Account("1", "ACC-987654", "Checking Account", 12450.75))
        private set
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateTransfer: () -> Unit,
    onNavigateTransactions: () -> Unit,
    onNavigateProfile: () -> Unit,
    onNavigateProducts: () -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Welcome, Valued Customer") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(text = viewModel.account.accountType, style = MaterialTheme.typography.titleMedium)
                    Text(text = viewModel.account.accountNumber, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${viewModel.account.currency} ${viewModel.account.balance}",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = onNavigateTransfer, modifier = Modifier.weight(1f)) {
                    Text("Transfer")
                }
                Button(onClick = onNavigateTransactions, modifier = Modifier.weight(1f)) {
                    Text("History")
                }
            }
            Button(onClick = onNavigateProfile, modifier = Modifier.fillMaxWidth()) {
                Text("Profile & Settings")
            }
            Button(onClick = onNavigateProducts, modifier = Modifier.fillMaxWidth()) {
                Text("View Products")
            }
        }
    }
}
