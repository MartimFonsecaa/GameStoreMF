package com.example.gamestoremf.model

import androidx.annotation.DrawableRes
import java.io.Serializable

data class StoreItem(
    val id: Int,
    val name: String,
    val shortDescription: String,
    val longDescription: String,
    val priceUsd: Double,
    @DrawableRes val imageResId: Int
) : Serializable
