package net.rebel459.legacies.hardcore.impl;

/** Implemented on {@link net.minecraft.client.gui.screens.worldselection.WorldCreationUiState} via mixin. */
public interface HardcoreOptions {

	boolean legacies$isHardcoreTweaksChecked();

	void legacies$setHardcoreTweaksChecked(boolean checked);

	boolean legacies$isUltraHardcoreChecked();

	void legacies$setUltraHardcoreChecked(boolean checked);

	/** The checkbox values, applied only if Hardcore is selected. */
	HardcoreSettings legacies$getHardcoreSettings();
}
