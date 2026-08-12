package com.github.sib_energy_craft.recipes.recipe;

import com.github.sib_energy_craft.energy_api.utils.Identifiers;
import com.github.sib_energy_craft.recipes.load.RecipeSerializers;
import com.github.sib_energy_craft.recipes.load.RecipeTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import org.jspecify.annotations.NonNull;

/**
 * Recipe processed by the macerator.
 */
public class MaceratingRecipe extends AbstractCookingRecipe {
    private final Item icon;

    public MaceratingRecipe(
            Recipe.CommonInfo commonInfo,
            CookingBookInfo bookInfo,
            Ingredient input,
            ItemStackTemplate output,
            float experience,
            int cookingTime
    ) {
        super(commonInfo, bookInfo, input, output, experience, cookingTime);
        this.icon = BuiltInRegistries.ITEM.getOptional(Identifiers.of("macerator"))
                .orElse(Items.CRAFTING_TABLE);
    }

    public Ingredient getInput() {
        return input();
    }

    public ItemStack getOutput() {
        return result().create();
    }

    public float getExperience() {
        return experience();
    }

    public int getCookingTime() {
        return cookingTime();
    }

    public String getGroup() {
        return group();
    }

    public CookingBookCategory getCategory() {
        return category();
    }

    @NonNull
    @Override
    protected Item furnaceIcon() {
        return icon;
    }

    @NonNull
    @Override
    public RecipeSerializer<MaceratingRecipe> getSerializer() {
        return RecipeSerializers.MACERATING;
    }

    @NonNull
    @Override
    public RecipeType<MaceratingRecipe> getType() {
        return RecipeTypes.MACERATING;
    }

    @NonNull
    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.FURNACE_MISC;
    }
}
