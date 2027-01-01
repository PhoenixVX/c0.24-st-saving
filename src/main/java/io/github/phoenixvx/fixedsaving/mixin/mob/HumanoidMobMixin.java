package io.github.phoenixvx.fixedsaving.mixin.mob;

import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.mob.HumanoidMob;
import com.mojang.minecraft.mob.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.ObjectStreamField;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

@Mixin(HumanoidMob.class)
public abstract class HumanoidMobMixin extends Mob {
	// Remove models from serializable output
	@Unique(silent = true)
	private static final ObjectStreamField[] serialPersistentFields;

	static {
		Set<String> excluded = new HashSet<>(Arrays.asList("f_84984652", "f_92434460", "humanoidModel"));
		List<ObjectStreamField> fields = new ArrayList<>();

		for (Field f : HumanoidMob.class.getDeclaredFields()) {
			int mods = f.getModifiers();
			if (!Modifier.isStatic(mods) && !Modifier.isTransient(mods) && !excluded.contains(f.getName())) {
				fields.add(new ObjectStreamField(f.getName(), f.getType()));
			}
		}
		serialPersistentFields = fields.toArray(new ObjectStreamField[0]);
	}

	// Dummy constructor
	public HumanoidMobMixin(Level level) {
		super(level);
	}
}
