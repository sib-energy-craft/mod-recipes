package com.github.sib_energy_craft.recipes.load;

import com.github.sib_energy_craft.energy_api.utils.Identifiers;
import com.github.sib_energy_craft.recipes.recipe.*;
import com.github.sib_energy_craft.sec_common.load.DefaultModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeType;

/**
 * Registers custom recipe types.
 */
public final class RecipeTypes implements DefaultModInitializer {
    public static final RecipeType<ExtractingRecipe> EXTRACTING = register("extracting");
    public static final RecipeType<MaceratingRecipe> MACERATING = register("macerating");
    public static final RecipeType<CompressingRecipe> COMPRESSING = register("compressing");
    public static final RecipeType<IronCraftingTableRecipe> IRON_CRAFTING_TABLE = register("iron_crafting_table_tool");
    public static final RecipeType<PurifyingRecipe> PURIFYING = register("purifying");

    private static <T extends net.minecraft.world.item.crafting.Recipe<?>> RecipeType<T> register(String path) {
        return Registry.register(BuiltInRegistries.RECIPE_TYPE, Identifiers.of(path), new RecipeType<>() {
            @Override
            public String toString() {
                return Identifiers.asString(path);
            }
        });
    }
}
