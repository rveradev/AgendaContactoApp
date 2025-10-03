package cl.unab.agendacontactosapp.contacto

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import cl.unab.agendacontactosapp.R

class ContactoAdapter(private val contactos: List<Contacto>): RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {

    class ContactoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombreCompleto: TextView = view.findViewById(R.id.tv_lista_nombre_completo)
        val tvTelefono: TextView = view.findViewById(R.id.tv_lista_telefono)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return ContactoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        val contacto = contactos[position]
        holder.tvNombreCompleto.text = "${contacto.nombre} ${contacto.apellido}"
        holder.tvTelefono.text = "${contacto.telefono}"
    }

    override fun getItemCount() = contactos.size
}