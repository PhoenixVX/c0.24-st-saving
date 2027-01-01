package io.github.phoenixvx.fixedsaving.mixin.level;

import com.mojang.minecraft.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

@Mixin(Level.class)
public class LevelMixin implements Serializable {
	@Unique(silent = true)
	private static final ObjectStreamField[] serialPersistentFields;

	static {
		Set<String> excluded = new HashSet<>(Collections.singletonList("particleEngine$13e306ae"));
		List<ObjectStreamField> fields = new ArrayList<>();

		for (Field f : Level.class.getDeclaredFields()) {
			int mods = f.getModifiers();
			if (!Modifier.isStatic(mods) && !Modifier.isTransient(mods) && !excluded.contains(f.getName())) {
				fields.add(new ObjectStreamField(f.getName(), f.getType()));
			}
		}
		serialPersistentFields = fields.toArray(new ObjectStreamField[0]);
	}
}
