package io.github.phoenixvx.fixedsaving.mixin.mob.ai;

import com.mojang.minecraft.mob.ai.AI;
import io.github.phoenixvx.fixedsaving.mob.ai.AIDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AI.class)
public class AIMixin implements AIDuckInterface {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;
}
