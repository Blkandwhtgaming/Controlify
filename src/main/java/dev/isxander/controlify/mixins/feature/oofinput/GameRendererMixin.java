package dev.isxander.controlify.mixins.feature.oofinput;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.isxander.controlify.Controlify;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if >=26 {
@Mixin(Minecraft.class)
//?} else {
/*@Mixin(GameRenderer.class)
*///?}
public class GameRendererMixin {
    @ModifyExpressionValue(
            //? if >=26 {
            method = "pauseIfInactive",
            //?} else {
            /*method = "render",
            *///?}
            at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;pauseOnLostFocus:Z", opcode = Opcodes.GETFIELD)
    )
    private boolean shouldPauseOnLossFocus(boolean original) {
        return original && !(Controlify.instance().config().globalSettings().outOfFocusInput && Controlify.instance().getCurrentController().isPresent());
    }
}
