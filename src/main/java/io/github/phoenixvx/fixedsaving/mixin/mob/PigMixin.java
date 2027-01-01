package io.github.phoenixvx.fixedsaving.mixin.mob;

import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.mob.Pig;
import com.mojang.minecraft.mob.QuadrupedMob;
import io.github.phoenixvx.fixedsaving.mob.MobDuckInterface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.ObjectStreamField;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

@Mixin(Pig.class)
public class PigMixin extends QuadrupedMob {
	@Unique(silent = true)
	private static final ObjectStreamField[] serialPersistentFields;

	static {
		Set<String> excluded = new HashSet<>(Collections.singletonList("f_73624210"));
		List<ObjectStreamField> fields = new ArrayList<>();

		for (Field f : Pig.class.getDeclaredFields()) {
			int mods = f.getModifiers();
			if (!Modifier.isStatic(mods) && !Modifier.isTransient(mods) && !excluded.contains(f.getName())) {
				fields.add(new ObjectStreamField(f.getName(), f.getType()));
			}
		}
		serialPersistentFields = fields.toArray(new ObjectStreamField[0]);
	}

	// Dummy constructor
	public PigMixin(Level level, float x, float y, float z) {
		super(level, x, y, z);
	}

	@Inject(method = "<init>", at = @At("TAIL"))
	private void init(Level level, float x, float y, float z, CallbackInfo ci) {
		MobDuckInterface mob = (MobDuckInterface) this;
		mob.c0_24_st_saving$setModelName("pig");
	}
}
