package com.nathan.exercise6.ui.viewmodel
//punya nathan, masih gapaam viewmodel, jadi sementara datanya di view dulu

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel: ViewModel() {
    private val _title = MutableStateFlow("Taste the world\nat your\ndoorstep!")
    val title = _title.asStateFlow()

}