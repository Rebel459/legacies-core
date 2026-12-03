package net.rebel459.legacies.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.rebel459.legacies.registry.LegaciesAttachments;
import net.rebel459.legacies.registry.LegaciesGameRules;
import net.rebel459.legacies.tag.LegaciesItemTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

	@Inject(
			method = "spawnAtLocation(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/entity/item/ItemEntity;",
			at = @At("HEAD"),
			cancellable = true
	)
	private void legacies$blockRaidTotems(ServerLevel level, ItemStack itemStack, Vec3 offset, CallbackInfoReturnable<ItemEntity> cir) {
		if (itemStack.is(LegaciesItemTags.TOTEMS) && !level.getGameRules().get(LegaciesGameRules.RENEWABLE_TOTEMS.get()) && LegaciesAttachments.SPAWNED_BY_RAID.get(Entity.class.cast(this))) {
			cir.setReturnValue(null);
		}
	}
}
