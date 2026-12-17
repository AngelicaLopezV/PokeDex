# Propuestas de mejora implementadas

## 1. Mejora de interfaz
Se construyó la interfaz con Jetpack Compose y Material 3. Se utilizaron tarjetas, campos de búsqueda, selector desplegable, jerarquía tipográfica y colores del tema. El tema claro/oscuro sigue la configuración del sistema.

## 2. Filtrado de búsquedas y llenado del selector
La búsqueda filtra por nombre o número. El selector consulta `/type` en PokéAPI y presenta los tipos disponibles. La selección filtra localmente los registros almacenados.

## 3. Caché y actualización
Room almacena los detalles recibidos del servidor. La app observa la tabla local y muestra los datos guardados al volver a abrirla. El botón de actualización vuelve a consultar la API y reemplaza los registros por su versión más reciente.

## Pruebas sugeridas
- Buscar `pikachu`.
- Buscar el número `25`.
- Elegir el tipo `fire`.
- Abrir una ficha y verificar estadísticas.
- Cargar la aplicación con internet y después activar modo avión para comprobar los registros almacenados.
- Presionar actualizar con conexión y comprobar el mensaje de resultado.

## Limitaciones conocidas
- Se consulta inicialmente la primera generación (151 Pokémon).
- Los favoritos se conservan solo durante la sesión.
- Las imágenes dependen de la disponibilidad de conexión o caché de Coil.
- El detalle remoto que no esté en la caché requiere conexión.
