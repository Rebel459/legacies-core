package net.rebel459.legacies.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.network.chat.Component;
import net.rebel459.legacies.hardcore.impl.HardcoreOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$GameTab")
public abstract class CreateWorldScreenGameTabMixin {

	@Unique
	private static final Component HARDCORE_TWEAKS = Component.translatable("createWorld.legacies.hardcore_tweaks");
	@Unique
	private static final Component HARDCORE_TWEAKS_INFO = Component.translatable("createWorld.legacies.hardcore_tweaks.info");
	@Unique
	private static final Component ULTRA_HARDCORE = Component.translatable("createWorld.legacies.ultra_hardcore");
	@Unique
	private static final Component ULTRA_HARDCORE_INFO = Component.translatable("createWorld.legacies.ultra_hardcore.info");

	@Inject(method = "<init>", at = @At("TAIL"))
	private void legacies$addHardcoreOptions(CreateWorldScreen screen, CallbackInfo ci, @Local GridLayout.RowHelper helper) {
		WorldCreationUiState uiState = screen.getUiState();
		HardcoreOptions options = (HardcoreOptions) uiState;
		Font font = Minecraft.getInstance().font;

		Checkbox hardcoreTweaks = Checkbox.builder(HARDCORE_TWEAKS, font)
				.selected(options.legacies$isHardcoreTweaksChecked())
				.onValueChange((_, value) -> options.legacies$setHardcoreTweaksChecked(value))
				.build();
		Checkbox ultraHardcore = Checkbox.builder(ULTRA_HARDCORE, font)
				.selected(options.legacies$isUltraHardcoreChecked())
				.onValueChange((_, value) -> options.legacies$setUltraHardcoreChecked(value))
				.build();
		// Checkbox.Builder#tooltip is only applied when the label overflows, so set it directly
		hardcoreTweaks.setTooltip(Tooltip.create(HARDCORE_TWEAKS_INFO));
		ultraHardcore.setTooltip(Tooltip.create(ULTRA_HARDCORE_INFO));

		LinearLayout column = LinearLayout.vertical().spacing(4);
		column.addChild(hardcoreTweaks);
		column.addChild(ultraHardcore);
		helper.addChild(column, helper.newCellSettings().alignHorizontallyCenter());

		uiState.addListener(state -> {
			hardcoreTweaks.visible = state.isHardcore();
			ultraHardcore.visible = state.isHardcore();
			// Keep the boxes in sync with the state (it resets them when leaving Hardcore)
			HardcoreOptions current = (HardcoreOptions) state;
			hardcoreTweaks.selected = current.legacies$isHardcoreTweaksChecked();
			ultraHardcore.selected = current.legacies$isUltraHardcoreChecked();
		});
		hardcoreTweaks.visible = uiState.isHardcore();
		ultraHardcore.visible = uiState.isHardcore();
	}
}
