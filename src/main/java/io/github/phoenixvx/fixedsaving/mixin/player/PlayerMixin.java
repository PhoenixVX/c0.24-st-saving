package io.github.phoenixvx.fixedsaving.mixin.player;

import com.mojang.minecraft.client.entity.mob.player.Input;
import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.mob.Mob;
import com.mojang.minecraft.player.Player;
import io.github.phoenixvx.fixedsaving.mob.MobDuckInterface;
import io.github.phoenixvx.fixedsaving.player.PlayerDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.Serializable;

@Mixin(Player.class)
public class PlayerMixin extends Mob implements Serializable, PlayerDuckInterface {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;
	@Shadow
	private Input input;

	// Dummy constructor
	public PlayerMixin(Level level) {
		super(level);
	}

	@Inject(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/io/PrintStream;println(Ljava/lang/Object;)V"))
	private void init(Level level, Input input, CallbackInfo ci) {
		MobDuckInterface mob = (MobDuckInterface) this;
		mob.c0_24_st_saving$setModelName("humanoid");
	}

	@Override
	public void c0_24_st_saving$setInput(Input input) {
		this.input = input;
	}
}
