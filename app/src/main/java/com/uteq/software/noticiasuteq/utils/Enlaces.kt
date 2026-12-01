package com.uteq.software.noticiasuteq.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri

object Enlaces {
    /**
     * Abre una URL con un Intent implícito (ACTION_VIEW).
     * Android elige la app adecuada: el navegador para páginas y PDF,
     * o la app de YouTube (si está instalada) para los videos.
     */
    fun abrir(context: Context, url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, "Este elemento no tiene enlace", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "No hay una app para abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }
}
