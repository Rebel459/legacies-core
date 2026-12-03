package net.rebel459.legacies.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.rebel459.legacies.Legacies;
import org.jetbrains.annotations.NotNull;

public class LegaciesItemTags {
    public static final TagKey<Item> PROVIDES_BIOME = create("provides_biome");
    public static final TagKey<Item> PROVIDES_COORDINATES = create("provides_coordinates");
    /** Totems that raid-spawned mobs can't drop while {@code legacies:renewable_totems} is off. */
    public static final TagKey<Item> TOTEMS = create("totems");

    @NotNull
    private static TagKey<Item> create(@NotNull String path) {
        return TagKey.create(Registries.ITEM, Legacies.id(path));
    }
}