# Holocrón Galáctico — Taller 8 (Consumo de APIs y Arquitectura MVVM)

Aplicación móvil nativa para Android desarrollada en **Kotlin** y **Jetpack Compose** que consulta los archivos de la API pública de Star Wars (**SWAPI**). Implementa arquitectura **MVVM**, flujo de datos unidireccional (**UDF**), manejo seguro de red mediante `Result<T>` y consultas concurrentes con corrutinas.

**Autor:** [Tu Nombre Completo]  
**Curso:** Desarrollo de Aplicaciones Móviles — Universidad de Caldas  
**Paquete base:** `com.ucaldas.holocron_star_wars`

---

## Funcionalidades Principales

* **Explorador de Personajes:** Listado paginado de personajes desde `/api/people/` con carga incremental (*"Cargar más"*), búsqueda en tiempo real por nombre (`?search=`) y manejo explícito de estados (`Loading`, `Success`, `Empty`, `Error`).
* **Expediente Detallado (Carga Concurrente):** Al seleccionar un personaje, consulta en paralelo (`async` / `awaitAll`) su planeta natal (`/api/planets/{id}/`) y todas las películas en las que aparece (`/api/films/{id}/`), reduciendo el tiempo total de respuesta.
* **Catálogo de Películas:** Listado completo de la saga desde `/api/films/`, ordenado cronológicamente por número de episodio (`episode_id`).
* **Resiliencia y Limpieza de Datos:** Conversión segura de cadenas numéricas con separadores de miles (`"1,358"`) o valores desconocidos (`"unknown"`, `"n/a"`) a tipos anulables (`Int?`, `Double?`) sin uso del operador `!!`.

---

## Arquitectura y Estructura del Proyecto

El proyecto sigue la guía oficial de arquitectura recomendada por Google, separando estrictamente la capa de datos de la interfaz de usuario e inyectando dependencias de forma manual mediante `AppContainer`:

```text
com.ucaldas.holocron_star_wars/
├── data/
│   ├── mapper/          # Funciones de extensión (DTO -> Modelo de dominio)
│   ├── model/           # Modelos limpios: Personaje, DetallePersonaje, Pelicula
│   ├── remote/
│   │   ├── dto/         # Objetos de transferencia exactos del JSON de SWAPI
│   │   ├── RetrofitClient.kt
│   │   └── StarWarsApiService.kt
│   └── repository/      # Única fuente de verdad y manejo seguro (safeCall)
├── di/                  # Contenedor de dependencias manual (AppContainer)
├── ui/
│   ├── components/      # Componentes reutilizables (LoadingView, ErrorView, EmptyView)
│   ├── detalle/         # DetalleUiState, DetalleViewModel, DetalleScreen
│   ├── home/            # Pantalla principal (HomeScreen)
│   ├── navigation/      # Grafo de navegación (HolocronNavHost)
│   ├── peliculas/       # PeliculasUiState, PeliculasViewModel, PeliculasScreen
│   ├── personajes/      # PersonajesUiState, PersonajesViewModel, PersonajesScreen
│   └── theme/           # Tipografía, paleta de colores y tema Material 3
├── HolocronApp.kt       # Clase Application que inicializa el contenedor
└── MainActivity.kt      # Punto de entrada de la interfaz Compose


Stack Tecnológico
Lenguaje: Kotlin

Interfaz de Usuario: Jetpack Compose + Material Design 3

Navegación: Navigation Compose (NavHost con paso de argumentos tipados)

Red y Serialización: Retrofit 2 + Converter Gson

Asincronía: Kotlin Coroutines (viewModelScope, async, awaitAll)

Gestión de Estado: StateFlow y collectAsStateWithLifecycle()

Requisitos y Ejecución
Clonar el repositorio:

Bash
git clone <URL_DE_TU_REPOSITORIO>
Abrir la carpeta Holocron_Star_Wars en Android Studio (Ladybug o superior).

Esperar a que Gradle descargue las dependencias y sincronice el proyecto.

Ejecutar la aplicación en un emulador o dispositivo físico con Android 8.0 (API 26) o superior y conexión a Internet.

Documentación Complementaria del Taller
INVESTIGACION.md — Fundamentación teórica sobre arquitectura Android, UDF, gestión de estados reactivos, corrutinas y consumo de APIs REST.

EXPERIMENTOS.md — Bitácora de laboratorio con pruebas de red, paginación, manejo de errores sin conexión, ciclo de vida y concurrencia.


---

### Cómo crearlo rápido en Android Studio:
1. En el panel izquierdo, cambia la vista superior de **Android** a **Project**.
2. Haz clic derecho sobre la carpeta raíz **`Holocron_Star_Wars`** ➔ **New ➔ File** ➔ escribe **`README.md`**.
3. Pega el contenido, cambia `[Tu Nombre Completo]` y guarda.

¿Quieres que redactemos ahora **`EXPERIMENTOS.md`** (la guía paso a paso para llenar los 7 experime
