package com.uteq.software.noticiasuteq

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.uteq.software.noticiasuteq.adapters.VideoAdapter
import com.uteq.software.noticiasuteq.data.SupabaseManager
import com.uteq.software.noticiasuteq.models.Video
import com.uteq.software.noticiasuteq.utils.SupabaseErrorHandler
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class VideosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_videos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        cargarDatos()
    }

    private fun cargarDatos() {
        val lista = findViewById<ListView>(R.id.lvVideos)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        lifecycleScope.launch {
            progreso.visibility = View.VISIBLE
            try {
                // Últimos 10 videos, del más reciente al más antiguo
                val datos = ArrayList(
                    SupabaseManager.client.from("videos_youtube")
                        .select(Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                            order("fecha_publicacion", Order.DESCENDING)
                            limit(10)
                        }
                        .decodeList<Video>()
                )
                lista.adapter = VideoAdapter(this@VideosActivity, datos)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@VideosActivity, e)
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
