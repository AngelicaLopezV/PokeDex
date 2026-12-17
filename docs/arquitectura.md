# Arquitectura

## Patrón
Se utiliza una separación por capas inspirada en MVVM:

- UI: pantallas y componentes Compose.
- ViewModel: estados, eventos y coordinación de operaciones.
- Repository: decide cuándo consultar la API y cuándo leer la caché.
- Data: Retrofit, modelos de respuesta, Room, DAO y entidades.

## Flujo de datos
1. La pantalla observa el estado expuesto por el ViewModel.
2. El ViewModel solicita datos al repositorio.
3. El repositorio revisa Room.
4. Si no existe caché inicial, consulta PokéAPI.
5. Convierte las respuestas a entidades y las guarda en Room.
6. Room emite cambios y la interfaz se actualiza.

## Diagrama
```mermaid
flowchart TD
 A[Usuario] --> B[Interfaz Jetpack Compose]
 B --> C[PokemonViewModel]
 C --> D[PokemonRepository]
 D --> E[PokéAPI mediante Retrofit]
 D --> F[Room Database]
 F --> D
 D --> C
 C --> B
```

## Endpoints
- GET `/pokemon?limit=151`
- GET `/pokemon/{name}`
- GET `/type`

## Consideraciones
La carga de datos se ejecuta en corrutinas. La interfaz observa Flow desde Room. La persistencia permite consultar información previamente descargada sin conexión.
