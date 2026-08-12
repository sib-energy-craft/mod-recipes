package net.minecraft.world.item.crafting;

import com.github.sib_energy_craft.energy_api.Energy;
import com.github.sib_energy_craft.energy_api.items.ChargeableItem;
import com.github.sib_energy_craft.recipes.load.RecipeSerializers;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Optional;

/**
 * Shaped recipe that transfers charge from ingredients to its result.
 */
public class ShapedRecipeCharged implements CraftingRecipe {
    public static final RecipeSerializer<ShapedRecipeCharged> SERIALIZER = new RecipeSerializer<>(
            ShapedRecipe.MAP_CODEC.xmap(ShapedRecipeCharged::new, ShapedRecipeCharged::delegate),
            ShapedRecipe.STREAM_CODEC.map(ShapedRecipeCharged::new, ShapedRecipeCharged::delegate)
    );

    private final ShapedRecipe delegate;

    public ShapedRecipeCharged(ShapedRecipe delegate) {
        var result = delegate.assemble(CraftingInput.EMPTY);
        if (!(result.getItem() instanceof ChargeableItem)) {
            throw new IllegalStateException("Result of %s should be Chargeable".formatted(delegate.group()));
        }
        this.delegate = delegate;
    }

    private ShapedRecipe delegate() {
        return delegate;
    }

    @Override
    public boolean matches(@NonNull CraftingInput input, @NonNull Level level) {
        return delegate.matches(input, level);
    }

    @NonNull
    @Override
    public ItemStack assemble(@NonNull CraftingInput input) {
        var result = delegate.assemble(input);
        var charge = Energy.ZERO;
        for (var slot = 0; slot < input.size(); slot++) {
            var ingredient = input.getItem(slot);
            if (ingredient.getItem() instanceof ChargeableItem chargeableItem) {
                charge = charge.add(chargeableItem.getCharge(ingredient));
            }
        }
        if (result.getItem() instanceof ChargeableItem chargeableItem) {
            chargeableItem.setCharge(result, charge);
        }
        return result;
    }

    @Override
    public boolean showNotification() {
        return delegate.showNotification();
    }

    @NonNull
    @Override
    public String group() {
        return delegate.group();
    }

    @NonNull
    @Override
    public RecipeSerializer<ShapedRecipeCharged> getSerializer() {
        return RecipeSerializers.SHAPED_CHARGED;
    }

    @NonNull
    @Override
    public PlacementInfo placementInfo() {
        return delegate.placementInfo();
    }

    @NonNull
    @Override
    public CraftingBookCategory category() {
        return delegate.category();
    }

    @NonNull
    @Override
    public NonNullList<ItemStack> getRemainingItems(@NonNull CraftingInput input) {
        return delegate.getRemainingItems(input);
    }

    public List<Optional<Ingredient>> getIngredients() {
        return delegate.getIngredients();
    }

    @NonNull
    @Override
    public List<RecipeDisplay> display() {
        return delegate.display();
    }
}
