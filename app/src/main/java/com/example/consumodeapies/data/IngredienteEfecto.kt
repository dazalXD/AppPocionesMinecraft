package com.example.consumodeapies.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class IngredienteEfecto(
    val nombre: String,
    val descripcion: String,
) : Parcelable
