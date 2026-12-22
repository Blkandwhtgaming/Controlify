package dev.isxander.controlify.mixins.core;

import dev.isxander.controlify.utils.InitialScreenRegistryDuck;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.List;
import java.util.function.Function;

@Mixin(targets = "net.minecraft.client.gui.Gui")
public abstract class GuiInitialScreensMixin {
    //? if >=26 {
    @ModifyVariable(method = "addInitialScreens", at = @At("TAIL"), argsOnly = true)
    private List<Function<Runnable, Screen>> injectCustomInitialScreens(List<Function<Runnable, Screen>> screens) {
        ((InitialScreenRegistryDuck) Minecraft.getInstance()).controlify$addInitialScreens(screens);
        return screens;
    }
    //?}
}
