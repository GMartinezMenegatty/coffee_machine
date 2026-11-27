package com.example.coffeemachine

enum class Cafe(
    val nombre: String,
    val precio: Double,
    val descripcion: String) {
    CAPUCHINO(
        "Capuchino",
        2.50,
        "Espresso, leche y espuma"),

    CAFE_CON_LECHE(
        "Café con leche",
        1.80,
        "Café con leche caliente"),

    ESPRESSO(
        "Espresso",
        1.50,
        "Café intenso y corto"),

    LATTE(
        "Latte",
        2.00,
        "Espresso con abundante leche")
}