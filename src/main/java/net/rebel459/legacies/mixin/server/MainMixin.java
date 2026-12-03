package net.rebel459.legacies.mixin.server;

import net.minecraft.core.Registry;
import net.minecraft.server.Main;
import net.minecraft.server.WorldLoader;
import net.minecraft.server.dedicated.DedicatedServerSettings;
import net.minecraft.world.level.dimension.LevelStem;
import net.rebel459.legacies.hardcore.impl.HardcoreSettings;
import net.rebel459.legacies.hardcore.impl.HardcoreServerProperties;
import net.rebel459.legacies.hardcore.impl.HardcoreState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * A newly generated dedicated server world takes its hardcore options from server.properties.
 * This runs before the world's level data is constructed and before reloadable data (load requirements) loads.
 */
@Mixin(Main.class)
public abstract class MainMixin {

	@Inject(method = "createNewWorldData", at = @At("HEAD"))
	private static void legacies$applyHardcoreProperties(DedicatedServerSettings settings, WorldLoader.DataLoadContext context, Registry<LevelStem> datapackDimensions, boolean demoMode, boolean bonusChest, CallbackInfoReturnable<WorldLoader.DataLoadOutput<?>> cir) {
		HardcoreState.setActive(demoMode ? HardcoreSettings.NONE : ((HardcoreServerProperties) settings.getProperties()).legacies$getHardcoreSettings());
	}
}
