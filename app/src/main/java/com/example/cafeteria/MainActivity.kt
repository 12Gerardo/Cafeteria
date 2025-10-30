package com.example.cafeteria
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cafeteria.Contratos.ContratoCafe
import com.example.cafeteria.Presentadores.MainPresentador
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), ContratoCafe.MainVista {

    private lateinit var spinnerCafe: Spinner
    private lateinit var btnDetalles: Button
    private lateinit var presentador: ContratoCafe.MainPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCafe = findViewById(R.id.spinnerCafe)
        btnDetalles = findViewById(R.id.btnDetalles)

        presentador = MainPresentador(this)
        presentador.iniciar()

        btnDetalles.setOnClickListener {
            val posicion = spinnerCafe.selectedItemPosition
            presentador.onVerDetallesClicked(posicion)
        }
    }

    override fun mostrarNombresCafe(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafe.adapter = adapter
    }

    override fun navegarADetalle(idCafe: Int) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("idCafe", idCafe)
        startActivity(intent)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}