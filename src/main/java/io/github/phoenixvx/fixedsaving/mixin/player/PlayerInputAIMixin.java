package io.github.phoenixvx.fixedsaving.mixin.player;

import com.mojang.minecraft.mob.ai.BasicAI;
import io.github.phoenixvx.fixedsaving.mob.ai.AIDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(targets = "com.mojang.minecraft.player.Player$1")
public class PlayerInputAIMixin extends BasicAI implements AIDuckInterface {
	@Unique(silent = true)
	private static final long serialVersionUID = -5141891085410515807L;
}
