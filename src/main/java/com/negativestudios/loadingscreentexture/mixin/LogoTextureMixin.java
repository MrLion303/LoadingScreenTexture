package com.negativestudios.loadingscreentexture.mixin;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.client.renderer.texture.SimpleTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Uses the logo bundled with this mod for the first loading-screen texture
 * request. Later resource reloads use Minecraft's normal resource-pack lookup.
 */
@Mixin(targets = "net.minecraft.client.gui.screens.LoadingOverlay$LogoTexture")
public abstract class LogoTextureMixin extends SimpleTexture {
    private static final AtomicBoolean LOAD_BUNDLED_LOGO = new AtomicBoolean(true);

    protected LogoTextureMixin() {
        super(null);
    }

    /**
     * @author LoadingScreenTexture
     * @reason The selected resource pack is not necessarily available during
     * the first Forge loading screen. Use the bundled image once, then let
     * Minecraft resolve the active resource pack on every later reload.
     */
    @Overwrite
    protected TextureImage getTextureImage(ResourceManager resourceManager) {
        if (LOAD_BUNDLED_LOGO.compareAndSet(true, false)) {
            ResourceLocation bundledLogo = new ResourceLocation(
                "loadingscreentexture",
                "textures/gui/title/mojangstudios.png"
            );
            return TextureImage.load(resourceManager, bundledLogo);
        }

        return super.getTextureImage(resourceManager);
    }
}
