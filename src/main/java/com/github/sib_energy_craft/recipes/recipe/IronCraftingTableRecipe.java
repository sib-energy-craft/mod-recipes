package com.github.sib_energy_craft.recipes.recipe;

import com.github.sib_energy_craft.recipes.load.RecipeSerializers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

/**
 * Recipe processed by the iron crafting table and related machines.
 */
public class IronCraftingTableRecipe implements Recipe<RecipeInput> {
    public static final RecipeSerializer<IronCraftingTableRecipe> SERIALIZER;

    static {
        var mapCodec = RecordCodecBuilder.<IronCraftingTableRecipe>mapCodec(
                instance -> instance.group(
                                Codec.STRING.optionalFieldOf("group", "")
                                        .forGetter(IronCraftingTableRecipe::getGroup),
                                Ingredient.CODEC.fieldOf("tool")
                                        .forGetter(IronCraftingTableRecipe::getTool),
                                Ingredient.CODEC.fieldOf("source")
                                        .forGetter(IronCraftingTableRecipe::getSource),
                                ItemStackTemplate.CODEC.fieldOf("output")
                                        .forGetter(IronCraftingTableRecipe::outputTemplate)
                        )
                        .apply(instance, IronCraftingTableRecipe::new)
        );
        SERIALIZER = new RecipeSerializer<>(mapCodec, ByteBufCodecs.fromCodecWithRegistries(mapCodec.codec()));
    }

    @Getter
    private final String group;
    @Getter
    private final Ingredient tool;
    @Getter
    private final Ingredient source;
    private final ItemStackTemplate outputTemplate;

    public IronCraftingTableRecipe(@NotNull String group,
                                   @NotNull Ingredient tool,
                                   @NotNull Ingredient source,
                                   @NotNull ItemStackTemplate output) {
        this.group = group;
        this.tool = tool;
        this.source = source;
        this.outputTemplate = output;
    }

    public ItemStack getOutput() {
        return outputTemplate.create();
    }

    public ItemStackTemplate outputTemplate() {
        return outputTemplate;
    }

    @NonNull
    @Override
    public String group() {
        return group;
    }

    @Override
    public boolean matches(RecipeInput inventory, @NonNull Level world) {
        return inventory.size() >= 2
                && tool.test(inventory.getItem(0))
                && source.test(inventory.getItem(1));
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
    public RecipeSerializer<IronCraftingTableRecipe> getSerializer() {
        return RecipeSerializers.IRON_CRAFTING_TABLE_RECIPE_RECIPE;
    }

    @NonNull
    @Override
    public RecipeType<IronCraftingTableRecipe> getType() {
        return IronCraftingTableRecipeType.INSTANCE;
    }

    @NonNull
    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.create(java.util.List.of(tool, source));
    }

    @NonNull
    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
