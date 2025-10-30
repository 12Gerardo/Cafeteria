package com.example.cafeteria.Vistas

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.cafeteria.Contratos.ContratoCafe
import com.example.cafeteria.Modelos.VariedadCafe
import com.example.cafeteria.Presentadores.DetallePresentador

class DetalleActivity : AppCompatActivity(), ContratoCafe.DetalleVista {

    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView
    private lateinit var etCantidad: EditText

    private lateinit var presentador: ContratoCafe.DetallePresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)
        etCantidad = findViewById(R.id.etCantidad)

        presentador = DetallePresentador(this)

        val idCafe = intent.getIntExtra("idCafe", -1)
        presentador.iniciar(idCafe)

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                presentador.onCantidadCambiada(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun mostrarCafe(variedad: VariedadCafe) {
        tvNombre.text = variedad.nombre
        tvDescripcion.text = variedad.descripcion
        tvPrecio.text = "Precio: $${variedad.precio}"
        tvStock.text = "Stock: ${variedad.stock}"
    }

    override fun mostrarTotal(totalFormateado: String) {
        tvTotal.visibility = View.VISIBLE
        tvTotal.text = "Total a pagar: $totalFormateado"
    }

    override fun mostrarError(mensaje: String) {
        tvError.visibility = View.VISIBLE
        tvError.text = mensaje
    }

    override fun ocultarError() {
        tvError.visibility = View.GONE
    }
}
