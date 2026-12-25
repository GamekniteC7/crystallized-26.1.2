package com.gameknite.crystallized.crystallize;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModDataComponents {

    public static final DeferredRegister.DataComponents COMPONENTS =
            DeferredRegister.createDataComponents(
                    Registries.DATA_COMPONENT_TYPE,
                    "crystallized"
            );

    public static final Supplier<DataComponentType<Boolean>> CRYSTALLIZED =
            COMPONENTS.registerComponentType(
                    "crystallized",
                    builder -> builder
                            .persistent(com.mojang.serialization.Codec.BOOL)
                            .networkSynchronized(ByteBufCodecs.BOOL)
            );
}