package net.rebel459.legacies.registry;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.serialization.Codec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
import net.rebel459.legacies.Legacies;
import net.rebel459.unified.api.core.Supplied;
import net.rebel459.unified.api.core.UnifiedRegistries;

public final class LegaciesGameRules {

	private static final UnifiedRegistries.DeferredRegistry<GameRule<?>> GAME_RULES = UnifiedRegistries.DeferredRegistry.create(Legacies.MOD_ID, BuiltInRegistries.GAME_RULE);

	public static final Supplied<GameRule<Boolean>> RENEWABLE_TOTEMS = registerBoolean("renewable_totems", GameRuleCategory.DROPS, true);

	private LegaciesGameRules() {
	}

	public static void init() {
	}

	private static Supplied<GameRule<Boolean>> registerBoolean(String path, GameRuleCategory category, boolean defaultValue) {
		return GAME_RULES.register(path, () -> new GameRule<>(
				category,
				GameRuleType.BOOL,
				BoolArgumentType.bool(),
				GameRuleTypeVisitor::visitBoolean,
				Codec.BOOL,
				value -> value ? 1 : 0,
				defaultValue,
				FeatureFlagSet.of()
		));
	}
}
