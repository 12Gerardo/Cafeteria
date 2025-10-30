package com.example.cafeteria.Contratos
import com.example.cafeteria.Modelos.VariedadCafe
interface ContratoCafe {
    interface MainVista {
        fun mostrarNombresCafe(nombres: List<String>)
        fun navegarADetalle(idCafe: Int)
        fun mostrarError(mensaje: String)
    }

    // --- Presentador principal ---
    interface MainPresentador {
        fun iniciar()
        fun onSeleccionCafe(posicion: Int)
        fun onVerDetallesClicked(posicion: Int)
    }

    // --- Vista de detalle (DetailActivity) ---
    interface DetalleVista {
        fun mostrarCafe(variedad: VariedadCafe)
        fun mostrarTotal(totalFormateado: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    // --- Presentador de detalle ---
    interface DetallePresentador {
        fun iniciar(idCafe: Int)
        fun onCantidadCambiada(cantidad: String)
    }

    // --- Modelo ---
    interface Modelo {
        fun obtenerVariedadesCafe(): List<VariedadCafe>
        fun obtenerCafePorId(id: Int): VariedadCafe?
    }
}