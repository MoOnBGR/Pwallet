package com.example.pwallet.ui.common


import com.example.pwallet.domain.model.Currency

// Datos de ejemplo del prototipo (montos en céntimos).
val DemoCurrency = Currency.CRC

data class DemoClient(val id: String, val name: String, val due: Long)

val DemoClients = listOf(
    DemoClient("1-0234-0567", "Marco Rojas", 1_500_000),
    DemoClient("2-0456-0789", "Ana Vargas Mora", 850_000),
    DemoClient("5-0321-0654", "Luis Jiménez Soto", 2_200_000),
)