package com.mixplus.serverGuide.commands;

import com.mixplus.serverGuide.storage.FileConfigStorage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import javax.naming.Name;
import java.util.Locale;

public class ServerGuideCommand implements CommandExecutor {
    private final FileConfigStorage fileConfigStorage;

    public ServerGuideCommand(FileConfigStorage fileConfigStorage) {
        this.fileConfigStorage = fileConfigStorage;

    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String @NotNull [] args
    ) {
        if (args.length != 1) {
            return true;
        }

        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "reload" -> {
                fileConfigStorage.reload();
                sender.sendMessage(Component.text(
                        "Config reloaded", NamedTextColor.GREEN
                        )
                );
            }
        }

        return true;
    }
}
