package com.example.pwallet.ui.agenda

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pwallet.ui.common.DemoClients
import com.example.pwallet.ui.common.Page
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun AgendaScreen() {
    val today = LocalDate.now()
    val first = today.withDayOfMonth(1)
    // Personas a cobrar por día (inventado, salvo hoy).
    val counts = (1..today.lengthOfMonth()).associateWith {
        if (it == today.dayOfMonth) DemoClients.size else if (it % 3 == 0) it % 4 + 1 else 0
    }
    val cells = List(first.dayOfWeek.value - 1) { null } + counts.keys.toList()
    val month = first.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("es")))

    Page(month.replaceFirstChar { it.uppercase() }) {
        Text("${counts.values.sum()} cobros este mes")
        Row { "LKMJVSD".forEach { Text(it.toString(), Modifier.weight(1f)) } }
        cells.chunked(7).forEach { week ->
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                (week + List(7 - week.size) { null }).forEach { day ->
                    Column(Modifier.weight(1f).height(52.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        if (day != null) {
                            Text(
                                "$day",
                                color = if (day == today.dayOfMonth) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onBackground,
                            )
                            val n = counts.getValue(day)
                            if (n > 0) Badge { Text("$n") }
                        }
                    }
                }
            }
        }
        Text("El número bajo cada día es la cantidad de personas a cobrar.",
            style = MaterialTheme.typography.bodySmall)
    }
}
