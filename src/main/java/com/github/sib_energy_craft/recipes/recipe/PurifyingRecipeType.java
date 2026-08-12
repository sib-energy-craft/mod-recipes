package com.github.sib_energy_craft.recipes.recipe;

import com.github.sib_energy_craft.energy_api.utils.Identifiers;
import com.github.sib_energy_craft.recipes.load.RecipeTypes;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.minecraft.world.item.crafting.RecipeType;

/**
 * @author sibmaks
 * @since 0.0.8
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PurifyingRecipeType implements RecipeType<PurifyingRecipe> {
    public static final String ID = Identifiers.asString("purifying");
    public static final RecipeType<PurifyingRecipe> INSTANCE = RecipeTypes.PURIFYING;
}
