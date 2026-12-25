package com.gameknite.crystallized.crystallize;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.*;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Optional;

public class CrystallizeSmithingRecipe extends SimpleSmithingRecipe {

    private final Ingredient template;
    private final Ingredient base;
    private final Ingredient addition;

    public CrystallizeSmithingRecipe(
            Recipe.CommonInfo commonInfo,
            Ingredient template,
            Ingredient base,
            Ingredient addition
    ) {
        super(commonInfo);
        this.template = template;
        this.base = base;
        this.addition = addition;
    }

    // Check whether the three input slots match.
    @Override
    public boolean matches(SmithingRecipeInput input, Level level) {
        return template.test(input.template())
                && base.test(input.base())
                && addition.test(input.addition())
                && !input.base().isEmpty()
                && !input.base().has(
                ModDataComponents.CRYSTALLIZED.get()
        );
    }

    // Create the resulting item.
    @Override
    public ItemStack assemble(SmithingRecipeInput input) {
        ItemStack result = input.base().copy();

        result.set(
                ModDataComponents.CRYSTALLIZED.get(),
                true
        );

        return result;
    }

    @Override
    public Optional<Ingredient> templateIngredient() {
        return Optional.of(template);
    }

    @Override
    public Ingredient baseIngredient() {
        return base;
    }

    @Override
    public Optional<Ingredient> additionIngredient() {
        return Optional.of(addition);
    }

    @Override
    public RecipeSerializer<? extends SimpleSmithingRecipe> getSerializer() {
        return your.ModRecipeSerializers.CRYSTALLIZE_SMITHING.get();
    }

    @Override
    protected PlacementInfo createPlacementInfo() {
        return PlacementInfo.createFromOptionals(
                List.of(
                        Optional.of(template),
                        Optional.of(base),
                        Optional.of(addition)
                )
        );
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(
                new SmithingRecipeDisplay(
                        template.display(),
                        base.display(),
                        addition.display(),
                        base.display(),
                        new SlotDisplay.ItemSlotDisplay(Items.SMITHING_TABLE)
                )
        );
    }

    // JSON serialization.
    public static final MapCodec<CrystallizeSmithingRecipe> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Recipe.CommonInfo.MAP_CODEC
                            .forGetter(recipe -> recipe.commonInfo),

                    Ingredient.CODEC.fieldOf("template")
                            .forGetter(recipe -> recipe.template),

                    Ingredient.CODEC.fieldOf("base")
                            .forGetter(recipe -> recipe.base),

                    Ingredient.CODEC.fieldOf("addition")
                            .forGetter(recipe -> recipe.addition)

            ).apply(instance, CrystallizeSmithingRecipe::new));

    // Network serialization.
    public static final StreamCodec<RegistryFriendlyByteBuf, CrystallizeSmithingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Recipe.CommonInfo.STREAM_CODEC,
                    recipe -> recipe.commonInfo,

                    Ingredient.CONTENTS_STREAM_CODEC,
                    recipe -> recipe.template,

                    Ingredient.CONTENTS_STREAM_CODEC,
                    recipe -> recipe.base,

                    Ingredient.CONTENTS_STREAM_CODEC,
                    recipe -> recipe.addition,

                    CrystallizeSmithingRecipe::new
            );
}