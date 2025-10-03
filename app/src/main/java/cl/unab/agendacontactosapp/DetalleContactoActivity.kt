package cl.unab.agendacontactosapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import cl.unab.agendacontactosapp.databinding.ActivityDetalleContactoBinding

class DetalleContactoActivity : AppCompatActivity() {

    companion object {
        const val ARG_NOMBRE = "arg_nombre"
        const val ARG_TELEFONO = "arg_telefono"
    }

    private lateinit var binding: ActivityDetalleContactoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleContactoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding = ActivityDetalleContactoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra(ARG_NOMBRE)
        val telefono = intent.getStringExtra(ARG_TELEFONO)

        binding.tvNombreCompleto.text = nombre
        binding.tvTelefono.text = telefono

        binding.btnVolver.setOnClickListener {
            finish()
        }
    }
}