package dev.isxander.controlify.mixins.core;

import dev.isxander.controlify.utils.render.GuiRenderStateSink;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

//? if >=26 {
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
//?} elif >=1.21.6 {
/*import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
*///?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
*///?}

//? if >=26 {
@Mixin(GuiGraphicsExtractor.class)
public class GuiGraphicsMixin implements GuiRenderStateSink {
    @Shadow @Final private GuiRenderState guiRenderState;
    @Override
    public void controlify$submit(GuiElementRenderState renderState) {
        this.guiRenderState.addGuiElement(renderState);
    }

    @Override
    public ScreenRectangle controlify$peekScissorStack() {
        return net.minecraft.client.gui.navigation.ScreenRectangle.empty();
    }
}
//?} elif >=1.21.6 {
/*@Mixin(GuiGraphics.class)
public class GuiGraphicsMixin implements GuiRenderStateSink {
    @Shadow @Final private GuiRenderState guiRenderState;

    @Override
    public void controlify$submit(GuiElementRenderState renderState) {
        this.guiRenderState.submitGuiElement(renderState);
    }

    @Shadow @Final private GuiGraphics.ScissorStack scissorStack;

    @Override
    public ScreenRectangle controlify$peekScissorStack() {
        return this.scissorStack.peek();
    }
}
*///?} else {
/*@Mixin(GuiGraphics.class)
public class GuiGraphicsMixin implements GuiRenderStateSink {
    @Shadow
    @Final
    private MultiBufferSource.BufferSource bufferSource;

    @Override
    public MultiBufferSource controlify$bufferSource() {
        return this.bufferSource;
    }
}
*///?}

