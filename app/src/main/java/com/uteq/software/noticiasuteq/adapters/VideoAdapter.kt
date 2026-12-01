package com.uteq.software.noticiasuteq.adapters

import android.content.Context
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.uteq.software.noticiasuteq.R
import com.uteq.software.noticiasuteq.models.Video
import com.uteq.software.noticiasuteq.utils.Enlaces

class VideoAdapter(context: Context, var videos: ArrayList<Video>) :
    ArrayAdapter<Video>(context, R.layout.item_video, videos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Reutiliza la fila si ya existe (reciclaje); si no, la crea desde item_video.xml
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false)

        val video = videos[position]

        val txtTitulo = view.findViewById<TextView>(R.id.txtTitulo)
        val contenedorPortada = view.findViewById<FrameLayout>(R.id.contenedorPortada)
        val imgPortada = view.findViewById<ImageView>(R.id.imgPortada)
        val txtFecha = view.findViewById<TextView>(R.id.txtFecha)
        val txtEnlace = view.findViewById<TextView>(R.id.txtEnlace)

        txtTitulo.text = video.titulo
        txtFecha.text = "Publicado el: ${video.fecha_publicacion ?: "-"}"
        txtEnlace.text = video.url
        txtEnlace.paintFlags = txtEnlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(context)
            .load(video.imagen)
            .placeholder(R.drawable.ic_imagen)
            .error(R.drawable.ic_imagen)
            .transform(CenterCrop(), RoundedCorners(24))
            .into(imgPortada)

        // El enlace y la portada abren el video (app de YouTube o navegador)
        txtEnlace.setOnClickListener { Enlaces.abrir(context, video.url) }
        contenedorPortada.setOnClickListener { Enlaces.abrir(context, video.url) }

        return view
    }
}
