package com.uteq.software.noticiasuteq.models

import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long,
    val titulo: String? = null,
    val categoria: String? = null,
    val fecha_publicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null,
    // Color de la categoría, sacado de datos_api en la consulta (ver NoticiasActivity)
    val color: String? = null
)
