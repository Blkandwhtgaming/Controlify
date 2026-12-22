package dev.isxander.controlify.mixins.core;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.isxander.controlify.Controlify;
import dev.isxander.controlify.ingame.InGameInputHandler;
//? if >=26 {
import net.minecraft.client.gui.components.PlayerTabOverlay;
//?} else {
/*import net.minecraft.client.gui.Gui;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if >=26 {
@Mixin(PlayerTabOverlay.class)
//?} else {
/*@Mixin(Gui.class)
*///?}
public class GuiMixin {
    @ModifyExpressionValue(
            //? if >=26 {
            method = "extractRenderState",
            //?} else {
            /*method = "renderTabList",
            *///?}
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z")
    )
    private boolean shouldShowPlayerList(boolean keyDown) {
        return keyDown || Controlify.instance().inGameInputHandler().map(InGameInputHandler::shouldShowPlayerList).orElse(false);
    }
}
