package com.gameknite.crystallized.datagen;

import com.gameknite.crystallized.Crystallized;
import com.gameknite.crystallized.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> LookupProvider) {
        super(output, LookupProvider, Crystallized.MODID);

    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(ModBlocks.CRYSTAL_ORE.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
            .add(ModBlocks.CRYSTAL_ORE.get());
    }
}
