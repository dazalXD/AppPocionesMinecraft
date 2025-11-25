package com.example.consumodeapies.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName

@Parcelize
data class Posion(
    @SerializedName("pocion_nombre")
    val nombre: String,
    @SerializedName("ingrediente_efecto")
    val descripcion: IngredienteEfecto,
    val pasos: List<String>
) : Parcelable
