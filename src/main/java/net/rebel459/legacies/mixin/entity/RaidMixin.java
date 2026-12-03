package net.rebel459.legacies.mixin.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.rebel459.legacies.registry.LegaciesAttachments;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Raid.class)
public abstract class RaidMixin {

	/** Marks every mob a raid wave spawns (both the wave mobs and ravager riders go through this call). */
	@WrapOperation(
			method = "spawnGroup",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/raid/Raid;joinRaid(Lnet/minecraft/server/level/ServerLevel;ILnet/minecraft/world/entity/raid/Raider;Lnet/minecraft/core/BlockPos;Z)V"
			)
	)
	private void legacies$markRaidSpawned(
			Raid raid, ServerLevel level, int groupNumber, Raider raider, @Nullable BlockPos pos, boolean exists, Operation<Void> original
	) {
		LegaciesAttachments.SPAWNED_BY_RAID.set(raider, true);
		original.call(raid, level, groupNumber, raider, pos, exists);
	}
}
