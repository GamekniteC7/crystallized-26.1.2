package your.package.recipe;

import com.gameknite.crystallized.crystallize.CrystallizeSmithingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipeSerializers {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(
                    Registries.RECIPE_SERIALIZER,
                    "crystallized"
            );

    public static final Supplier<RecipeSerializer<CrystallizeSmithingRecipe>>
            CRYSTALLIZE_SMITHING = SERIALIZERS.register(
            "crystallize_smithing",
            () -> new RecipeSerializer<>(
                    CrystallizeSmithingRecipe.CODEC,
                    CrystallizeSmithingRecipe.STREAM_CODEC
            )
    );
}