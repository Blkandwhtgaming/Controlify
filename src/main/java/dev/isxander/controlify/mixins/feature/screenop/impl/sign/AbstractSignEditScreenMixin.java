package dev.isxander.controlify.mixins.feature.screenop.impl.sign;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.isxander.controlify.api.ControlifyApi;
import dev.isxander.controlify.screenop.ScreenProcessor;
import dev.isxander.controlify.screenop.ScreenProcessorProvider;
import dev.isxander.controlify.screenop.compat.vanilla.AbstractSignEditScreenProcessor;
//? if >=26 {
import dev.isxander.controlify.screenop.compat.vanilla.EditBoxComponentProcessor.EditBoxInputTarget;
import net.minecraft.client.gui.components.EditBox;
import java.util.ArrayList;
import java.util.List;
//?}
import dev.isxander.controlify.screenop.keyboard.KeyboardLayouts;
import dev.isxander.controlify.screenop.keyboard.KeyboardWidget;
import dev.isxander.controlify.screenop.keyboard.MixinInputTarget;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
//? if >=26 {
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
//?}
//? if <26 {
import net.minecraft.client.gui.font.TextFieldHelper;
//?}
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSignEditScreen.class)
public abstract class AbstractSignEditScreenMixin extends Screen implements ScreenProcessorProvider, MixinInputTarget {

    //? if <26 {
    /*@Shadow private @Nullable TextFieldHelper signField;
    *///?}
    //? if <26 {
    /*@Shadow @Final private String[] messages;
    @Shadow private int line;
    *///?} else {
    @Unique private final List<EditBox> controlify$lines = new ArrayList<>();
    @Unique private int controlify$currentLine;
    //?}
    @Shadow protected abstract void onDone();
    @Shadow @Final protected SignBlockEntity sign;
    //? if >=26 {
    @Shadow @Final private LinearLayout content;
    //?}

    @Unique
    protected KeyboardWidget keyboard;
    @Unique
    private final AbstractSignEditScreenProcessor screenProcessor = new AbstractSignEditScreenProcessor(
            (AbstractSignEditScreen) (Object) this,
            direction -> {
                //? if >=26 {
                this.controlify$moveLine(direction);
                //?} else {
                /*
                this.line = this.line + direction & 3;
                this.signField.setCursorToEnd();
                *///?}
            },
            () -> this.sign,
            () -> keyboard
    );


    protected AbstractSignEditScreenMixin(Component title) {
        super(title);
    }

    /**
     * Add a screen keyboard if necessary.
     */
    @Inject(method = "init", at = @At("HEAD"))
    private void addKeyboard(CallbackInfo ci) {
        ControlifyApi.get().getCurrentController().ifPresent(c -> {
            // if the keyboard is already present, re-add it even if we're in kb/m mode since
            // setting fullscreen will turn it to that mode
            if (!ControlifyApi.get().currentInputMode().isController() && this.keyboard == null) return;
            if (!c.genericConfig().config().showOnScreenKeyboard) return;

            int keyboardHeight = (int) (this.height * 0.5f);
            this.addRenderableWidget(this.keyboard = new KeyboardWidget(0, this.height - keyboardHeight, this.width, keyboardHeight, KeyboardLayouts.simple(), this));
        });
    }

    //? if >=26 {
    @Inject(method = "init", at = @At("TAIL"))
    private void controlify$captureLines(CallbackInfo ci) {
        this.controlify$lines.clear();
        this.children().stream()
                .filter(EditBox.class::isInstance)
                .map(EditBox.class::cast)
                .forEach(this.controlify$lines::add);
        this.controlify$currentLine = 0;
    }
    //?}

    //? if >=26 {
    @ModifyArg(
            method = "extractBackground",
            at = @At(value = "INVOKE", target = "Lorg/joml/Matrix3x2fStack;translate(FF)Lorg/joml/Matrix3x2f;"),
            index = 1
    )
    private float controlify$moveSignAboveKeyboard(float y) {
        return y - this.controlify$keyboardShift();
    }

    @Inject(method = "repositionElements", at = @At("TAIL"))
    private void controlify$moveLinesAboveKeyboard(CallbackInfo ci) {
        this.content.setY(this.content.getY() - (int) this.controlify$keyboardShift());
    }

    @Unique
    private float controlify$keyboardShift() {
        if (this.keyboard == null) return 0;
        return (this.height - this.keyboard.getY()) / 2f;
    }
    //?}

    //? if >=26 {
    @WrapWithCondition(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/layouts/HeaderAndFooterLayout;addTitleHeader(Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/Font;)V"
            )
    )
    private boolean controlify$shouldAddTitle(HeaderAndFooterLayout layout, Component title, Font font) {
        return this.keyboard == null;
    }

    @WrapOperation(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/layouts/HeaderAndFooterLayout;addToFooter(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
            )
    )
    private LayoutElement controlify$shouldAddDoneButton(HeaderAndFooterLayout layout, LayoutElement child, Operation<LayoutElement> original) {
        return this.keyboard == null ? original.call(layout, child) : child;
    }
    //?} else {
    /*@WrapWithCondition(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/screens/inventory/AbstractSignEditScreen;addRenderableWidget(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;"
            )
    )
    private boolean shouldAddDoneButton(AbstractSignEditScreen instance, GuiEventListener guiEventListener) {
        return this.keyboard == null;
    }
    *///?}

    //? if <1.21.6 {
    /*@WrapOperation(method = "offsetSign", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V"))
    private void modifySignOffset(PoseStack instance, float x, float y, float z, Operation<Void> original, @Local(argsOnly = true) BlockState state) {
        if (this.keyboard != null) {
            boolean isStanding = state.getBlock() instanceof StandingSignBlock;
            y = isStanding ? 30f : 20f;
        }
        original.call(instance, x, y, z);
    }
    *///?}

    //? if <26 {
    /*@Definition(id = "drawCenteredString", method = "Lnet/minecraft/client/gui/GuiGraphics;drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V")
    @Definition(id = "title", field = "Lnet/minecraft/client/gui/screens/inventory/AbstractSignEditScreen;title:Lnet/minecraft/network/chat/Component;")
    @Expression("?.drawCenteredString(?, this.title, ?, ?, ?)")
    @WrapWithCondition(method = "render", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean preventDrawingTitle(GuiGraphics instance, Font font, Component text, int x, int y, int color) {
        return this.keyboard == null;
    }
    *///?}

    @Override
    public boolean controlify$supportsCharInput() {
        return true;
    }

    @Override
    public boolean controlify$acceptChar(char ch, int modifiers) {
        //? if <26 {
        /*if (this.signField == null) return false;
        return this.signField.charTyped(new net.minecraft.client.input.CharacterEvent(ch, modifiers)); 
        *///?} else {
        EditBoxInputTarget target = this.controlify$currentLineTarget();
        return target != null && target.acceptChar(ch, modifiers);
        //?}
    }

    @Override
    public boolean controlify$supportsKeyCodeInput() {
        return true;
    }

    @Override
    public boolean controlify$acceptKeyCode(int keycode, int scancode, int modifiers) {
        //? if >=26 {
        if (keycode == InputConstants.KEY_RETURN) {
            this.controlify$moveLine(1);
            return true;
        }
        EditBoxInputTarget target = this.controlify$currentLineTarget();
        return target != null && target.acceptKeyCode(keycode, scancode, modifiers);
        //?} else {
        /*
        if (keycode == InputConstants.KEY_RETURN) {
            this.onDone();
            return true;
        }
        if (this.signField == null) return false;
        return this.signField.keyPressed(new net.minecraft.client.input.KeyEvent(keycode, scancode, modifiers));
        *///?}
    }

    @Override
    public boolean controlify$supportsCopying() {
        return true;
    }

    @Override
    public boolean controlify$copy() {
        //? if >=26 {
        EditBoxInputTarget target = this.controlify$currentLineTarget();
        return target != null && target.copy();
        //?} else {
        /* 
        if (this.signField == null) return false;

        minecraft.keyboardHandler.setClipboard(this.messages[this.line]);
        return true;
        *///?}
    }

    @Override
    public boolean controlify$supportsCursorMovement() {
        return true;
    }

    @Override
    public boolean controlify$moveCursor(int amount) {
        //? if >=26 {
        EditBoxInputTarget target = this.controlify$currentLineTarget();
        return target != null && target.moveCursor(amount);
        //?} else {
        /* 
        if (this.signField == null) return false;

        this.signField.moveByChars(amount);
        return true;
        *///?}
    }

    @Override
    public ScreenProcessor<?> screenProcessor() {
        return screenProcessor;
    }

    //? if >=26 {
    @Unique
    private void controlify$moveLine(int direction) {
        if (this.controlify$lines.isEmpty()) return;

        int focusedLine = this.controlify$lines.indexOf(this.getFocused());
        int currentLine = this.keyboard == null && focusedLine >= 0 ? focusedLine : this.controlify$currentLine;
        EditBox current = this.controlify$lines.get(currentLine);
        current.setFocused(false);
        this.controlify$currentLine = Math.floorMod(currentLine + direction, this.controlify$lines.size());
        EditBox next = this.controlify$lines.get(this.controlify$currentLine);
        if (this.keyboard == null) {
            this.setFocused(next);
        } else {
            next.setFocused(true);
        }
        next.moveCursorToEnd(false);
    }

    @Unique
    private @Nullable EditBoxInputTarget controlify$currentLineTarget() {
        if (this.controlify$lines.isEmpty()) return null;
        return new EditBoxInputTarget(this.controlify$lines.get(this.controlify$currentLine));
    }
    //?}
}
