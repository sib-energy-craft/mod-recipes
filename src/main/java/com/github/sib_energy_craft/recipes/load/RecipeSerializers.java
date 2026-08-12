package com.github.sib_energy_craft.recipes.load;

import com.github.sib_energy_craft.energy_api.utils.Identifiers;
import com.github.sib_energy_craft.recipes.recipe.*;
import com.github.sib_energy_craft.recipes.recipe.serializer.CompressingRecipeSerializer;
import com.github.sib_energy_craft.sec_common.load.DefaultModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipeCharged;

/**
 * Registers custom recipe serializers.
 */
public final class RecipeSerializers implements DefaultModInitializer {
    public static final RecipeSerializer<ExtractingRecipe> EXTRACTING = register(
            "extracting",
            new RecipeSerializer<>(
                    AbstractCookingRecipe.cookingMapCodec(ExtractingRecipe::new, 100),
                    AbstractCookingRecipe.cookingStreamCodec(ExtractingRecipe::new)
            )
    );
    public static final RecipeSerializer<MaceratingRecipe> MACERATING = register(
            "macerating",
            new RecipeSerializer<>(
                    AbstractCookingRecipe.cookingMapCodec(MaceratingRecipe::new, 100),
                    AbstractCookingRecipe.cookingStreamCodec(MaceratingRecipe::new)
            )
    );
    public static final RecipeSerializer<CompressingRecipe> COMPRESSING = register(
            "compressing",
            CompressingRecipeSerializer.create(100)
    );
    public static final RecipeSerializer<ShapedRecipeCharged> SHAPED_CHARGED = register(
            "crafting_shaped_charged",
            ShapedRecipeCharged.SERIALIZER
    );
    public static final RecipeSerializer<IronCraftingTableRecipe> IRON_CRAFTING_TABLE_RECIPE_RECIPE = register(
            "iron_crafting_table_tool",
            IronCraftingTableRecipe.SERIALIZER
    );
    public static final RecipeSerializer<PurifyingRecipe> PURIFYING_RECIPE_RECIPE = register(
            "purifying",
            PurifyingRecipe.serializer(100)
    );

    private static <T extends net.minecraft.world.item.crafting.Recipe<?>> RecipeSerializer<T> register(
            String path,
            RecipeSerializer<T> serializer
    ) {
        return Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, Identifiers.of(path), serializer);
    }
}
