package com.nathan.exercise6.ui.model.soal1

import androidx.annotation.DrawableRes

data class FoodItem (
    val name: String,
    val price: String,
    @DrawableRes val imageRes: Int
)