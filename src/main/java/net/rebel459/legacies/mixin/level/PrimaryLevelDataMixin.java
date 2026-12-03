package net.rebel459.legacies.mixin.level;

import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.rebel459.legacies.hardcore.impl.HardcoreSettings;
import net.rebel459.legacies.hardcore.impl.HardcoreSettingsHolder;
import net.rebel459.legacies.hardcore.impl.HardcoreState;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

/**
 * Stores the Legacies hardcore options in level.dat.
 */
@Mixin(PrimaryLevelData.class)
public abstract class PrimaryLevelDataMixin implements HardcoreSettingsHolder {

	@Unique
	private static final String HARDCORE_TWEAKS_TAG = "legacies_hardcore_tweaks";
	@Unique
	private static final String ULTRA_HARDCORE_TAG = "legacies_ultra_hardcore";

	@Unique
	private HardcoreSettings legacies$hardcoreSettings = HardcoreSettings.NONE;
	@Unique
	private boolean legacies$needsGameRules;

	/** New worlds take the options chosen for them (create world screen / server.properties). */
	@Inject(
			method = "<init>(Lnet/minecraft/world/level/LevelSettings;Lnet/minecraft/world/level/storage/PrimaryLevelData$SpecialWorldProperty;Lcom/mojang/serialization/Lifecycle;)V",
			at = @At("RETURN")
	)
	private void legacies$initNewWorld(LevelSettings levelSettings, PrimaryLevelData.SpecialWorldProperty specialWorldProperty, Lifecycle lifecycle, CallbackInfo ci) {
		HardcoreSettings active = HardcoreState.active();
		this.legacies$hardcoreSettings = HardcoreSettings.ifHardcore(levelSettings.difficultySettings().hardcore(), active.hardcoreTweaks(), active.ultraHardcore());
		this.legacies$needsGameRules = true;
	}

	/**
	 * Existing worlds: read the options and make them active before data packs load.
	 * A missing field means the world predates the options, so Hardcore Tweaks takes its default (on).
	 */
	@Inject(method = "parse", at = @At("RETURN"))
	private static <T> void legacies$readHardcoreSettings(Dynamic<T> input, LevelSettings settings, PrimaryLevelData.SpecialWorldProperty specialWorldProperty, Lifecycle lifecycle, CallbackInfoReturnable<PrimaryLevelData> cir) {
		boolean hardcore = settings.difficultySettings().hardcore();
		HardcoreSettings hardcoreSettings = HardcoreSettings.ifHardcore(
				hardcore,
				input.get(HARDCORE_TWEAKS_TAG).asBoolean(true),
				input.get(ULTRA_HARDCORE_TAG).asBoolean(false)
		);
		HardcoreSettingsHolder holder = (HardcoreSettingsHolder) cir.getReturnValue();
		holder.legacies$setHardcoreSettings(hardcoreSettings);
		holder.legacies$setNeedsGameRules(hardcore && input.get(HARDCORE_TWEAKS_TAG).result().isEmpty());
		HardcoreState.setActive(hardcoreSettings);
	}

	@Inject(method = "setTagData", at = @At("TAIL"))
	private void legacies$writeHardcoreSettings(CompoundTag tag, @Nullable UUID singlePlayerUUID, CallbackInfo ci) {
		tag.putBoolean(HARDCORE_TWEAKS_TAG, this.legacies$hardcoreSettings.hardcoreTweaks());
		tag.putBoolean(ULTRA_HARDCORE_TAG, this.legacies$hardcoreSettings.ultraHardcore());
	}

	@Override
	public HardcoreSettings legacies$getHardcoreSettings() {
		return this.legacies$hardcoreSettings;
	}

	@Override
	public void legacies$setHardcoreSettings(HardcoreSettings settings) {
		this.legacies$hardcoreSettings = settings;
	}

	@Override
	public boolean legacies$needsGameRules() {
		return this.legacies$needsGameRules;
	}

	@Override
	public void legacies$setNeedsGameRules(boolean needsGameRules) {
		this.legacies$needsGameRules = needsGameRules;
	}
}
