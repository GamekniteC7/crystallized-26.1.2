package com.gameknite.crystallized.datagen;

import com.gameknite.crystallized.Crystallized;
import com.gameknite.crystallized.ModTags;
import com.gameknite.crystallized.block.ModBlocks;
import com.gameknite.crystallized.crystallize.CrystallizeSmithingRecipe;
import com.gameknite.crystallized.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "Crystallized Recipes";
        }

    }

    @Override
    protected void buildRecipes() {

        shaped(RecipeCategory.MISC, ModItems.DULL_CRYSTAL.get())
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.DULL_CRYSTAL_SHARD.get())
                .unlockedBy(getHasName(ModItems.DULL_CRYSTAL_SHARD.get()), has(ModItems.DULL_CRYSTAL_SHARD.get()))
                .group("crystallized")
                .save(output, "crystallized:dull_crystal_from_dull_crystal_shards");

        shaped(RecipeCategory.MISC, ModItems.CHARGED_CRYSTAL.get())
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .define('X', ModItems.DULL_CRYSTAL.get())
                .define('#', Items.DRAGON_BREATH)
                .group("crystallized")
                .unlockedBy(getHasName(ModItems.DULL_CRYSTAL.get()), has(ModItems.DULL_CRYSTAL.get()))
                .save(output, "crystallized:charged_crystal_from_dull_crystal_and_dragon_breath");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.CRYSTALLIZED_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(ModItems.CHARGED_CRYSTAL.get()),
                        Ingredient.of(Items.),
                        RecipeCategory.MISC,
                        ModItems.CHARGED_CRYSTAL.get()
                )
                .unlocks(
                        getHasName(ModItems.DULL_CRYSTAL.get()),
                        has(ModItems.DULL_CRYSTAL.get())
                )
                .save(output, "charged_crystal_from_smithing");

        List<ItemLike> CRYSTALLIZED_SMELTABLES = List.of(ModBlocks.CRYSTAL_ORE);

        oreSmelting(CRYSTALLIZED_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.DULL_CRYSTAL_SHARD.get(), 7.0f, 200, "crystallized");
        oreBlasting(CRYSTALLIZED_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.DULL_CRYSTAL_SHARD.get(), 7.0f, 100, "crystallized");



        var recipe = new CrystallizeSmithingRecipe(
                RecipeBuilder.createCraftingCommonInfo(true),

                // Smithing template
                Ingredient.of(
                        ModItems.CRYSTALLIZED_UPGRADE_SMITHING_TEMPLATE.get()
                ),

                // Any item in the crystallizable tag
                Ingredient.of(
                        ModTags.Items.CRYSTALLIZABLE
                ),

                // Required addition
                Ingredient.of(
                        ModItems.CHARGED_CRYSTAL.get()
                )
        );

        var recipeId = ResourceKey.create(
                Registries.RECIPE,
                Identifier.fromNamespaceAndPath(
                        "crystallized",
                        "crystallize_item"
                )
        );

        output.accept(recipeId, recipe, null);
    }

    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemLike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemLike), craftingCategory, cookingCategory, result, experience, cookingTime, factory)
                    .group(group)
                    .unlockedBy(getHasName(itemLike), has(itemLike))
                    .save(output, Crystallized.MODID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemLike));
        }
    }
}
