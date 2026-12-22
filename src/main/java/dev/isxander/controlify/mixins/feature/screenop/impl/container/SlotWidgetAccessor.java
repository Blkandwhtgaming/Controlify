package dev.isxander.controlify.mixins.feature.screenop.impl.container;

//? if >=26 {
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SlotWidget.class)
public interface SlotWidgetAccessor {
    @Accessor("itemSlotMouseAction")
    ItemSlotMouseAction controlify$getItemSlotMouseAction();
}
//?} else {
/*public interface SlotWidgetAccessor {
}
*///?}
