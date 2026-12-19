package com.mixplus.serverGuide.commands;

import com.mixplus.library.utils.StringUtils;
import com.mixplus.serverGuide.common.storage.ParserMode;
import com.mixplus.serverGuide.common.storage.ServerGuideConfig;
import com.mixplus.serverGuide.parser.TextParser;
import com.mixplus.serverGuide.sender.GuideSender;
import com.mixplus.serverGuide.storage.FileConfigStorage;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class RuleCommand implements CommandExecutor, TabCompleter {
    private final FileConfigStorage fileConfigStorage;
    private final GuideSender guideSender;

    public RuleCommand(FileConfigStorage fileConfigStorage, GuideSender guideSender) {
        this.fileConfigStorage = fileConfigStorage;
        this.guideSender = guideSender;

    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String @NotNull [] args
    ) {
        ServerGuideConfig serverGuideConfig = fileConfigStorage.get();
        Map<String, Object> method = serverGuideConfig.method();

        if (args.length != 1) {
            return guideSender.send(
                    sender,
                    null,
                    ParserMode.Rule
            );
        }

        return guideSender.send(
                sender,
                args[0],
                ParserMode.Rules
        );
    }

    @Override
    public List<String> onTabComplete(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String @NotNull [] args
    ) {
        if (args.length != 1) {
            return List.of();
        }

        return StringUtils.filter.startsWith(
                fileConfigStorage.get().rules().keySet(),
                args[0],
                true,
                true
        );
    }
}
