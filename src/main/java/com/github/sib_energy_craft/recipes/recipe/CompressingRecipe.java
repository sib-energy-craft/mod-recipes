package com.github.sib_energy_craft.recipes.recipe;

import com.github.sib_energy_craft.recipes.load.RecipeSerializers;
import com.github.sib_energy_craft.recipes.load.RecipeTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

/**
 * Recipe processed by the compressor.
 */
public record CompressingRecipe(
        String group,
        CookingBookCategory category,
        ItemStackTemplate inputTemplate,
        ItemStackTemplate outputTemplate,
        float experience,
        int cookTime)
        implements Recipe<RecipeInput> {

    public ItemStack getInput() {
        return inputTemplate.create();
    }

    public ItemStack getOutput() {
        return outputTemplate.create();
    }

    @Override
    public boolean matches(RecipeInput inventory, @NonNull Level world) {
        if (inventory.isEmpty()) {
            return false;
        }
        var source = inventory.getItem(0);
        return source.is(inputTemplate.item()) && source.getCount() >= inputTemplate.count();
    }

    @NonNull
    @Override
    public ItemStack assemble(@NonNull RecipeInput inventory) {
        return outputTemplate.create();
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @NonNull
    @Override
    public RecipeSerializer<CompressingRecipe> getSerializer() {
        return RecipeSerializers.COMPRESSING;
    }

    @NonNull
    @Override
    public RecipeType<CompressingRecipe> getType() {
        return RecipeTypes.COMPRESSING;
    }

    @NonNull
    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.create(Ingredient.of(inputTemplate.item().value()));
    }

    @NonNull
    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.FURNACE_MISC;
    }
}
