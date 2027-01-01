package io.github.phoenixvx.fixedsaving.mixin.player;

import com.mojang.minecraft.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.Serializable;

@Mixin(Inventory.class)
public class InventoryMixin implements Serializable {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;
}
