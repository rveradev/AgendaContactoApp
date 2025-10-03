package cl.unab.agendacontactosapp

import android.content.Intent
import android.os.Bundle
import android.provider.ContactsContract
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import cl.unab.agendacontactosapp.contacto.Contacto
import cl.unab.agendacontactosapp.databinding.FragmentAgregarBinding

class AgregarFragment : Fragment() {

    private var _binding: FragmentAgregarBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAgregarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnAgregarGuardar.setOnClickListener {
            val nombre = binding.tietNombre.text.toString().trim()
            val apellido = binding.tietApellido.text.toString().trim()
            val telefono = binding.tietTelefono.text.toString().trim()

            if (nombre.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(context, "Campo Nombre o Telefono vacio.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            creacionContacto(nombre, apellido, telefono)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


    private fun creacionContacto(nombre: String, apellido: String, telefono: String){
        val nombreCompleto = if (apellido.isNotEmpty()) "$nombre $apellido" else nombre

        val intent = Intent(ContactsContract.Intents.Insert.ACTION).apply {
            type = ContactsContract.RawContacts.CONTENT_TYPE
            putExtra(ContactsContract.Intents.Insert.NAME, nombreCompleto)
            putExtra(ContactsContract.Intents.Insert.PHONE, telefono)
        }

        startActivity(intent)
    }
}