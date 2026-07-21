package com.moepus.savemyrecipebook.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.ServerRecipeBook;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;

@Mixin(ServerRecipeBook.class)
public abstract class ServerRecipeBookMixin {
    @Inject(method = "addRecipes", at = @At("HEAD"), cancellable = true)
    private void smrb$skipRecipeTracking(
            Collection<Recipe<?>> recipes,
            ServerPlayer player,
            CallbackInfoReturnable<Integer> cir
    ) {
        cir.setReturnValue(0);
    }

    @Inject(method = "toNbt", at = @At("HEAD"), cancellable = true)
    private void smrb$skipRecipeSerialization(CallbackInfoReturnable<CompoundTag> cir) {
        cir.setReturnValue(new CompoundTag());
    }

    @Inject(method = "fromNbt", at = @At("HEAD"), cancellable = true)
    private void smrb$skipRecipeDeserialization(
            CompoundTag tag,
            RecipeManager recipeManager,
            CallbackInfo ci
    ) {
        ci.cancel();
    }
}
