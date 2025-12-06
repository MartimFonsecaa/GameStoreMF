package com.example.gamestoremf.model

import androidx.annotation.DrawableRes
import java.io.Serializable

data class Game(
    val id: Int,
    val name: String,
    val companyName: String,
    val description: String,
    @DrawableRes val imageResId: Int,
    val purchasableItems: List<StoreItem>
) : Serializable
