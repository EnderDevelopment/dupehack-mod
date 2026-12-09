package com.example.dupecommand;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("dupe")
                        .requires(source -> source.hasPermission(2))
                        .executes(context -> {
                            ServerPlayer player = context.getSource().getPlayerOrException();
                            ItemStack held = player.getMainHandItem();
                            if (held.isEmpty()) {
                                context.getSource().sendFailure(Component.literal("You are not holding any item."));
                                return 0;
                            }
                            ItemStack duped = held.copy();
                            player.getInventory().placeItemBackInInventory(duped);
                            final int count = duped.getCount();
                            final String name = held.getItem().getName(held).getString();
                            context.getSource().sendSuccess(() -> Component.literal(
                                    "Duplicated " + count + "x " + name), false);
                            return Command.SINGLE_SUCCESS;
                        })));
    }
}
