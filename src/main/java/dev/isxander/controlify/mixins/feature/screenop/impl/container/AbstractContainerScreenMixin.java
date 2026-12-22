package dev.isxander.controlify.mixins.feature.screenop.impl.container;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import dev.isxander.controlify.Controlify;
import dev.isxander.controlify.controller.ControllerEntity;
import dev.isxander.controlify.screenop.ScreenProcessor;
import dev.isxander.controlify.screenop.ScreenProcessorProvider;
import dev.isxander.controlify.screenop.compat.vanilla.AbstractContainerScreenProcessor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
//? if >=26 {
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.ContainerInput;
//?} else {
/*import net.minecraft.world.inventory.ClickType;
*///?}
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

//? if >=1.21.2 {
import net.minecraft.client.gui.ItemSlotMouseAction;
import dev.isxander.controlify.screenop.compat.vanilla.ItemSlotControllerAction;
//?}

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin implements ScreenProcessorProvider {
    //? if >=26 {
    @Shadow
    protected abstract SlotWidget getHoveredSlot();

    @Shadow
    protected abstract void slotClicked(SlotWidget slot, int slotId, int button, ContainerInput input);

    @Unique
    @Nullable
    private Slot lastHoveredSlot;
    //?} else {
    /*@Shadow @Nullable protected Slot hoveredSlot;

    @Shadow protected abstract void slotClicked(Slot slot, int slotId, int button, ClickType actionType);
    *///?}

    //? if >=1.21.2 {
    //? if <26 {
    @Shadow @Final private List<ItemSlotMouseAction> itemSlotMouseActions;
    //?}
    //?}

    @Unique
    protected AbstractContainerScreenProcessor<?> screenProcessor = new AbstractContainerScreenProcessor<>(
            (AbstractContainerScreen<?>) (Object) this,
            this::controlify$getHoveredSlot,
            this::controlify$slotClicked,
            this::handleControllerItemSlotActions
    );

    @Override
    public ScreenProcessor<?> screenProcessor() {
        return screenProcessor;
    }

    //? if >=26 {
    @Inject(method = "getHoveredSlot", at = @At("RETURN"))
    private void triggerSlotHovered(CallbackInfoReturnable<SlotWidget> cir) {
        SlotWidget widget = cir.getReturnValue();
        @Nullable Slot newSlot = widget == null ? null : widget.slot();
        @Nullable Slot oldSlot = lastHoveredSlot;
        lastHoveredSlot = newSlot;

        if (oldSlot != null || newSlot != null) {
            if (oldSlot == null || (newSlot != null && newSlot.index != oldSlot.index)) {
                screenProcessor.onHoveredSlotChanged(newSlot, oldSlot);
            }
        }
    }
    //?} else {
    /*@Inject(method = "render", at = @At("HEAD"))
    private void setPrevSlotShare(GuiGraphics graphics, int mouseX, int mouseY, float delta, CallbackInfo ci, @Share("prevSlot") LocalRef<Slot> prevSlot) {
        prevSlot.set(this.hoveredSlot);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void triggerSlotHovered(GuiGraphics graphics, int mouseX, int mouseY, float delta, CallbackInfo ci, @Share("prevSlot") LocalRef<Slot> prevSlot) {
        @Nullable Slot oldSlot = prevSlot.get();
        @Nullable Slot newSlot = this.hoveredSlot;

        if (oldSlot != null || newSlot != null) {
            if (oldSlot == null || (newSlot != null && newSlot.index != oldSlot.index)) {
                screenProcessor.onHoveredSlotChanged(newSlot, oldSlot);
            }
        }
    }
    *///?}

    @Unique
    @Nullable
    protected Slot controlify$getHoveredSlot() {
        //? if >=26 {
        SlotWidget widget = getHoveredSlot();
        return widget == null ? null : widget.slot();
        //?} else {
        /*return hoveredSlot;
        *///?}
    }

    //? if >=26 {
    @Unique
    protected void controlify$slotClicked(Slot slot, int slotId, int button, ContainerInput input) {
        SlotWidget widget = slot == null ? null : getHoveredSlot();
        if (widget != null && widget.slot() != slot) {
            widget = null;
        }
        slotClicked(widget, slotId, button, input);
    }
    //?} else {
    /*@Unique
    protected void controlify$slotClicked(Slot slot, int slotId, int button, ClickType input) {
        slotClicked(slot, slotId, button, input);
    }
    *///?}

    @Unique
    protected boolean handleControllerItemSlotActions(ControllerEntity controller) {
        boolean actionHandled = false;
        Slot hoveredSlot = controlify$getHoveredSlot();
        if (hoveredSlot == null) {
            return false;
        }
        //? if >=26 {
        SlotWidget widget = getHoveredSlot();
        ItemSlotMouseAction itemSlotMouseAction = ((SlotWidgetAccessor) (Object) widget).controlify$getItemSlotMouseAction();
        if (itemSlotMouseAction instanceof ItemSlotControllerAction itemSlotControllerAction
                && itemSlotMouseAction.matches(hoveredSlot)) {
            actionHandled = itemSlotControllerAction.controlify$onControllerInput(hoveredSlot.getItem(), hoveredSlot.index, controller);
        }
        //?} elif >=1.21.2 {
        /*
        for (ItemSlotMouseAction itemSlotMouseAction : this.itemSlotMouseActions) {
            if (itemSlotMouseAction instanceof ItemSlotControllerAction itemSlotControllerAction
                    && itemSlotMouseAction.matches(hoveredSlot)
                    && itemSlotControllerAction.controlify$onControllerInput(hoveredSlot.getItem(), hoveredSlot.index, controller)) {
                actionHandled = true;
                break;
            }
        }
        *///?} else {
        /*return false;
        *///?}
        return actionHandled;
    }

    //? if >=1.21.2 {
    //? if <26 {
    @ModifyExpressionValue(
            method = "mouseScrolled",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/inventory/Slot;hasItem()Z"
            )
    )
    private boolean allowItemSlotScrolling(boolean original) {
        return original && !Controlify.instance().currentInputMode().isController();
    }
    //?}
    //?}
}
