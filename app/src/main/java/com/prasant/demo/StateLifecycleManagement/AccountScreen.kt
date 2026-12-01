package com.prasant.demo.StateLifecycleManagement


import android.R.attr.text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AccountScreen(viewModel: AccountViewModel = viewModel()) {
    val state: AccountUiState = viewModel.uiStete.collectAsStateWithLifecycle().value
    when {
        state.isLoading -> {
            CircularProgressIndicator()
        }

        state.accountName != null -> {
            println("")
        }

        state.error != null -> {
            println("")

        }

        else -> {
            println("")

        }

    }

    Scaffold(
        topBar = { SimpleTopappBaring(onBackClick = {}) },
        bottomBar = { SimpleBottomBar() }) { innerPadding ->
        AccountList(innerPadding, state.accountName)
    }

}

@Composable
fun AccountList(padding: PaddingValues, accountName: String?) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), verticalArrangement = Arrangement.spacedBy(12.dp)){
        item {
            Text(text = accountName ?: "No Account")
        }
    }
}

@Composable
fun SimpleBottomBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = {}, modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Default.Download, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Statement")
        }
        OutlinedButton(
            onClick = {}, modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Default.SwapHoriz, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Transfer")        }
    }

}

@Composable
fun ButtonAppBar(content: @Composable () -> Unit) {
    BottomAppBar {
        content()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleTopappBaring(onBackClick: () -> Unit) {
    CenterAlignedTopAppBar(title = { Text(text = "Accounts") }, navigationIcon = {
        IconButton(onBackClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu")
        }
    })
}