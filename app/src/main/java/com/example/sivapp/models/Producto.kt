package com.example.sivapp.models

data class Producto(
    var almacen: Int= 0,
    var codProducto: String = "",
    var descripcion: String= "",
    var nomProducto: String= "",
    var nomProveedor: String= "",
    var precio: Double= 0.0
)

data class ProductoVenta(
    var almacen: Int,
    var codProducto: String,
    var descripcion: String,
    var nomProducto: String,
    var nomProveedor: String,
    var precio: Double,
    var cantidad: Int
)
