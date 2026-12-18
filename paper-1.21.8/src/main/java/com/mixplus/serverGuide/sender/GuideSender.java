package com.mixplus.serverGuide.sender;

import com.mixplus.serverGuide.parser.TextParser;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.Map;


public class GuideSender {
    private final TextParser textParser;

    public GuideSender(TextParser textParser) {
        this.textParser = textParser;

    }

    public boolean send(
            CommandSender sender,
            List<String> message,
            Map<String, Object> method
    ) {
        if (message == null) {
            sender.sendMessage(Component.text(
                    "The requested entry was not found.",
                    NamedTextColor.RED
            ));
            return true;
        }

        for (String text : message) {
            sender.sendMessage(
                    textParser.parser(text, NamedTextColor.WHITE, method)
            );
        }

        return true;
    }
}
