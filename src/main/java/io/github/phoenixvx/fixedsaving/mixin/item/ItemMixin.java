package io.github.phoenixvx.fixedsaving.mixin.item;

import com.mojang.minecraft.Entity;
import com.mojang.minecraft.item.Item;
import com.mojang.minecraft.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Item.class)
public abstract class ItemMixin extends Entity {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;

	// Dummy constructor
	public ItemMixin(Level level) {
		super(level);
	}
}
