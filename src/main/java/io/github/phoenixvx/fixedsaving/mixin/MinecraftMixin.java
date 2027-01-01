package io.github.phoenixvx.fixedsaving.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.minecraft.Minecraft;
import com.mojang.minecraft.client.entity.mob.player.Input;
import com.mojang.minecraft.client.entity.mob.player.KeyboardInput;
import com.mojang.minecraft.client.options.GameOptions;
import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.player.Player;
import io.github.phoenixvx.fixedsaving.player.PlayerDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Minecraft.class)
public class MinecraftMixin {
	@Shadow
	public GameOptions options;

	@Shadow
	public Player player;

	@Redirect(method = "setLevel", at = @At(value = "INVOKE", target = "Ljava/lang/String;endsWith(Ljava/lang/String;)Z"))
	private boolean redirectMinecraftHostCheck(String instance, String suffix) {
		return true;
	}

	@WrapOperation(method = "setLevel", at = @At(value = "NEW", target = "(Lcom/mojang/minecraft/level/Level;Lcom/mojang/minecraft/client/entity/mob/player/Input;)Lcom/mojang/minecraft/player/Player;"))
	private Player youSuckNotch(Level level, Input originalInput, Operation<Player> original) {
		KeyboardInput input = new KeyboardInput(this.options);
		this.player = new Player(level, input);
		((PlayerDuckInterface) this.player).c0_24_st_saving$setInput(input);
		return this.player;
	}
}
