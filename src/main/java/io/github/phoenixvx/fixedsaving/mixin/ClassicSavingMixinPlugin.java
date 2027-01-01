package io.github.phoenixvx.fixedsaving.mixin;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public class ClassicSavingMixinPlugin implements IMixinConfigPlugin {
	private static void addPlayerOuterReference(ClassNode targetClass) {
		final String owner = "com/mojang/minecraft/player/Player$1";
		final String fieldName = "this$0";
		final String fieldDesc = "Lcom/mojang/minecraft/player/Player;";

		boolean hasField = false;
		for (FieldNode field : targetClass.fields) {
			if (fieldName.equals(field.name)) {
				hasField = true;
				break;
			}
		}
		if (!hasField) {
			targetClass.fields.add(new FieldNode(
				Opcodes.ACC_FINAL | Opcodes.ACC_SYNTHETIC,
				fieldName,
				fieldDesc,
				null,
				null
			));
		}

		for (MethodNode method : targetClass.methods) {
			if ("<init>".equals(method.name)
				&& "(Lcom/mojang/minecraft/player/Player;Lcom/mojang/minecraft/client/entity/mob/player/Input;)V".equals(method.desc)) {

				for (AbstractInsnNode insn : method.instructions) {
					if (insn.getOpcode() == Opcodes.RETURN) {
						InsnList assign = new InsnList();
						assign.add(new VarInsnNode(Opcodes.ALOAD, 0));
						assign.add(new VarInsnNode(Opcodes.ALOAD, 1));
						assign.add(new FieldInsnNode(Opcodes.PUTFIELD, owner, fieldName, fieldDesc));

						method.instructions.insertBefore(insn, assign);
						break;
					}
				}
			}
		}
	}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
		if ("com.mojang.minecraft.mob.HumanoidMob".equals(targetClassName) ||
			"com.mojang.minecraft.mob.Pig".equals(targetClassName)) {
			for (FieldNode field : targetClass.fields) {
				if ("serialVersionUID".equals(field.name) || field.desc.endsWith("J")) {
					field.value = 0L;
				}
			}
		}

//		if ("com.mojang.minecraft.mob.Creeper$1".equals(targetClassName)) {
//			FieldNode field = new FieldNode(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL, "serialVersionUID", "J", null, -3968163321262100773L);
//			targetClass.fields.add(field);
//		}

		if ("com.mojang.minecraft.player.Player".equals(targetClassName)) {
			for (FieldNode field : targetClass.fields) {
				if ("input".equals(field.name) || field.desc.endsWith("Lcom/mojang/minecraft/client/entity/mob/player/Input;")) {
					field.access |= Opcodes.ACC_TRANSIENT;
				}
			}
		}

		if ("com.mojang.minecraft.player.Player$1".equals(targetClassName)) {
			for (FieldNode field : targetClass.fields) {
				if ("f_63584257".equals(field.name)) {
					field.access |= Opcodes.ACC_TRANSIENT;
				}
			}
			addPlayerOuterReference(targetClass);
		}
	}
}
