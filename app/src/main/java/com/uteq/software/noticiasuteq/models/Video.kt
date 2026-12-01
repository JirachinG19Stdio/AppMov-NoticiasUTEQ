package com.uteq.software.noticiasuteq.models

import kotlinx.serialization.Serializable

@Serializable
data class Video(
    val id: Long,
    val titulo: String? = null,
    val fecha_publicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)
