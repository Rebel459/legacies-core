package net.rebel459.legacies.registry;

import com.mojang.serialization.Codec;
import net.rebel459.legacies.Legacies;
import net.rebel459.unified.api.core.UnifiedAttachments;

public final class LegaciesAttachments {

	public static final UnifiedAttachments.Entity<Boolean> SPAWNED_BY_RAID = UnifiedAttachments.Entity.builder(Legacies.id("spawned_by_raid"), () -> false)
			.persistent(Codec.BOOL.fieldOf("spawned_by_raid"))
			.build();

	private LegaciesAttachments() {
	}

	public static void init() {
	}
}
