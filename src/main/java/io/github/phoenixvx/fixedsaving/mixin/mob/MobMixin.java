package io.github.phoenixvx.fixedsaving.mixin.mob;

import com.mojang.minecraft.Entity;
import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.mob.Mob;
import io.github.phoenixvx.fixedsaving.mob.MobDuckInterface;
import io.github.phoenixvx.fixedsaving.model.ModelCache;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.ObjectStreamField;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

@Mixin(Mob.class)
public abstract class MobMixin extends Entity implements MobDuckInterface {
	@Unique(silent = true)
	private static final long serialVersionUID = 0L;

	@Unique(silent = true)
	private static final ObjectStreamField[] serialPersistentFields;
	@Unique
	private static ModelCache modelCache = null;

	static {
		Set<String> excluded = new HashSet<>(Collections.singletonList("model"));
		List<ObjectStreamField> fields = new ArrayList<>();

		for (Field f : Mob.class.getDeclaredFields()) {
			int mods = f.getModifiers();
			if (!Modifier.isStatic(mods) && !Modifier.isTransient(mods) && !excluded.contains(f.getName())) {
				fields.add(new ObjectStreamField(f.getName(), f.getType()));
			}
		}
		serialPersistentFields = fields.toArray(new ObjectStreamField[0]);
	}

	@Unique
	private String modelName = null;

	// Dummy constructor
	public MobMixin(Level level) {
		super(level);
	}

	@Override
	public void c0_24_st_saving$setModelName(String modelName) {
		this.modelName = modelName;
	}

	@Override
	public String c0_24_st_saving$getModelName() {
		return this.modelName;
	}

	@Override
	public void c0_24_st_saving$setModelCache(ModelCache modelCache) {
		MobMixin.modelCache = modelCache;
	}

	@Override
	public ModelCache c0_24_st_saving$getModelCache() {
		return modelCache;
	}
}
