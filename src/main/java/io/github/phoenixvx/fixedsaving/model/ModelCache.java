package io.github.phoenixvx.fixedsaving.model;

import com.mojang.minecraft.client.render.model.Model;
import com.mojang.minecraft.client.render.model.entity.*;

public class ModelCache {
	private final MobModel humanoidModel = new MobModel(0.0F);
	private final MobModel humanoidArmorModel = new MobModel(1.0F);
	private final CreeperModel creeperModel = new CreeperModel();
	private final SkeletonModel skeletonModel = new SkeletonModel();
	private final ZombieModel zombieModel = new ZombieModel();
	private final QuadrupedModel quadrupedModel = new QuadrupedModel();

	public Model getModel(String name) {
		return name.equals("humanoid") ? this.humanoidModel
			: (name.equals("humanoid.armor") ? this.humanoidArmorModel
			: (name.equals("creeper") ? this.creeperModel
			: (name.equals("skeleton") ? this.skeletonModel
			: (name.equals("zombie") ? this.zombieModel
			: (name.equals("pig") ? this.quadrupedModel : null)))));
	}
}
