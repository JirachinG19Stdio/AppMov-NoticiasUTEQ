package com.uteq.software.noticiasuteq.adapters

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.uteq.software.noticiasuteq.R
import com.uteq.software.noticiasuteq.models.Noticia
import com.uteq.software.noticiasuteq.utils.Enlaces

class NoticiaAdapter(context: Context, var noticias: ArrayList<Noticia>) :
    ArrayAdapter<Noticia>(context, R.layout.item_noticia, noticias) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Reutiliza la fila si ya existe (reciclaje); si no, la crea desde item_noticia.xml
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)

        val noticia = noticias[position]

        val txtCategoria = view.findViewById<TextView>(R.id.txtCategoria)
        val txtTitulo = view.findViewById<TextView>(R.id.txtTitulo)
        val imgPortada = view.findViewById<ImageView>(R.id.imgPortada)
        val txtFecha = view.findViewById<TextView>(R.id.txtFecha)
        val txtEnlace = view.findViewById<TextView>(R.id.txtEnlace)

        txtCategoria.text = noticia.categoria
        txtCategoria.setTextColor(colorCategoria(noticia.color))
        txtTitulo.text = noticia.titulo?.trim()
        txtFecha.text = "Publicada el: ${noticia.fecha_publicacion ?: "-"}"
        txtEnlace.text = noticia.url
        txtEnlace.paintFlags = txtEnlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        // Glide descarga la portada desde Internet
        Glide.with(context)
            .load(noticia.imagen)
            .placeholder(R.drawable.ic_imagen)
            .error(R.drawable.ic_imagen)
            .transform(CenterCrop(), RoundedCorners(24))
            .into(imgPortada)

        // Al tocar el enlace se abre la noticia en el navegador
        txtEnlace.setOnClickListener { Enlaces.abrir(context, noticia.url) }

        return view
    }

    // Cada categoría trae su color en Supabase (por ejemplo, "#5A884B")
    private fun colorCategoria(hex: String?): Int =
        try {
            Color.parseColor(hex)
        } catch (e: Exception) {
            ContextCompat.getColor(context, R.color.uteq_verde)
        }
}
