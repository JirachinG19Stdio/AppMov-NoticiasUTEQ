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
import com.uteq.software.noticiasuteq.adapters.NoticiaAdapter
import com.uteq.software.noticiasuteq.data.SupabaseManager
import com.uteq.software.noticiasuteq.models.Noticia
import com.uteq.software.noticiasuteq.utils.SupabaseErrorHandler
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class NoticiasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_noticias)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        cargarDatos()
    }

    private fun cargarDatos() {
        val lista = findViewById<ListView>(R.id.lvNoticias)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        lifecycleScope.launch {
            progreso.visibility = View.VISIBLE
            try {
                // Últimas 10 noticias, de la más reciente a la más antigua.
                // "color" se saca del JSON datos_api: datos_api -> objCategoriaNotc -> gtColorIdentf
                val datos = ArrayList(
                    SupabaseManager.client.from("noticias")
                        .select(
                            Columns.raw(
                                "id,titulo,categoria,fecha_publicacion,url,imagen," +
                                    "color:datos_api->objCategoriaNotc->>gtColorIdentf"
                            )
                        ) {
                            order("fecha_publicacion", Order.DESCENDING)
                            limit(10)
                        }
                        .decodeList<Noticia>()
                )
                lista.adapter = NoticiaAdapter(this@NoticiasActivity, datos)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@NoticiasActivity, e)
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
