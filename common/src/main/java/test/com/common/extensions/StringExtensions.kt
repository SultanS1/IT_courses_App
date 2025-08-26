package test.com.common.extensions

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

fun String.toFriendlyDate(language: String = "ru"): String {
    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.getDefault())
    val date = LocalDate.parse(this, inputFormatter)

    val outputFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale(language))
    val formatted = date.format(outputFormatter)
    return formatted.replaceFirstChar { it.titlecase(Locale("ru")) }
}

fun String.addCurrencySign(currency: String): String {
    return "$this $currency"
}