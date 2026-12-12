package com.mixplus.serverGuide.commands;

import com.mixplus.serverGuide.common.parser.TextParser;
import com.mixplus.serverGuide.storage.FileConfigStorage;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class InfoCommand implements CommandExecutor {
    private final TextParser textParser;
    private final FileConfigStorage fileConfigStorage;

    public InfoCommand(TextParser textParser, FileConfigStorage fileConfigStorage) {
        this.textParser = textParser;
        this.fileConfigStorage = fileConfigStorage;

    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String @NotNull [] args
    ) {
        for (String text : fileConfigStorage.get().info()) {
            sender.sendMessage(
                    textParser.parser(text, NamedTextColor.WHITE, fileConfigStorage.get().method())
            );

        }

        return true;
    }
}
