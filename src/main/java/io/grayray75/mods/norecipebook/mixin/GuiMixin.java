package io.grayray75.mods.norecipebook.mixin;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {

    @Inject(method = "setScreen", at = @At("TAIL"))
    private void closeRecipeBook(@Nullable Screen newScreen, CallbackInfo ci) {
        if (newScreen instanceof AbstractRecipeBookScreen<?> recipeBookScreen) {
            RecipeBookComponent<?> recipeBook = recipeBookScreen.recipeBookComponent;

            if (recipeBook.isVisible()) {
                recipeBook.toggleVisibility();
                recipeBookScreen.updateScreenPositions();
            }
        }
    }
}
