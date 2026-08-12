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
import org.jspecify.annotations.NonNull;

import java.util.Optional;

/**
 * Recipe processed by the ore purifying machine.
 */
public class PurifyingRecipe implements Recipe<RecipeInput> {
    @Getter
    private final String group;
    @Getter
    private final Ingredient source;
    private final ItemStackTemplate outputMainTemplate;
    private final ItemStackTemplate outputSideTemplate;
    private final Optional<ItemStackTemplate> outputTrashTemplate;
    @Getter
    private final int cookingTime;

    public PurifyingRecipe(String group,
                           Ingredient source,
                           ItemStackTemplate outputMain,
                           ItemStackTemplate outputSide,
                           Optional<ItemStackTemplate> outputTrash,
                           int cookingTime) {
        this.group = group;
        this.source = source;
        this.outputMainTemplate = outputMain;
        this.outputSideTemplate = outputSide;
        this.outputTrashTemplate = outputTrash;
        this.cookingTime = cookingTime;
    }

    @Override
    public boolean matches(RecipeInput inventory, @NonNull Level world) {
        return !inventory.isEmpty() && source.test(inventory.getItem(0));
    }

    @NonNull
    @Override
    public ItemStack assemble(@NonNull RecipeInput inventory) {
        return outputMainTemplate.create();
    }

    public ItemStack getOutputMain() {
        return outputMainTemplate.create();
    }

    public ItemStack getOutputSide() {
        return outputSideTemplate.create();
    }

    public ItemStack getOutputTrash() {
        return outputTrashTemplate.map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
    }

    public ItemStackTemplate outputMainTemplate() {
        return outputMainTemplate;
    }

    public ItemStackTemplate outputSideTemplate() {
        return outputSideTemplate;
    }

    public Optional<ItemStackTemplate> outputTrashTemplate() {
        return outputTrashTemplate;
    }

    public ItemStack craftSide() {
        return getOutputSide();
    }

    public ItemStack craftTrash() {
        return getOutputTrash();
    }

    @NonNull
    @Override
    public String group() {
        return group;
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @NonNull
    @Override
    public RecipeSerializer<PurifyingRecipe> getSerializer() {
        return RecipeSerializers.PURIFYING_RECIPE_RECIPE;
    }

    @NonNull
    @Override
    public RecipeType<PurifyingRecipe> getType() {
        return PurifyingRecipeType.INSTANCE;
    }

    @NonNull
    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.create(source);
    }

    @NonNull
    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.FURNACE_MISC;
    }

    public static RecipeSerializer<PurifyingRecipe> serializer(int defaultCookingTime) {
        var mapCodec = RecordCodecBuilder.<PurifyingRecipe>mapCodec(
                instance -> instance.group(
                                Codec.STRING.optionalFieldOf("group", "")
                                        .forGetter(PurifyingRecipe::getGroup),
                                Ingredient.CODEC.fieldOf("source")
                                        .forGetter(PurifyingRecipe::getSource),
                                ItemStackTemplate.CODEC.fieldOf("outputMain")
                                        .forGetter(PurifyingRecipe::outputMainTemplate),
                                ItemStackTemplate.CODEC.fieldOf("outputSide")
                                        .forGetter(PurifyingRecipe::outputSideTemplate),
                                ItemStackTemplate.CODEC.optionalFieldOf("outputTrash")
                                        .forGetter(PurifyingRecipe::outputTrashTemplate),
                                Codec.INT.optionalFieldOf("cookingtime", defaultCookingTime)
                                        .forGetter(PurifyingRecipe::getCookingTime)
                        )
                        .apply(instance, PurifyingRecipe::new)
        );
        return new RecipeSerializer<>(mapCodec, ByteBufCodecs.fromCodecWithRegistries(mapCodec.codec()));
    }
}
