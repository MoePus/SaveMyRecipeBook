package com.moepus.savemyrecipebook.mixin;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.RecipeBook;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import javax.annotation.Nullable;

@Mixin(value = RecipeBook.class, remap = false)
public abstract class RecipeBookMixin {
    /**
     * @author MoePus
     * @reason
     */
    @Overwrite
    public boolean contains(@Nullable RecipeHolder<?> recipeHolder) {
        return recipeHolder != null;
    }

    /**
     * @author MoePus
     * @reason
     */
    @Overwrite
    public boolean contains(@NotNull ResourceLocation resourceLocation) {
        return true;
    }
}
