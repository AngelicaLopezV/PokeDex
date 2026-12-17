# PokeDex

Aplicación Android desarrollada con Kotlin, Jetpack Compose y Material 3. Consulta información de Pokémon mediante PokéAPI y almacena los datos recibidos en una base de datos Room para permitir la consulta posterior sin conexión.

## Requisitos
- Android Studio reciente
- JDK 17
- Android SDK 35
- Emulador Android API 24 o superior

## Cómo ejecutar
1. Descomprime el proyecto.
2. Android Studio → Open → selecciona la carpeta `PokeDex`.
3. Espera la sincronización de Gradle.
4. Inicia un emulador.
5. Presiona Run.

## Funcionalidades
- Consulta de los primeros 151 Pokémon.
- Búsqueda por nombre o número.
- Filtro mediante selector desplegable de tipos obtenido de PokéAPI.
- Vista de detalle con imagen, altura, peso, estadísticas y habilidades.
- Caché local con Room.
- Botón para actualizar datos.
- Favoritos durante la sesión.
- Tema Material 3 que sigue el modo claro/oscuro del sistema.

## API
https://pokeapi.co/

## Mejoras implementadas
1. Interfaz rediseñada con Material 3 y componentes Compose.
2. Búsqueda local y selector de tipo alimentado por el endpoint `/type`.
3. Caché local Room y actualización manual desde el servidor.

## Nota
La caché persiste los datos de Pokémon. La lista de favoritos de esta versión es temporal y se reinicia al cerrar la aplicación. Las capturas de emulador de la entrega deben obtenerse ejecutando la app en Android Studio; no se incluyen capturas simuladas.
