package io.github.phoenixvx.fixedsaving.mixin.level;

import com.mojang.minecraft.level.BlockMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.Serializable;

@Mixin(BlockMap.class)
public class BlockMapMixin implements Serializable {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;

	@Mixin(targets = "com/mojang/minecraft/level/BlockMap$Slot")
	public static class SlotMixin implements Serializable {
		@Unique(silent = true)
		private static final long serialVersionUID = 0L;
	}
}
