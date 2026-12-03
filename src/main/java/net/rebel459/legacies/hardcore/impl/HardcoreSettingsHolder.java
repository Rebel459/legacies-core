package net.rebel459.legacies.hardcore.impl;

/** Implemented on {@link net.minecraft.world.level.storage.PrimaryLevelData} (level.dat) via mixin. */
public interface HardcoreSettingsHolder {

	HardcoreSettings legacies$getHardcoreSettings();

	void legacies$setHardcoreSettings(HardcoreSettings settings);

	/**
	 * {@code true} until the hardcore options' game rules have been applied: set for newly created worlds, and for
	 * Hardcore worlds loaded from a level.dat that predates the options (which get the Hardcore defaults: Tweaks on,
	 * Ultra-Hardcore off). Not saved.
	 */
	boolean legacies$needsGameRules();

	void legacies$setNeedsGameRules(boolean needsGameRules);
}
