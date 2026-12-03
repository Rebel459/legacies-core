package net.rebel459.legacies.hardcore.impl;

/**
 * The Legacies hardcore options of a world. Both are always {@code false} for non-Hardcore worlds.
 *
 * @param hardcoreTweaks whether Hardcore Tweaks are enabled
 * @param ultraHardcore  whether Ultra-Hardcore (no natural health regeneration) is enabled
 */
public record HardcoreSettings(boolean hardcoreTweaks, boolean ultraHardcore) {

	public static final HardcoreSettings NONE = new HardcoreSettings(false, false);

	/** Applies the options only if the world is Hardcore. */
	public static HardcoreSettings ifHardcore(boolean hardcore, boolean hardcoreTweaks, boolean ultraHardcore) {
		return hardcore ? new HardcoreSettings(hardcoreTweaks, ultraHardcore) : NONE;
	}
}
