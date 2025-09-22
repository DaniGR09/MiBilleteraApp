package com.mibilletera.mibilletera.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName

@Parcelize
data class User(
    @SerializedName("id_usuario")
    val id_usuario: Int = 0,

    @SerializedName("nombre")
    val nombre: String = "",

    @SerializedName("email")
    val email: String = "",

    @SerializedName("contrasena")
    val contrasena: String = "",

    @SerializedName("roles")
    val roles: List<Role>? = null
) : Parcelable

@Parcelize
data class Role(
    @SerializedName("id_rol")
    val id_rol: Int,

    @SerializedName("nombre")
    val nombre: String
) : Parcelable

@Parcelize
data class Ingreso(
    @SerializedName("id_ingreso")
    val id_ingreso: Int = 0,

    @SerializedName("id_usuario")
    val id_usuario: Int,

    @SerializedName("fecha")
    val fecha: String,

    @SerializedName("monto")
    val monto: Double,

    @SerializedName("descripcion")
    val descripcion: String? = null,

    @SerializedName("usuario")
    val usuario: String? = null
) : Parcelable

@Parcelize
data class Gasto(
    @SerializedName("id_gasto")
    val id_gasto: Int = 0,

    @SerializedName("id_usuario")
    val id_usuario: Int,

    @SerializedName("fecha")
    val fecha: String,

    @SerializedName("monto")
    val monto: Double,

    @SerializedName("descripcion")
    val descripcion: String? = null,

    @SerializedName("usuario")
    val usuario: String? = null
) : Parcelable

@Parcelize
data class MetaAhorro(
    @SerializedName("id_meta")
    val id_meta: Int = 0,

    @SerializedName("id_usuario")
    val id_usuario: Int,

    @SerializedName("monto_objetivo")
    val monto_objetivo: Double,

    @SerializedName("fecha_objetivo")
    val fecha_objetivo: String? = null,

    @SerializedName("descripcion")
    val descripcion: String,

    @SerializedName("usuario")
    val usuario: String? = null,

    @SerializedName("total_aportado")
    val total_aportado: Double? = null,

    @SerializedName("porcentaje_completado")
    val porcentaje_completado: Double? = null
) : Parcelable

@Parcelize
data class AporteAhorro(
    @SerializedName("id_aporte")
    val id_aporte: Int = 0,

    @SerializedName("id_usuario")
    val id_usuario: Int,

    @SerializedName("id_meta")
    val id_meta: Int,

    @SerializedName("fecha")
    val fecha: String,

    @SerializedName("monto")
    val monto: Double,

    @SerializedName("usuario")
    val usuario: String? = null,

    @SerializedName("meta")
    val meta: String? = null
) : Parcelable

@Parcelize
data class Contenido(
    @SerializedName("id_contenido")
    val id_contenido: Int = 0,

    @SerializedName("titulo")
    val titulo: String,

    @SerializedName("descripcion")
    val descripcion: String
) : Parcelable

