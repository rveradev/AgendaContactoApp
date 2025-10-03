package cl.unab.agendacontactosapp.contacto

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
data class Contacto(
    val nombre: String,
    val apellido: String,
    val telefono: Int
) : Parcelable
