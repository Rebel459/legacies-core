package net.rebel459.legacies;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import net.rebel459.legacies.hardcore.impl.HardcoreGameRules;
import net.rebel459.legacies.hardcore.impl.HardcoreState;
import net.rebel459.legacies.registry.LegaciesLoadRequirements;
import net.rebel459.legacies.registry.LegaciesAttachments;
import net.rebel459.legacies.registry.LegaciesGameRules;
import net.rebel459.legacies.worldgen.LegaciesBiomePlacement;
import net.rebel459.unified.api.core.UnifiedEvents;

public class Legacies implements ModInitializer {

	@Override
	public void onInitialize() {
        LegaciesBiomePlacement.init();
        LegaciesGameRules.init();
        LegaciesAttachments.init();
        LegaciesLoadRequirements.init();
        UnifiedEvents.Server.onStart(HardcoreGameRules::applyOnce);
        UnifiedEvents.Server.onStop(_ -> HardcoreState.reset());
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(Legacies.MOD_ID, path);
	}
	public static final String MOD_ID = "legacies";
}