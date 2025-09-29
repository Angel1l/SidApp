package com.example.sivapp.response

import com.example.sivapp.models.Producto

data class ProductoResponse(
    val codigo: String,
    val mensaje: String,
    val Resultado: MutableList<Producto>
)
