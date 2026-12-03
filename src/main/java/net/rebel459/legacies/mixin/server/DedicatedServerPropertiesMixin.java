package net.rebel459.legacies.mixin.server;

import net.minecraft.server.dedicated.DedicatedServerProperties;
import net.minecraft.server.dedicated.Settings;
import net.rebel459.legacies.hardcore.impl.HardcoreSettings;
import net.rebel459.legacies.hardcore.impl.HardcoreServerProperties;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Properties;

@Mixin(DedicatedServerProperties.class)
public abstract class DedicatedServerPropertiesMixin extends Settings<DedicatedServerProperties> implements HardcoreServerProperties {

	@Shadow
	@Final
	public boolean hardcore;

	@Unique
	private boolean legacies$hardcoreTweaks;
	@Unique
	private boolean legacies$ultraHardcore;

	private DedicatedServerPropertiesMixin(Properties properties) {
		super(properties);
	}

	@Inject(method = "<init>", at = @At("RETURN"))
	private void legacies$readHardcoreOptions(Properties settings, CallbackInfo ci) {
		this.legacies$hardcoreTweaks = this.get(HARDCORE_TWEAKS_KEY, true);
		this.legacies$ultraHardcore = this.get(ULTRA_HARDCORE_KEY, false);
	}

	@Override
	public HardcoreSettings legacies$getHardcoreSettings() {
		return HardcoreSettings.ifHardcore(this.hardcore, this.legacies$hardcoreTweaks, this.legacies$ultraHardcore);
	}
}
