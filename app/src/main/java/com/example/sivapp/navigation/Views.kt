package com.example.sivapp.navigation

sealed class Views (
    val route: String
){
    object SplashView: Views("splahs_screen")
    object InicioView: Views("inicio")
    object MenuView: Views("menu")
    object ProductoView: Views("producto")
    object ProveedorView: Views("proveedor")
    object VentaView: Views("venta")
    object ReporteView: Views("reporte")
}