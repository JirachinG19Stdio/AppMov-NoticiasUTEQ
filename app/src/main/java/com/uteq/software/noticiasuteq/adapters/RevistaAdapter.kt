package com.uteq.software.noticiasuteq.adapters

import android.content.Context
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.uteq.software.noticiasuteq.R
import com.uteq.software.noticiasuteq.models.Revista
import com.uteq.software.noticiasuteq.utils.Enlaces

class RevistaAdapter(context: Context, var revistas: ArrayList<Revista>) :
    ArrayAdapter<Revista>(context, R.layout.item_revista, revistas) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Reutiliza la fila si ya existe (reciclaje); si no, la crea desde item_revista.xml
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false)

        val revista = revistas[position]

        val imgPortada = view.findViewById<ImageView>(R.id.imgPortada)
        val txtTitulo = view.findViewById<TextView>(R.id.txtTitulo)
        val txtFecha = view.findViewById<TextView>(R.id.txtFecha)
        val txtEnlace = view.findViewById<TextView>(R.id.txtEnlace)

        txtTitulo.text = revista.titulo
        txtFecha.text = "Año: ${revista.anio ?: "-"} Mes ${revista.mes ?: "-"}"
        txtEnlace.text = revista.url
        txtEnlace.paintFlags = txtEnlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(context)
            .load(revista.imagen)
            .placeholder(R.drawable.ic_imagen)
            .error(R.drawable.ic_imagen)
            .centerCrop()
            .into(imgPortada)

        // Al tocar el enlace (o la portada) se abre el PDF en el navegador
        txtEnlace.setOnClickListener { Enlaces.abrir(context, revista.url) }
        imgPortada.setOnClickListener { Enlaces.abrir(context, revista.url) }

        return view
    }
}
