package io.github.phoenixvx.fixedsaving.mixin.item;

import com.mojang.minecraft.Entity;
import com.mojang.minecraft.item.Sign;
import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.mob.Skeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.ObjectStreamField;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

@Mixin(Sign.class)
public abstract class SignMixin extends Entity {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;


	@Unique(silent = true)
	private static final ObjectStreamField[] serialPersistentFields;

	static {
		Set<String> excluded = new HashSet<>(Collections.singletonList("font"));
		List<ObjectStreamField> fields = new ArrayList<>();

		for (Field f : Skeleton.class.getDeclaredFields()) {
			int mods = f.getModifiers();
			if (!Modifier.isStatic(mods) && !Modifier.isTransient(mods) && !excluded.contains(f.getName())) {
				fields.add(new ObjectStreamField(f.getName(), f.getType()));
			}
		}
		serialPersistentFields = fields.toArray(new ObjectStreamField[0]);
	}

	// Dummy constructor
	public SignMixin(Level level) {
		super(level);
	}
}
