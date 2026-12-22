package dev.isxander.controlify.mixins.feature.screenop.impl.outofgame;

import dev.isxander.controlify.screenop.ScreenProcessor;
import dev.isxander.controlify.screenop.ScreenProcessorProvider;
import dev.isxander.controlify.screenop.compat.vanilla.PauseScreenProcessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.network.chat.CommonComponents;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PauseScreen.class)
public class PauseScreenMixin implements ScreenProcessorProvider {
    //? if >=26 {
    //?} else {
    @Shadow private @Nullable Button disconnectButton;
    //?}

    @Unique private final PauseScreenProcessor processor =
            new PauseScreenProcessor((PauseScreen) (Object) this, this::controlify$getDisconnectButton);

    @Unique
    private @Nullable Button controlify$getDisconnectButton() {
        //? if >=26 {
        var disconnectLabel = CommonComponents.disconnectButtonLabel(Minecraft.getInstance().isLocalServer());
        return ((PauseScreen) (Object) this).children().stream()
                .filter(Button.class::isInstance)
                .map(Button.class::cast)
                .filter(button -> button.getMessage().equals(disconnectLabel))
                .findFirst()
                .orElse(null);
        //?} else {
        /*return disconnectButton;
        *///?}
    }

    @Override
    public ScreenProcessor<?> screenProcessor() {
        return processor;
    }
}
