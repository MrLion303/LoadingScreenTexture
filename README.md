# LoadingScreenTexture

Mod cliente para Minecraft Java 1.20.1 con Forge 47.4.18 o superior.

## Logo durante el arranque

La imagen personalizada se mantiene en la raíz del proyecto:

`texture/mojangstudios.png`

Gradle la empaqueta en el namespace propio del mod:

`assets/loadingscreentexture/textures/gui/title/mojangstudios.png`

Durante la primera solicitud de la textura del logo de Mojang, el mod carga directamente esa imagen incluida. Esto evita que el logo vanilla oculte el recurso personalizado mientras Forge prepara los resource packs.

## Recargas posteriores

Después de esa primera carga, el mod delega en el método original de Minecraft. Por tanto, al cambiar de resource pack o pulsar **F3 + T**, Minecraft vuelve a resolver el logo mediante el resource manager activo y puede mostrar la textura del pack seleccionado.

El procesamiento de la imagen sigue utilizando `SimpleTexture.TextureImage.load`, conservando el manejo nativo de transparencia y metadatos.

## Compilar y descargar

1. Abre **Actions** en el repositorio.
2. Selecciona la ejecución completada de **Compilar mod Forge 1.20.1**.
3. Descarga el artefacto `LoadingScreenTexture-Forge-1.20.1`.
4. Coloca el JAR en la carpeta `mods` de tu instancia Forge 1.20.1.

La compilación verifica el empaquetado y el Mixin. La comprobación final de comportamiento requiere iniciar Minecraft y probar tanto el arranque en frío como una recarga F3 + T.
