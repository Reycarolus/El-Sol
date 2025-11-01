package com.example.travels

data class Planet(
    val name: String,
    val diameter: String,
    val distance: String,
    val density: String
) {
    override fun toString(): String {
        return "$name"
    }
}
