package io.github.phoenixvx.fixedsaving.mixin.mob;

import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.mob.Creeper;
import com.mojang.minecraft.mob.Mob;
import io.github.phoenixvx.fixedsaving.mob.MobDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Creeper.class)
public class CreeperMixin extends Mob {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;

	// Dummy constructor
	public CreeperMixin(Level level) {
		super(level);
	}

	@Inject(method = "<init>", at = @At("TAIL"))
	private void init(Level level, float x, float y, float z, CallbackInfo ci) {
		MobDuckInterface mob = (MobDuckInterface) this;
		mob.c0_24_st_saving$setModelName("creeper");
	}
}
