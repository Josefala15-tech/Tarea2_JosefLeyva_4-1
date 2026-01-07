Nombre del proyecto: Notas y Categorías

Descripción:
Notas y Categorías es una aplicación Android desarrollada por el estudiante de la universidad autonoma de sinaloa de cuarto año-primer semestre de la carrera de informatica "JÓSEF ALEJANDRO LEYVA AMADOR" Para la materia de "COMPUTO MOVIL" (Impartida por MC. ALEXIS MOISES MONTAÑO ARAUJO) en Android Studio utilizando el lenguaje de programación Java. que permite al usuario organizar sus notas en categorías. Cada categoría puede tener múltiples notas, y la aplicación soporta búsquedas dinámicas de notas por título, contenido o categoría. Además, permite crear nuevas categorias directamente desde la app, evitando duplicados.

Características principales:
-Relación 1:N entre categorías y notas.
-Mostrar todas las notas agrupadas por categoría.
-Búsqueda de notas por texto o categoría.
-Crear nuevas categorías de manera dinámica.
-Interfaz intuitiva y moderna.

Instrucciones de instalación y ejecución:
-Clonar el proyecto:
-git clone <https://github.com/Josefala15-tech/Tarea2_JosefLeyva_4-1.git>

Abrir en Android Studio:
-Selecciona "Open an Existing Project" y busca la carpeta del proyecto.
-Configurar el emulador o dispositivo:
-Recomendado: Pixel 5 (Android 12 o superior) o cualquier dispositivo con API >= 21.

Ejecutar la aplicación:
-Presiona el botón "Run" en Android Studio.
-La app se instalará en el emulador o dispositivo conectado.



Uso:
-Agrega categorías nuevas o selecciona existentes.
-Agrega notas a una categoría.
-Explora las notas agrupadas por categoría.
-Realiza búsquedas dinámicas por texto o categoría.


Estructura de la base de datos:
Tabla "categories":
-category_id (INT) → Clave primaria, autoincremental
-category_name (TEXT) → Nombre de la categoría

Tabla "notes":
-note_id (INT) → Clave primaria, autoincremental
-note_title (TEXT) → Título de la nota
-note_content (TEXT) → Contenido de la nota
-created_at (LONG) → Fecha de creación (timestamp)
-category_id (INT) → Clave foránea hacia "categories"

Relaciones:
1:N → Una categoría puede tener múltiples notas

Los DAOs permiten:
Obtener notas por categoría
Buscar notas por texto usando LIKE
Capturas de pantalla de las interfaces de usuario:
Pantalla principal (Notas agrupadas por categoría) → guardar en screenshots/main_activity.png
Pantalla para agregar notas y categorías → guardar en screenshots/add_activity.png
Spinner con categorías existentes y creación de nuevas categorías → guardar en screenshots/spinner_categories.png

Capturas de pantalla de las interfaces de usuario

-Pantalla principal (Notas agrupadas por categoría) → guardar en screenshots/main_activity.png
-Pantalla para agregar notas y categorías → guardar en screenshots/add_activity.png
-Spinner con categorías existentes y creación de nuevas categorías → guardar en screenshots/spinner_categories.png
-Ejemplo realizado (nota creada dentro de una categoría, mostrando funcionamiento de búsqueda y agrupación) → guardar en screenshots/example.png





GRACIAS POR LEER :)