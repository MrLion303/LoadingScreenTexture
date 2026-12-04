# LoadingScreenTexture

Mod cliente para Minecraft Java 1.20.1 con Minecraft Forge **47.4.18 o superior** de la rama compatible con 1.20.1.

El mod incluye una textura de respaldo para el logo de Mojang Studios que aparece durante la carga inicial de Forge. La imagen se incluye como recurso vanilla, por lo que Minecraft conserva el procesamiento nativo de la transparencia.

## Imagen de respaldo

La imagen original del respaldo se mantiene en una única ubicación dentro del proyecto:

`texture/mojangstudios.png`

Durante `processResources`, Gradle la copia dentro del JAR a esta ruta:

`assets/minecraft/textures/gui/title/mojangstudios.png`

Así queda disponible como recurso base al iniciar el juego. El recurso forma parte de los recursos del mod y puede ser sobrescrito por un resource pack que tenga prioridad superior.

## Resource packs

Los resource packs pueden seguir usando la misma ruta:

`assets/minecraft/textures/gui/title/mojangstudios.png`

Cuando un resource pack activo proporciona esa textura, su imagen tiene prioridad sobre la imagen de respaldo incluida por el mod. Al cambiar de pack o recargar recursos con **F3 + T**, Minecraft vuelve a resolver la textura desde el resource manager activo.

No se reemplaza el método interno `LoadingOverlay$LogoTexture.getTextureImage`; se conserva el procesamiento nativo de Minecraft para evitar que la transparencia se convierta en un bloque magenta opaco.

## Compilar y descargar

1. Abre la pestaña **Actions** del repositorio.
2. Abre la ejecución completada de **Compilar mod Forge 1.20.1**.
3. Descarga el artefacto `LoadingScreenTexture-Forge-1.20.1`.
4. Coloca el JAR en la carpeta `mods` de una instancia Forge 1.20.1.

La compilación confirma que el recurso está incluido en el JAR. La comprobación visual definitiva debe hacerse dentro de Minecraft con el resource pack que se utiliza normalmente.
