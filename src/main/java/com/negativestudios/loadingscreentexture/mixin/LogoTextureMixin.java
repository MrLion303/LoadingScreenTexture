package com.negativestudios.loadingscreentexture.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.client.renderer.texture.SimpleTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Uses the image bundled inside this mod for the first loading-screen request.
 * Later resource reloads return to Minecraft's normal resource-pack lookup.
 */
@Mixin(targets = "net.minecraft.client.gui.screens.LoadingOverlay$LogoTexture")
public abstract class LogoTextureMixin extends SimpleTexture {
    private static final AtomicBoolean LOAD_BUNDLED_LOGO = new AtomicBoolean(true);
    private static final String BUNDLED_LOGO_PATH =
        "/assets/loadingscreentexture/textures/gui/title/mojangstudios.png";

    protected LogoTextureMixin() {
        super(null);
    }

    /**
     * @author LoadingScreenTexture
     * @reason The initial loading ResourceManager may not expose mod resources yet.
     * Read the bundled image directly from the mod JAR for the first request.
     */
    @Overwrite
    protected TextureImage getTextureImage(ResourceManager resourceManager) {
        if (LOAD_BUNDLED_LOGO.compareAndSet(true, false)) {
            try (InputStream input = LogoTextureMixin.class.getResourceAsStream(BUNDLED_LOGO_PATH)) {
                if (input == null) {
                    return new TextureImage(new IOException(
                        "No se encontró la imagen incluida: " + BUNDLED_LOGO_PATH
                    ));
                }

                return new TextureImage(null, NativeImage.read(input));
            } catch (IOException exception) {
                return new TextureImage(exception);
            }
        }

        return super.getTextureImage(resourceManager);
    }
}
