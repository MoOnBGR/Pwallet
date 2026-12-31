package com.example.pwallet.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.pwallet.domain.model.User
import com.example.pwallet.domain.model.formatMoney
import com.example.pwallet.ui.common.*

@Composable
fun HomeScreen(user: User, onMenu: () -> Unit, onPay: (DemoClient) -> Unit) {
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 20.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onMenu) { Icon(Icons.Filled.Menu, "Menú") }
            Text(
                "Bienvenido, ${user.fullName.substringBefore(' ')}",
                Modifier.weight(1f),
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.titleMedium,
            )
        }
        Text("Ruta de cobro de hoy", Modifier.padding(vertical = 16.dp),
            style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 110.dp),
        ) {
            items(DemoClients, key = { it.id }) { client ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(client.name, style = MaterialTheme.typography.titleMedium)
                        Text(formatMoney(client.due, DemoCurrency), style = MaterialTheme.typography.headlineSmall)
                        Button(onClick = { onPay(client) }) { Text("Registrar pago") }
                    }
                }
            }
        }
    }
}