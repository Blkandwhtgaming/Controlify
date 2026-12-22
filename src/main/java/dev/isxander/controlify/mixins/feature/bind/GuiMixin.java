package dev.isxander.controlify.mixins.feature.bind;

import dev.isxander.controlify.gui.screen.RadialMenuScreen;
import net.minecraft.client.Minecraft;
//? if >=26 {
import net.minecraft.client.gui.Hud;
//?} else {
/*import net.minecraft.client.gui.Gui;
*///?}
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26 {
@Mixin(Hud.class)
//?} else {
/*@Mixin(Gui.class)
*///?}
public class GuiMixin {
    @Shadow @Final private Minecraft minecraft;

    @Inject(
            //? if >=26 {
            method = "extractCrosshair",
            //?} else {
            /*method = "renderCrosshair",
            *///?}
            at = @At("HEAD"),
            cancellable = true
    )
    private void shouldRenderCrosshair(CallbackInfo ci) {
        if (minecraft.screen instanceof RadialMenuScreen) {
            ci.cancel();
        }
    }
}
