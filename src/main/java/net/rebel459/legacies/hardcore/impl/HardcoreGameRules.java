package net.rebel459.legacies.hardcore.impl;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.gamerules.GameRules;
import net.rebel459.legacies.hardcore.LegaciesHardcore;
import net.rebel459.legacies.registry.LegaciesGameRules;

/**
 * The hardcore options act through game rules, applied once:
 * <ul>
 *     <li>Hardcore Tweaks: {@code legacies:renewable_totems} = false</li>
 *     <li>Ultra-Hardcore: {@code natural_health_regeneration} = false</li>
 * </ul>
 * "Once" means the first start of a new world, or the first load of a Hardcore world from before the options existed.
 */
public final class HardcoreGameRules {

	private HardcoreGameRules() {
	}

	/** Runs on server start, before any player has joined. */
	public static void applyOnce(MinecraftServer server) {
		if (!(server.getWorldData() instanceof HardcoreSettingsHolder holder) || !holder.legacies$needsGameRules()) return;
		holder.legacies$setNeedsGameRules(false);

		HardcoreSettings settings = LegaciesHardcore.get(server);
		GameRules gameRules = server.getGameRules();
		if (settings.hardcoreTweaks()) {
			gameRules.set(LegaciesGameRules.RENEWABLE_TOTEMS.get(), false, server);
		}
		if (settings.ultraHardcore()) {
			gameRules.set(GameRules.NATURAL_HEALTH_REGENERATION, false, server);
		}
	}
}
