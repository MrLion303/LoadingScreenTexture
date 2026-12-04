package com.negativestudios.loadingscreentexture.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraftforge.fml.ModList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Uses the image bundled inside this mod for the first loading-screen request.
 * Later resource reloads return to Minecraft's normal resource-pack lookup.
 */
@Mixin(targets = "net.minecraft.client.gui.screens.LoadingOverlay$LogoTexture")
public abstract class LogoTextureMixin extends SimpleTexture {
    private static final AtomicBoolean LOAD_BUNDLED_LOGO = new AtomicBoolean(true);

    protected LogoTextureMixin() {
        super(null);
    }

    /**
     * @author LoadingScreenTexture
     * @reason Forge's mod classloader does not expose this resource through
     * Class.getResourceAsStream. Resolve it through the owning ModFile instead.
     */
    @Overwrite
    protected TextureImage getTextureImage(ResourceManager resourceManager) {
        if (LOAD_BUNDLED_LOGO.compareAndSet(true, false)) {
            try {
                Path logoPath = ModList.get()
                    .getModFileById("loadingscreentexture")
                    .getFile()
                    .findResource(
                        "assets",
                        "loadingscreentexture",
                        "textures",
                        "gui",
                        "title",
                        "mojangstudios.png"
                    );

                if (logoPath == null || !Files.exists(logoPath)) {
                    return new TextureImage(new IOException(
                        "No se encontró mojangstudios.png dentro del JAR del mod."
                    ));
                }

                try (var input = Files.newInputStream(logoPath)) {
                    return new TextureImage(null, NativeImage.read(input));
                }
            } catch (IOException | RuntimeException exception) {
                return new TextureImage(new IOException(
                    "No se pudo cargar mojangstudios.png desde el archivo del mod.",
                    exception
                ));
            }
        }

        return super.getTextureImage(resourceManager);
    }
}
