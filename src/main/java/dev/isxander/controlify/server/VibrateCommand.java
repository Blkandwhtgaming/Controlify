package dev.isxander.controlify.server;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import dev.isxander.controlify.platform.network.SidedNetworkApi;
import dev.isxander.controlify.rumble.RumbleSource;
import dev.isxander.controlify.rumble.RumbleState;
import dev.isxander.controlify.server.packets.EntityVibrationPacket;
import dev.isxander.controlify.server.packets.OriginVibrationPacket;
import dev.isxander.controlify.server.packets.VibrationPacket;
import dev.isxander.controlify.utils.CUtil;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
//? if >=26 {
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
//?} else {
/*import net.minecraft.commands.SharedSuggestionProvider;
*///?}
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
//? if >=26 {
import net.minecraft.commands.arguments.FloatArgument;
import net.minecraft.commands.arguments.IntegerArgument;
//?} else {
/*import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
*///?}
//? if >=26 {
import net.minecraft.commands.suggestions.SuggestionProviders;
//?} else {
/*import net.minecraft.commands.synchronization.SuggestionProviders;
*///?}
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;

public class VibrateCommand {
    private static final SuggestionProvider<CommandSourceStack> SOURCES_SUGGESTION = //? if >=26 {
            (context, builder) -> builder.buildFuture();
    //?} else {
    /*SuggestionProviders.register(
            CUtil.rl("vibration_sources"),
            (context, builder) -> SharedSuggestionProvider.suggestResource(
                    RumbleSource.values().stream()
                            .map(RumbleSource::id)
                            .toList(),
                    builder
            )
    );
    *///?}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("vibratecontroller")
                        //? if >=26 {
                        .requires(net.minecraft.commands.Commands.hasPermission(net.minecraft.commands.CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        //?} else {
                        /*.requires(source -> source.hasPermission(2))
                        *///?}
                        .then(
                                Commands.argument("receivers", EntityArgument.players())
                                        .then(
                                                Commands.argument("low_freq_vibration", floatArg(0, 1))
                                                        .then(
                                                                Commands.argument("high_freq_vibration", floatArg(0, 1))
                                                                        .then(
                                                                                Commands.argument("duration", integerArg(1))
                                                                                        .then(
                                                                                                Commands.literal("static")
                                                                                                        .executes(context -> vibrateStatic(
                                                                                                                context.getSource(),
                                                                                                                EntityArgument.getPlayers(context, "receivers"),
                                                                                                                getFloat(context, "low_freq_vibration"),
                                                                                                                getFloat(context, "high_freq_vibration"),
                                                                                                                getInteger(context, "duration"),
                                                                                                                RumbleSource.MASTER
                                                                                                        ))
                                                                                        )
                                                                                        .then(
                                                                                                Commands.literal("positioned")
                                                                                                        .then(
                                                                                                                Commands.argument("range", floatArg(0))
                                                                                                                        .then(
                                                                                                                                Commands.argument("position", Vec3Argument.vec3(true))
                                                                                                                                        .executes(context -> vibrateFromOrigin(
                                                                                                                                                context.getSource(),
                                                                                                                                                EntityArgument.getPlayers(context, "receivers"),
                                                                                                                                                Vec3Argument.getVec3(context, "position"),
                                                                                                                                                getFloat(context, "range"),
                                                                                                                                                getInteger(context, "duration"),
                                                                                                                                                getFloat(context, "low_freq_vibration"),
                                                                                                                                                getFloat(context, "high_freq_vibration"),
                                                                                                                                                RumbleSource.MASTER
                                                                                                                                        ))
                                                                                                                        )
                                                                                                                        .then(
                                                                                                                                Commands.argument("entity", EntityArgument.entity())
                                                                                                                                        .executes(context -> vibrateFromEntity(
                                                                                                                                                context.getSource(),
                                                                                                                                                EntityArgument.getPlayers(context, "receivers"),
                                                                                                                                                EntityArgument.getEntity(context, "entity"),
                                                                                                                                                getFloat(context, "range"),
                                                                                                                                                getInteger(context, "duration"),
                                                                                                                                                getFloat(context, "low_freq_vibration"),
                                                                                                                                                getFloat(context, "high_freq_vibration"),
                                                                                                                                                RumbleSource.MASTER
                                                                                                                                        ))
                                                                                                                        )
                                                                                                        )

                                                                                        )
                                                                        )
                                                        )
                                        )
                        )
        );
    }

    private static int vibrateStatic(
            CommandSourceStack source,
            Collection<ServerPlayer> targets,
            float lowFreqMagnitude, float highFreqMagnitude,
            int durationTicks,
            RumbleSource rumbleSource
    ) {
        RumbleState[] frames = new RumbleState[durationTicks];
        Arrays.fill(frames, new RumbleState(lowFreqMagnitude, highFreqMagnitude));

        VibrationPacket packet = new VibrationPacket(rumbleSource, frames);
        for (var player : targets) {
            SidedNetworkApi.S2C().sendPacket(player, VibrationPacket.CHANNEL, packet);
        }

        source.sendSuccess(
                () -> targets.size() == 1
                        ? Component.translatable("controlify.command.vibratecontroller.static.single")
                        : Component.translatable("controlify.command.vibratecontroller.static.multiple", targets.size()),
                true
        );

        return targets.size();
    }

    private static int vibrateFromOrigin(
            CommandSourceStack source,
            Collection<ServerPlayer> targets,
            Vec3 origin,
            float effectRange, int duration,
            float lowFreqMagnitude, float highFreqMagnitude,
            RumbleSource rumbleSource
    ) {
        RumbleState state = new RumbleState(lowFreqMagnitude, highFreqMagnitude);

        OriginVibrationPacket packet = new OriginVibrationPacket(origin.toVector3f(), effectRange, duration, state, rumbleSource);
        for (var player : targets) {
            SidedNetworkApi.S2C().sendPacket(player, OriginVibrationPacket.CHANNEL, packet);
        }

        source.sendSuccess(
                () -> targets.size() == 1
                        ? Component.translatable("controlify.command.vibratecontroller.pos.single", formatDouble(origin.x), formatDouble(origin.y), formatDouble(origin.z))
                        : Component.translatable("controlify.command.vibratecontroller.pos.multiple", targets.size(), formatDouble(origin.x), formatDouble(origin.y), formatDouble(origin.z)),
                true
        );

        return targets.size();
    }

    private static int vibrateFromEntity(
            CommandSourceStack source,
            Collection<ServerPlayer> targets,
            Entity origin,
            float effectRange, int duration,
            float lowFreqMagnitude, float highFreqMagnitude,
            RumbleSource rumbleSource
    ) {
        RumbleState state = new RumbleState(lowFreqMagnitude, highFreqMagnitude);

        EntityVibrationPacket packet = new EntityVibrationPacket(origin.getId(), effectRange, duration, state, rumbleSource);
        for (var player : targets) {
            SidedNetworkApi.S2C().sendPacket(player, EntityVibrationPacket.CHANNEL, packet);
        }

        source.sendSuccess(
                () -> targets.size() == 1
                        ? Component.translatable("controlify.command.vibratecontroller.entity.single", origin.getDisplayName())
                        : Component.translatable("controlify.command.vibratecontroller.entity.multiple", targets.size(), origin.getDisplayName()),
                true
        );

        return targets.size();
    }

    private static ArgumentType<Float> floatArg(float min, float max) {
        //? if >=26 {
        return FloatArgument.floatArg(min, max);
        //?} else {
        /*return FloatArgumentType.floatArg(min, max);
        *///?}
    }

    private static ArgumentType<Float> floatArg(float min) {
        //? if >=26 {
        return FloatArgument.floatArg(min);
        //?} else {
        /*return FloatArgumentType.floatArg(min);
        *///?}
    }

    private static ArgumentType<Integer> integerArg(int min) {
        //? if >=26 {
        return IntegerArgument.integer(min);
        //?} else {
        /*return IntegerArgumentType.integer(min);
        *///?}
    }

    private static float getFloat(CommandContext<?> context, String name) {
        //? if >=26 {
        return FloatArgument.getFloat(context, name);
        //?} else {
        /*return FloatArgumentType.getFloat(context, name);
        *///?}
    }

    private static int getInteger(CommandContext<?> context, String name) {
        //? if >=26 {
        return IntegerArgument.getInteger(context, name);
        //?} else {
        /*return IntegerArgumentType.getInteger(context, name);
        *///?}
    }

    private static String formatDouble(double d) {
        return String.format(Locale.ROOT, "%f", d);
    }
}
