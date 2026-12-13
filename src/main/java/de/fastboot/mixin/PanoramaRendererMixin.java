package de.fastboot.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.PanoramaRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Zeichnet das drehende Titelbild-Panorama nicht mehr, sondern nur einen
 * dunklen Hintergrund. Spart GPU-Leistung im Hauptmenue.
 */
@Mixin(PanoramaRenderer.class)
public abstract class PanoramaRendererMixin {

	@Inject(method = "render", at = @At("HEAD"), cancellable = true)
	private void fastboot$noPanorama(GuiGraphics graphics, int width, int height, boolean rotate, CallbackInfo ci) {
		graphics.fill(0, 0, width, height, 0xFF141414);
		ci.cancel();
	}
}
