package com.gameknite.crystallized;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {

    public static class Items {

        public static final TagKey<Item> CRYSTALLIZABLE =
                TagKey.create(
                        Registries.ITEM,
                        Identifier.fromNamespaceAndPath(
                                "crystallized",
                                "crystallizable"
                        )
                );
    }
}