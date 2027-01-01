package io.github.phoenixvx.fixedsaving.mixin.client.gui.screen.level;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.minecraft.Minecraft;
import com.mojang.minecraft.client.gui.screen.Screen;
import com.mojang.minecraft.client.gui.screen.level.LoadLevelScreen;
import com.mojang.minecraft.level.Level;
import net.fabricmc.loader.api.FabricLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.io.*;
import java.nio.file.Path;

@Mixin(LoadLevelScreen.class)
public abstract class LoadLevelScreenMixin extends Screen {
	@SuppressWarnings("IOStreamConstructor")
	@WrapOperation(method = "run", at = @At(value = "NEW", target = "(Ljava/io/InputStream;)Ljava/io/InputStreamReader;"))
	private InputStreamReader wrapNewInputStreamReader(InputStream in, Operation<InputStreamReader> original) {
		try {
			File file = new File("levels", "levels.txt");
			if (!file.exists()) {
				File parentFile = file.getParentFile();
				if (!parentFile.exists()) {
					if (!parentFile.mkdirs()) {
						throw new IOException("Could not create levels directory!");
					}
				}
				if (!file.createNewFile()) {
					throw new IOException("Could not create levels.txt!");
				}

				// Write default world information
				try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
					writer.write("-;-;-;-;-;");
				}
			}
			return new InputStreamReader(new FileInputStream(file));
		} catch (IOException ignored) {
		}
		return original.call(in);
	}

	@Redirect(method = "selectLevel", at = @At(value = "INVOKE", target = "com/mojang/minecraft/Minecraft.loadLevel (Ljava/lang/String;I)Z"))
	private boolean redirectLevelStorageLoad(Minecraft instance, String username, int slot) {
		Path gameDir = FabricLoader.getInstance().getGameDir();
		Path levelsDir = gameDir.resolve("levels");
		Path inputFile = levelsDir.resolve("level" + slot + ".dat");
		try {
			Level level = instance.levelStorage.load(new FileInputStream(inputFile.toFile()));
			this.minecraft.setLevel(level);
			return true;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return false;
	}
}
