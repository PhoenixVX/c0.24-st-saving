package io.github.phoenixvx.fixedsaving.mixin.client.gui.screen;

import com.mojang.minecraft.client.gui.screen.GameMenuScreen;
import com.mojang.minecraft.client.gui.screen.Screen;
import com.mojang.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin extends Screen {
	@Inject(method = "init", at = @At("TAIL"))
	private void injectInit(CallbackInfo ci) {
		// Set ""Generate new level...", "Save level..", and "Load level.."
		// to be visible.
		((ButtonWidget) this.buttons.get(1)).active = true;
		((ButtonWidget) this.buttons.get(2)).active = true;
		((ButtonWidget) this.buttons.get(3)).active = true;
	}
}
