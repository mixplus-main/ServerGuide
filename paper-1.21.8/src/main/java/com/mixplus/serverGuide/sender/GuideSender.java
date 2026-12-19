package com.mixplus.serverGuide.sender;

import com.mixplus.serverGuide.common.storage.ParserMode;
import com.mixplus.serverGuide.common.storage.ServerGuideConfig;
import com.mixplus.serverGuide.parser.ParserCache;
import com.mixplus.serverGuide.parser.TextParser;
import com.mixplus.serverGuide.storage.FileConfigStorage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;
import org.checkerframework.checker.units.qual.N;

import java.util.*;


public class GuideSender {
    private final TextParser textParser;
    private final FileConfigStorage fileConfigStorage;
    private final ParserCache parserCache;

    public GuideSender(
            TextParser textParser,
            FileConfigStorage fileConfigStorage,
            ParserCache parserCache
    ) {
        this.textParser = textParser;
        this.fileConfigStorage = fileConfigStorage;
        this.parserCache = parserCache;

    }

    public boolean send(
            CommandSender sender,
            String id,
            ParserMode mode
    ) {
        ServerGuideConfig serverGuideConfig = fileConfigStorage.get();
        Map<String, Object> method = serverGuideConfig.method();


        List<String> message = switch (mode) {
            case Info -> serverGuideConfig.info();
            case Rule -> serverGuideConfig.rule();

            case Infos -> serverGuideConfig.infos().get(id);
            case Rules -> serverGuideConfig.rules().get(id);
        };


        if (message == null) {
            sender.sendMessage(Component.text(
                    "The requested entry was not found.",
                    NamedTextColor.RED
            ));
            return true;
        }


        List<Component> parsedComponents = new LinkedList<>();
        if (!parserCache.contains(mode, id)) {
            List<Component> cacheComponents = new LinkedList<>();
            for (String text : message) {
                Component parsed = textParser.parser(text, NamedTextColor.WHITE, method);
                parsedComponents.add(
                        parsed
                );

                cacheComponents.add(parsed);
            }

            this.parserCache.set(mode, id, cacheComponents);

        } else {
            parsedComponents.addAll(parserCache.get(mode, id));
        }

        for (Component component : parsedComponents) {
            sender.sendMessage(component);
        }

        return true;
    }
}
