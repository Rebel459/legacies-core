package net.rebel459.legacies.hardcore;

import net.minecraft.server.MinecraftServer;
import net.rebel459.legacies.hardcore.impl.HardcoreSettings;
import net.rebel459.legacies.hardcore.impl.HardcoreSettingsHolder;
import net.rebel459.legacies.hardcore.impl.HardcoreState;
import org.jspecify.annotations.Nullable;

public final class LegaciesHardcore {

	private LegaciesHardcore() {
	}

	public static HardcoreSettings get() {
		return HardcoreState.active();
	}

	public static HardcoreSettings get(@Nullable MinecraftServer server) {
		if (server != null && server.getWorldData() instanceof HardcoreSettingsHolder holder) {
			return holder.legacies$getHardcoreSettings();
		}
		return HardcoreState.active();
	}
}
