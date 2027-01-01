package io.github.phoenixvx.fixedsaving.mixin.item;

import com.mojang.minecraft.Entity;
import com.mojang.minecraft.item.Arrow;
import com.mojang.minecraft.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Arrow.class)
public abstract class ArrowMixin extends Entity {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;

	// Dummy constructor
	public ArrowMixin(Level level) {
		super(level);
	}
}
