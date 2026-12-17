package com.storyteam.stfallingheads;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;

@SuppressWarnings("UnstableApiUsage")
public class FallingHeadsCommands {
    protected static final LiteralCommandNode<CommandSourceStack> root = Commands
            .literal("stfallingheads")
            .requires(sender -> sender.getSender().hasPermission("stfallingheads.reload"))
            .then(
                    Commands.literal("reload")
                            .executes((ctx) -> {
                                STFallingHeads.getInstance().reloadConfig();

                                sendMessage(ctx, "STFallingHeads configuration has been reloaded!", TextColor.color(76, 170, 76));
                                return 1;
                            })
            )
            .build();

    private static void sendMessage(CommandContext<CommandSourceStack> ctx, String message, TextColor color) {
        if (ctx.getSource().getExecutor() != null)
            ctx.getSource().getExecutor().sendMessage(
                    Component.text(message)
                            .color(color)
            );
    }
}
