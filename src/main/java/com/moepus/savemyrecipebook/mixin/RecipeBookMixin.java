package com.moepus.savemyrecipebook.mixin;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.RecipeBook;
import net.minecraft.world.item.crafting.Recipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import javax.annotation.Nullable;

@Mixin(RecipeBook.class)
public abstract class RecipeBookMixin {
    /**
     * @author MoePus
     * @reason Expose every non-null recipe without maintaining the known-recipe set.
     */
    @Overwrite
    public boolean contains(@Nullable Recipe<?> recipe) {
        return recipe != null;
    }

    /**
     * @author MoePus
     * @reason Expose every recipe id without maintaining the known-recipe set.
     */
    @Overwrite
    public boolean contains(ResourceLocation recipeId) {
        return true;
    }
}
