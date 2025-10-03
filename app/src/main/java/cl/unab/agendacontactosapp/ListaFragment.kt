package cl.unab.agendacontactosapp

import android.Manifest
import android.content.ContentResolver
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.ContactsContract
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import cl.unab.agendacontactosapp.contacto.Contacto
import cl.unab.agendacontactosapp.contacto.ContactoAdapter
import cl.unab.agendacontactosapp.databinding.FragmentListaBinding

class ListaFragment : Fragment() {

    private var _binding: FragmentListaBinding? = null
    private val binding get() = _binding!!
    private var contactos = mutableListOf<Contacto>()

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            cargarContactos()
        } else {
            Toast.makeText(context, "El permiso de contactos es requerido para ver la agenda.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentListaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Verificar si ya tenemos permiso
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.READ_CONTACTS)
            == PackageManager.PERMISSION_GRANTED
        ) {
            cargarContactos()
        } else {
            // Pedir permiso
            requestPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
        }

        // Cargar lista de contactos
        mostrarListaContactos()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun cargarContactos(){
        val contentResolver = requireActivity().contentResolver

        val cursor = contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            null,
            null,
            null,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        )

        cursor?.use {
            val nombreCompletoIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
            val telefonoIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)

            while (it.moveToNext()) {
                val nombreCompleto = it.getString(nombreCompletoIndex)
                val telefono = it.getString(telefonoIndex)
                contactos.add(Contacto(
                    nombreCompleto = nombreCompleto,
                    telefono = telefono
                ))
            }
        }
    }

    private fun mostrarListaContactos(){
        val recyclerview = binding.rvContactos
        recyclerview.layoutManager = LinearLayoutManager(context)

        val onContactoClick: (Contacto) -> Unit = {
            val intent = Intent(requireContext(), DetalleContactoActivity::class.java)
            intent.putExtra(DetalleContactoActivity.ARG_NOMBRE, it.nombreCompleto)
            intent.putExtra(DetalleContactoActivity.ARG_TELEFONO, it.telefono)

            startActivity(intent)
        }

        val adapter = ContactoAdapter(contactos, onContactoClick)
        recyclerview.adapter = adapter
    }

}