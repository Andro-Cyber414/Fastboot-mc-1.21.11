package de.fastboot.mixin;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LoadingOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Der Mojang-Ladebildschirm hat zwei kuenstliche Wartezeiten:
 *  1. Das Logo wird mindestens ca. 1 Sekunde gezeigt (fadeIn).
 *  2. Nach dem Laden gibt es noch 1 Sekunde Ausblenden (fadeOut).
 * Beides wird hier uebersprungen. Der echte Ladevorgang bleibt unberuehrt.
 */
@Mixin(LoadingOverlay.class)
public abstract class LoadingOverlayMixin {

	@Shadow private long fadeInStart;
	@Shadow private long fadeOutStart;
	@Shadow @org.spongepowered.asm.mixin.Final private boolean fadeIn;

	@Inject(method = "render", at = @At("HEAD"))
	private void fastboot$skipFades(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
		// Mindest-Anzeigezeit des Logos ueberspringen: so tun, als lief das Fade-In schon lange
		if (this.fadeIn && this.fadeInStart == -1L) {
			this.fadeInStart = Util.getMillis() - 10_000L;
		}
		// Ausblenden sofort beenden, sobald der Ladevorgang fertig ist
		if (this.fadeOutStart > -1L) {
			this.fadeOutStart -= 1_000L;
		}
	}
}
