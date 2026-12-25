package com.gameknite.crystallized.item;

import com.gameknite.crystallized.Crystallized;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Crystallized.MODID);

    public static final DeferredItem<Item> CHARGED_CRYSTAL = ITEMS.registerSimpleItem("charged_crystal");
    public static final DeferredItem<Item> DULL_CRYSTAL = ITEMS.registerSimpleItem("dull_crystal");
    public static final DeferredItem<Item> DULL_CRYSTAL_SHARD = ITEMS.registerSimpleItem("dull_crystal_shard");
    public static final DeferredItem<Item> CRYSTALLIZED_UPGRADE_SMITHING_TEMPLATE = ITEMS.registerSimpleItem("crystallized_upgrade_smithing_template");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
