package com.example.sivapp.response

import com.example.sivapp.models.DatosVenta

data class VentaResponse(
    val codigo: String,
    val mensaje: String,
    val resultado: List<DatosVenta>
)
