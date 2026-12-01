# Noticias UTEQ
# Práctica: Portal informativo de la UTEQ con Supabase en Android

**Asignatura:** Aplicaciones Móviles  
**Docente:** Ing. Cristian Gabriel Zambrano Vega  
**Estudiante:** Fred Adrián Beltrán Montiel  
**Curso:** 6to Software "A" – Universidad Técnica Estatal de Quevedo (UTEQ)

## Descripción
Aplicación móvil nativa Android, desarrollada en Kotlin, que muestra información institucional de la UTEQ consultada desde una base de datos PostgreSQL en **Supabase** a través de su API RESTful.

La app tiene un menú principal con tres opciones. Cada una abre una pantalla que consulta una tabla de Supabase y muestra los resultados en un `ListView` con un diseño personalizado por fila:

| Pantalla | Tabla de Supabase | Qué muestra |
|---|---|---|
| Noticias | `noticias` | Las 10 noticias más recientes: categoría (con su color), titular, portada, fecha y enlace |
| Resúmenes semanales | `videos_youtube` | Los 10 videos más recientes: título, portada, fecha y enlace a YouTube |
| Revista mensual | `revistas` | Las 10 ediciones más recientes (por año y mes): portada, título, fecha y enlace al PDF |

## Funcionamiento
1. **Menú principal (`MainActivity`):** tres tarjetas (`MaterialCardView`) que abren cada pantalla con un **Intent explícito**.
2. **Consulta a Supabase:** cada pantalla lanza una corrutina con `lifecycleScope.launch`, muestra un `ProgressBar` y consulta su tabla con `supabase-kt` (Postgrest), ordenando de la más reciente a la más antigua y limitando a 10 registros.
3. **Procesamiento del JSON:** la respuesta se convierte en una lista de objetos (`Noticia`, `Video`, `Revista`) con `kotlinx.serialization`. En las noticias, el color de cada categoría se extrae de la columna JSON `datos_api` dentro de la misma consulta.
4. **Visualización:** un adaptador personalizado (`ArrayAdapter` con reutilización de filas mediante `convertView`) llena cada fila, y **Glide** descarga las portadas desde internet.
5. **Enlaces:** al tocar un enlace o una portada se abre con un **Intent implícito** (`ACTION_VIEW`): el navegador para las noticias y los PDF, o YouTube para los videos.

Manejo de errores:
- **Errores de conexión o de la API:** se capturan con `try/catch` y se muestran en un cuadro de diálogo «Error de conexión».
- **Elementos sin enlace:** se avisa con un `Toast` («Este elemento no tiene enlace»).
- **Sin app para abrir el enlace:** se avisa con un `Toast` («No hay una app para abrir el enlace»).
- **Imágenes que no cargan:** Glide muestra un ícono de imagen por defecto.

## Capturas

### Menú principal
<img src="capturas/menu.png" alt="Menú principal" width="300" />

### Noticias
<img src="capturas/noticias.png" alt="Pantalla de noticias" width="300" />

### Resúmenes semanales
<img src="capturas/videos.png" alt="Pantalla de videos" width="300" />

### Revista mensual
<img src="capturas/revistas.png" alt="Pantalla de revistas" width="300" />

## Estructura del proyecto
```
app/src/main/java/com/uteq/software/noticiasuteq/
├── MainActivity.kt          # Menú principal con las tres tarjetas
├── NoticiasActivity.kt      # Consulta y lista de noticias
├── VideosActivity.kt        # Consulta y lista de videos
├── RevistasActivity.kt      # Consulta y lista de revistas
├── adapters/                # NoticiaAdapter, VideoAdapter, RevistaAdapter
├── models/                  # Noticia, Video, Revista (@Serializable)
├── data/SupabaseManager.kt  # Cliente de Supabase con el módulo Postgrest
└── utils/
    ├── Enlaces.kt           # Abre URLs con Intent implícito (ACTION_VIEW)
    └── SupabaseErrorHandler.kt  # Diálogo de errores de conexión

app/src/main/res/layout/
├── activity_main.xml        # Menú
├── activity_noticias.xml / activity_videos.xml / activity_revistas.xml
└── item_noticia.xml / item_video.xml / item_revista.xml   # Diseño de cada fila
```

## Tecnologías utilizadas
- Android Studio · Kotlin · vistas XML
- Supabase (PostgreSQL + API RESTful)
- supabase-kt 3.6.0 (`postgrest-kt`) con cliente HTTP Ktor (`ktor-client-android`)
- Kotlin Coroutines (`lifecycleScope`) para las consultas asíncronas
- kotlinx.serialization para convertir el JSON en objetos
- Glide 4.16 para cargar las imágenes desde internet
- `ListView` con adaptadores personalizados · `MaterialCardView`
- SDK mínimo 34 (Android 14) · SDK objetivo 37

## Configuración
1. En Supabase deben existir las tablas `noticias`, `videos_youtube` y `revistas` con sus datos, y cada una necesita una política RLS de solo lectura para el rol `anon`. Por ejemplo:
   ```sql
   create policy "Lectura de noticias" on public.noticias for select to anon using (true);
   ```
2. Las credenciales **no están en el repositorio**. Se leen desde `local.properties` (excluido en `.gitignore`) y se inyectan en `BuildConfig` al compilar. Agrega al final de ese archivo:
   ```properties
   SUPABASE_URL=https://TU-PROYECTO.supabase.co
   SUPABASE_KEY=TU_CLAVE_PUBLICABLE
   ```
   Usa solo la clave publicable (anon/publishable), nunca la `service_role`.
3. Abre el proyecto en Android Studio, sincroniza Gradle y ejecútalo en un emulador o dispositivo con Android 14 o superior.

## Estado
✅ Práctica completada.
