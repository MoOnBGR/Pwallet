package com.example.pwallet.ui.clients

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.example.pwallet.domain.model.normalizedForSearch
import com.example.pwallet.ui.common.*

@Composable
fun ClientsScreen(onOpen: (DemoClient) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val q = query.normalizedForSearch()
    val results = DemoClients.filter { q in it.name.normalizedForSearch() || q in it.id }

    Page("Libreta") {
        OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(),
            label = { Text("Nombre, apellido o ID") }, singleLine = true)
        if (results.isEmpty()) Text("No hay clientes que coincidan.")
        LazyColumn {
            items(results, key = { it.id }) {
                ListItem(
                    headlineContent = { Text(it.name) },
                    supportingContent = { Text(it.id) },
                    modifier = Modifier.clickable { onOpen(it) },
                )
            }
        }
    }
}