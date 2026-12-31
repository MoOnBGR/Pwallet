package com.example.pwallet.domain.model
import java.time.LocalDate

enum class Currency(val code: String, val symbol: String, val label: String) {
    USD("USD", "$", "Dólares"),
    CRC("CRC", "₡", "Colones"),
    NIO("NIO", "C$", "Córdobas"),
}


data class User(
    val id: String,
    val fullName: String,
)

enum class PaymentFrequency {
    WEEKLY, MONTHLY, QUARTERLY;

    fun advance(from: LocalDate, steps: Long): LocalDate = when (this) {
        WEEKLY -> from.plusWeeks(steps)
        MONTHLY -> from.plusMonths(steps)
        QUARTERLY -> from.plusMonths(3 * steps)
    }
}


data class Client(
    val id: String,
    val ownerId: String,
    val firstName: String,
    val lastName1: String,
    val lastName2: String,
    val nationalId: String?,
    val email: String?,
    val phone: String,
    val createdAt: Long,
) {
    val fullName: String get() = "$firstName $lastName1 $lastName2"
}


class Session {
    @Volatile var user: User? = null
}
