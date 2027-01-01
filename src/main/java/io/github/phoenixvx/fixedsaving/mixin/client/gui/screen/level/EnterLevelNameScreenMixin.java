package io.github.phoenixvx.fixedsaving.mixin.client.gui.screen.level;

import com.mojang.minecraft.client.gui.screen.Screen;
import com.mojang.minecraft.client.gui.screen.level.EnterLevelNameScreen;
import com.mojang.minecraft.level.Level;
import com.mojang.minecraft.level.storage.LevelStorage;
import net.fabricmc.loader.api.FabricLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

@Mixin(EnterLevelNameScreen.class)
public class EnterLevelNameScreenMixin extends Screen {
	@Redirect(method = "buttonClicked", at = @At(value = "INVOKE", target = "com/mojang/minecraft/level/storage/LevelStorage.save (Lcom/mojang/minecraft/level/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Z"))
	private boolean redirectLevelStorageSave(LevelStorage instance, Level level, String hostAddress, String username, String id, String name, int slot) {
		Path gameDir = FabricLoader.getInstance().getGameDir();
		Path levelsDir = gameDir.resolve("levels");
		Path levelsTXT = levelsDir.resolve("levels.txt");
		Path outputFile = levelsDir.resolve("level" + slot + ".dat");
		try {
			// Save level
			LevelStorage.save(level, new FileOutputStream(outputFile.toFile()));

			String[] levels = new String[5];
			try (BufferedReader reader = Files.newBufferedReader(levelsTXT)) {
				levels = reader.readLine().split(";", 5);
			} catch (IOException ignored) {
			}

			// Write level to levels.txt
			try (BufferedWriter writer = Files.newBufferedWriter(levelsTXT)) {
				for (int j = 0; j < 5; j++) {
					String levelName = levels[j];
					if (j == slot) {
						levelName = name;
					}
					writer.write(levelName + ";");
				}
			} catch (IOException e) {
				throw new RuntimeException(e);
			}

			return true;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return false;
		}
	}
}
