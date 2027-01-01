package io.github.phoenixvx.fixedsaving.mixin.mob;

import com.mojang.minecraft.mob.ai.BasicAttackAI;
import io.github.phoenixvx.fixedsaving.mob.ai.AIDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(targets = "com.mojang.minecraft.mob.Creeper$1")
class CreeperAIMixin extends BasicAttackAI implements AIDuckInterface {
	@Unique(silent = true)
	private static final long serialVersionUID = -2523981573680831112L;
}
