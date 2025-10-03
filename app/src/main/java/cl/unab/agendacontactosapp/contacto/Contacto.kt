package cl.unab.agendacontactosapp.contacto

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
data class Contacto(
    val nombreCompleto: String,
    val telefono: String
) : Parcelable
