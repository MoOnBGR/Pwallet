package com.example.pwallet.domain.model

import java.math.BigDecimal
import java.text.Normalizer

fun String.normalizedForSearch(): String =
    Normalizer.normalize(trim().lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{M}+"), "")

fun formatMoney(minor: Long, currency: Currency): String =
    "${currency.symbol}${"%,.2f".format(minor / 100.0)}"

object AmountParser {
    fun parseMinor(text: String): Long? = text.trim().toBigDecimalOrNull()
        ?.takeIf { it.scale() <= 2 && it < BigDecimal(1_000_000_000) }
        ?.movePointRight(2)?.toLong()

    fun parseBps(text: String): Int? = parseMinor(text)?.takeIf { it in 0L..10_000L }?.toInt()
}