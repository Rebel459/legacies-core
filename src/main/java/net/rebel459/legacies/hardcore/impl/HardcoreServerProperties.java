package net.rebel459.legacies.hardcore.impl;

/**
 * Implemented on {@link net.minecraft.server.dedicated.DedicatedServerProperties} via mixin, backing the
 * {@code hardcore-tweaks} (default {@code true}) and {@code ultra-hardcore} (default {@code false}) keys.
 */
public interface HardcoreServerProperties {

	String HARDCORE_TWEAKS_KEY = "hardcore-tweaks";
	String ULTRA_HARDCORE_KEY = "ultra-hardcore";

	/** The options a newly generated world gets (none unless {@code hardcore=true}). */
	HardcoreSettings legacies$getHardcoreSettings();
}
