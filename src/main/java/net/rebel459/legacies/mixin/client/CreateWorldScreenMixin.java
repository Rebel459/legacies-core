package net.rebel459.legacies.mixin.client;

import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationContext;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.rebel459.legacies.hardcore.impl.HardcoreSettings;
import net.rebel459.legacies.hardcore.impl.HardcoreOptions;
import net.rebel459.legacies.hardcore.impl.HardcoreState;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.nio.file.Path;
import java.util.function.Consumer;

/**
 * The create world screen loads data packs when it opens, before the hardcore options are chosen. Because load
 * requirements depend on those options, the data packs are reloaded on "Create" if the chosen options differ
 * from the ones they were loaded with, then creation continues.
 */
@Mixin(CreateWorldScreen.class)
public abstract class CreateWorldScreenMixin {

	@Unique
	private static final Logger LEGACIES$LOGGER = LogUtils.getLogger();

	@Shadow
	@Final
	private WorldCreationUiState uiState;

	@Unique
	private boolean legacies$createAfterReload;

	@Shadow
	private void onCreate() {
		throw new AssertionError();
	}

	@Shadow
	private @Nullable Pair<Path, PackRepository> getDataPackSelectionSettings(WorldDataConfiguration dataConfiguration) {
		throw new AssertionError();
	}

	@Shadow
	private void applyNewPackConfig(PackRepository packRepository, WorldDataConfiguration newConfig, Consumer<WorldDataConfiguration> onAbort) {
		throw new AssertionError();
	}

	@Inject(method = "openCreateWorldScreen", at = @At("HEAD"))
	private static void legacies$resetHardcoreState(CallbackInfo ci) {
		HardcoreState.reset();
	}

	@Inject(method = "createFromExisting", at = @At("RETURN"))
	private static void legacies$restoreHardcoreOptions(Minecraft minecraft, Runnable onClose, LevelSettings levelSettings, WorldCreationContext worldCreationContext, @Nullable Path newDataPackDir, CallbackInfoReturnable<CreateWorldScreen> cir) {
		if (levelSettings.difficultySettings().hardcore()) {
			HardcoreOptions options = (HardcoreOptions) cir.getReturnValue().getUiState();
			HardcoreSettings original = HardcoreState.active();
			options.legacies$setHardcoreTweaksChecked(original.hardcoreTweaks());
			options.legacies$setUltraHardcoreChecked(original.ultraHardcore());
		}
	}

	@Inject(method = "onCreate", at = @At("HEAD"), cancellable = true)
	private void legacies$reloadForHardcoreOptions(CallbackInfo ci) {
		HardcoreSettings wanted = ((HardcoreOptions) this.uiState).legacies$getHardcoreSettings();
		HardcoreSettings previous = HardcoreState.active();
		if (wanted.equals(previous)) return;

		HardcoreState.setActive(wanted);
		WorldDataConfiguration dataConfiguration = this.uiState.getSettings().dataConfiguration();
		Pair<Path, PackRepository> packSettings = this.getDataPackSelectionSettings(dataConfiguration);
		if (packSettings == null) {
			LEGACIES$LOGGER.warn("Could not reload data packs for hardcore options; load requirements will update on next world load");
			return;
		}

		ci.cancel();
		this.legacies$createAfterReload = true;
		this.applyNewPackConfig(packSettings.getSecond(), dataConfiguration, config -> {
			// Reload failed and the user backed out
			this.legacies$createAfterReload = false;
			HardcoreState.setActive(previous);
			Minecraft.getInstance().setScreen((Screen) (Object) this);
		});
	}

	/** After a successful reload vanilla returns to this screen; continue creating the world. */
	@Inject(method = "init", at = @At("TAIL"))
	private void legacies$continueCreate(CallbackInfo ci) {
		if (this.legacies$createAfterReload) {
			this.legacies$createAfterReload = false;
			Minecraft.getInstance().schedule(this::onCreate);
		}
	}
}
