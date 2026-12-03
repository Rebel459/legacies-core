package net.rebel459.legacies.registry;

import net.rebel459.legacies.Legacies;
import net.rebel459.legacies.hardcore.LegaciesHardcore;
import net.rebel459.unified.api.codec.ExtensibleCodec;
import net.rebel459.unified.api.codec.ExtensibleCodecs;

/**
 * Unified load requirements:
 * <ul>
 *     <li>{@code "load_requirement": "legacies:hardcore_tweaks"} passes when Hardcore Tweaks are enabled</li>
 *     <li>{@code "load_requirement": "legacies:ultra_hardcore"} passes when Ultra-Hardcore is enabled</li>
 * </ul>
 * Use {@code .create()} on these for datagen.
 */
public final class LegaciesLoadRequirements {

	public static final ExtensibleCodec.Simple<Boolean> HARDCORE_TWEAKS = ExtensibleCodecs.LOAD_REQUIREMENT.register(
			Legacies.id("hardcore_tweaks"),
			LegaciesHardcore.get()::hardcoreTweaks
	);

	public static final ExtensibleCodec.Simple<Boolean> ULTRA_HARDCORE = ExtensibleCodecs.LOAD_REQUIREMENT.register(
			Legacies.id("ultra_hardcore"),
			LegaciesHardcore.get()::ultraHardcore
	);

	private LegaciesLoadRequirements() {
	}

	public static void init() {
	}
}
