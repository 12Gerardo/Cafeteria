package com.example.cafeteria.Presentadores
import com.example.cafeteria.Contratos.ContratoCafe
import com.example.cafeteria.Modelos.CafeModelo
class MainPresentador (private val vista: ContratoCafe.MainVista
) : ContratoCafe.MainPresentador{
    private val modelo = CafeModelo()
    private var listaCafe = listOf<com.example.cafeteria.Modelos.VariedadCafe>()

    override fun iniciar() {
        listaCafe = modelo.obtenerVariedadesCafe()
        val nombres = listaCafe.map { it.nombre }
        vista.mostrarNombresCafe(nombres)
    }

    override fun onSeleccionCafe(posicion: Int) {
        // (opcional) manejar selección
    }

    override fun onVerDetallesClicked(posicion: Int) {
        if (posicion < 0 || posicion >= listaCafe.size) {
            vista.mostrarError("Selecciona una variedad válida.")
            return
        }
        val id = listaCafe[posicion].id
        vista.navegarADetalle(id)
    }
}