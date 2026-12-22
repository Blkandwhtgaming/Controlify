package dev.isxander.controlify.mixins.feature.screenop.impl.container;

//? if >=26 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.isxander.controlify.Controlify;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {
    @ModifyExpressionValue(
            method = "mouseScrolled",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/Slot;hasItem()Z")
    )
    private boolean allowItemSlotScrolling(boolean original) {
        return original && !Controlify.instance().currentInputMode().isController();
    }
}
//?} else {
/*public abstract class SlotWidgetMixin {
}
*///?}
