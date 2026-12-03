package net.rebel459.legacies.hardcore.impl;

/**
 * Internal: hardcore options of the world currently loaded (or being loaded/created) on this game instance.
 * <p>
 * Set when level.dat is parsed, when a new world's options are chosen (create world screen or server.properties),
 * and reset when the server stops. It must be correct before data packs load, since load requirements read it.
 */
public final class HardcoreState {

	private static volatile HardcoreSettings active = HardcoreSettings.NONE;

	private HardcoreState() {
	}

	public static HardcoreSettings active() {
		return active;
	}

	public static void setActive(HardcoreSettings settings) {
		active = settings;
	}

	public static void reset() {
		active = HardcoreSettings.NONE;
	}
}
