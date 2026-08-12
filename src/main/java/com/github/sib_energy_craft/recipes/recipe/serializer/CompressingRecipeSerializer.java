package com.github.sib_energy_craft.recipes.recipe.serializer;

import com.github.sib_energy_craft.recipes.recipe.CompressingRecipe;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;

/**
 * Creates the compressor recipe serializer.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CompressingRecipeSerializer {

    public static RecipeSerializer<CompressingRecipe> create(int defaultCookingTime) {
        var mapCodec = RecordCodecBuilder.<CompressingRecipe>mapCodec(
                instance -> instance.group(
                                Codec.STRING.optionalFieldOf("group", "")
                                        .forGetter(CompressingRecipe::group),
                                CookingBookCategory.CODEC.optionalFieldOf("category", CookingBookCategory.MISC)
                                        .forGetter(CompressingRecipe::category),
                                ItemStackTemplate.CODEC.fieldOf("ingredient")
                                        .forGetter(CompressingRecipe::inputTemplate),
                                ItemStackTemplate.CODEC.fieldOf("result")
                                        .forGetter(CompressingRecipe::outputTemplate),
                                Codec.FLOAT.optionalFieldOf("experience", 0.0f)
                                        .forGetter(CompressingRecipe::experience),
                                Codec.INT.optionalFieldOf("cookingtime", defaultCookingTime)
                                        .forGetter(CompressingRecipe::cookTime)
                        )
                        .apply(instance, CompressingRecipe::new)
        );
        return new RecipeSerializer<>(mapCodec, ByteBufCodecs.fromCodecWithRegistries(mapCodec.codec()));
    }
}
