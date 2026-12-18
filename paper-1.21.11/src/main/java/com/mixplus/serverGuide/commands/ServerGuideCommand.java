package com.mixplus.serverGuide.commands;

import com.mixplus.library.utils.StringUtils;
import com.mixplus.serverGuide.storage.FileConfigStorage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class ServerGuideCommand implements CommandExecutor, TabCompleter {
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

    @Override
    public List<String> onTabComplete(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String @NotNull [] args
    ) {
        if (args.length == 1) {
            return StringUtils.filter.startsWith(
                    List.of("reload"),
                    args[0],
                    true,
                    true
            );
        }

        return List.of();
    }
}
