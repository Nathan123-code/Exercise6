package com.nathan.exercise6.ui.model.soal2

data class User (
    val name: String,
    val age: Int,
    val height: Int? = null,
    val weight: Int? = null,
    var isFriend: Boolean = false
)