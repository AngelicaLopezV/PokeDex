# Investigación

## Introducción
Una Pokédex es un compendio digital de criaturas Pokémon. Esta práctica propone una aplicación móvil que permite consultar datos básicos y características de Pokémon de forma organizada.

## Planteamiento
Consultar manualmente información de múltiples Pokémon puede ser lento. Una aplicación móvil con búsqueda, filtros y fichas individuales facilita localizar y comparar información.

## Objetivo general
Diseñar e implementar una aplicación móvil PokeDex para Android que consulte, filtre y presente información de Pokémon mediante una interfaz moderna.

## Objetivos específicos
- Investigar la API pública PokéAPI.
- Diseñar la arquitectura y las pantallas.
- Implementar búsqueda por nombre y número.
- Implementar un selector de tipos obtenido del servidor.
- Almacenar respuestas en caché local.
- Permitir actualizar los datos.
- Evaluar la aplicación en un emulador Android.

## Tecnologías
- Kotlin: lenguaje de programación.
- Android Studio: entorno de desarrollo.
- Jetpack Compose: construcción declarativa de interfaces.
- Material 3: componentes y sistema visual.
- Retrofit: comunicación HTTP con PokéAPI.
- Room: persistencia local.
- Coil: carga de imágenes.
- Coroutines y Flow: operaciones asíncronas y observación de datos.

## Fuente de datos
PokéAPI ofrece endpoints REST. Se utiliza `https://pokeapi.co/api/v2/pokemon?limit=151` para obtener el listado, `/pokemon/{id-o-nombre}` para detalles y `/type` para los tipos.

## Alcance
La primera versión consulta los primeros 151 Pokémon. La aplicación presenta nombre, número, imagen, tipos, altura, peso, habilidades y estadísticas.
