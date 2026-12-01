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
import com.uteq.software.noticiasuteq.adapters.RevistaAdapter
import com.uteq.software.noticiasuteq.data.SupabaseManager
import com.uteq.software.noticiasuteq.models.Revista
import com.uteq.software.noticiasuteq.utils.SupabaseErrorHandler
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class RevistasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_revistas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        cargarDatos()
    }

    private fun cargarDatos() {
        val lista = findViewById<ListView>(R.id.lvRevistas)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        lifecycleScope.launch {
            progreso.visibility = View.VISIBLE
            try {
                // Últimas 10 ediciones: primero por año y luego por mes, ambos descendentes
                val datos = ArrayList(
                    SupabaseManager.client.from("revistas")
                        .select(Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                            order("anio", Order.DESCENDING)
                            order("mes", Order.DESCENDING)
                            limit(10)
                        }
                        .decodeList<Revista>()
                )
                lista.adapter = RevistaAdapter(this@RevistasActivity, datos)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@RevistasActivity, e)
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
