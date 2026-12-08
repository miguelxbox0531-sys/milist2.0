package com.example.milist20

import androidx.annotation.DrawableRes

data class Data(
    val nombre: String,
    val description: String,
    val likes: Int,
    @param:DrawableRes val imagen: Int = R.drawable.ic_launcher_foreground,
)
