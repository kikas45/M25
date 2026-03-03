package com.example.inprideexchange.componets.customPhoneNumber

data class Country(
    val name: String,
    val dialCode: String,
    val flag: String
)

val countryList = listOf(
    Country("Nigeria", "+234", "🇳🇬"),
    Country("Ghana", "+233", "🇬🇭"),
    Country("United States", "+1", "🇺🇸"),
    Country("United Kingdom", "+44", "🇬🇧")
)
