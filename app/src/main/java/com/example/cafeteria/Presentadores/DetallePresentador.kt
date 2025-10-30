package com.example.cafeteria.Presentadores
import com.example.cafeteria.Contratos.ContratoCafe
import com.example.cafeteria.Modelos.CafeModelo
import java.text.NumberFormat
import java.util.*
class DetallePresentador (
    private val vista: ContratoCafe.DetalleVista
) : ContratoCafe.DetallePresentador{
    private val modelo = CafeModelo()
    private var cafeActual: com.example.cafeteria.Modelos.VariedadCafe? = null
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale.getDefault())

    override fun iniciar(idCafe: Int) {
        cafeActual = modelo.obtenerCafePorId(idCafe)
        cafeActual?.let {
            vista.mostrarCafe(it)
            vista.ocultarError()
            vista.mostrarTotal(formatoMoneda.format(0.0))
        } ?: vista.mostrarError("Café no encontrado.")
    }

    override fun onCantidadCambiada(cantidad: String) {
        val cafe = cafeActual ?: return
        val cantidadNum = cantidad.toIntOrNull() ?: 0

        if (cantidadNum > cafe.stock) {
            vista.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            vista.mostrarTotal(formatoMoneda.format(0.0))
            return
        }

        vista.ocultarError()
        val total = cantidadNum * cafe.precio
        vista.mostrarTotal(formatoMoneda.format(total))
    }
}