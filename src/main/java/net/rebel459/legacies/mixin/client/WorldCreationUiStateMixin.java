package net.rebel459.legacies.mixin.client;

import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.rebel459.legacies.hardcore.impl.HardcoreSettings;
import net.rebel459.legacies.hardcore.impl.HardcoreOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldCreationUiState.class)
public abstract class WorldCreationUiStateMixin implements HardcoreOptions {

	@Unique
	private boolean legacies$hardcoreTweaks = true;
	@Unique
	private boolean legacies$ultraHardcore = false;

	@Shadow
	public abstract boolean isHardcore();

	@Shadow
	public abstract void onChanged();

	@Inject(method = "setGameMode", at = @At("HEAD"))
	private void legacies$resetHardcoreOptions(WorldCreationUiState.SelectedGameMode gameMode, CallbackInfo ci) {
		if (gameMode != WorldCreationUiState.SelectedGameMode.HARDCORE) {
			this.legacies$hardcoreTweaks = true;
			this.legacies$ultraHardcore = false;
		}
	}

	@Override
	public boolean legacies$isHardcoreTweaksChecked() {
		return this.legacies$hardcoreTweaks;
	}

	@Override
	public void legacies$setHardcoreTweaksChecked(boolean checked) {
		this.legacies$hardcoreTweaks = checked;
		this.onChanged();
	}

	@Override
	public boolean legacies$isUltraHardcoreChecked() {
		return this.legacies$ultraHardcore;
	}

	@Override
	public void legacies$setUltraHardcoreChecked(boolean checked) {
		this.legacies$ultraHardcore = checked;
		this.onChanged();
	}

	@Override
	public HardcoreSettings legacies$getHardcoreSettings() {
		return HardcoreSettings.ifHardcore(this.isHardcore(), this.legacies$hardcoreTweaks, this.legacies$ultraHardcore);
	}
}
