package com.mixplus.serverGuide.common.parser;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TextParser {

    public Component parser(
            String text,
            NamedTextColor defaultColor,
            Map<String, Object> method
    ) {
        NamedTextColor currentColor = defaultColor;
        Component parsedComponent = Component.empty();

        int index = 0;
        while (index < text.length()) {
            NamedTextColor foundColor = null;

            //method
            String foundMethod = null;
            int methodEnd = -1;

            for (String key : method.keySet()) {
                String startTag = "<$%s>".formatted(key);

                if (text.startsWith(startTag, index)) {
                    String endTag = "<$/%s>".formatted(key);

                    foundMethod = key;
                    methodEnd = text.indexOf(endTag, index + startTag.length());

                    break;
                }

            }

            if (foundMethod != null && methodEnd != -1) {
                String startTag = "<$%s>".formatted(foundMethod);
                String endTag = "</$%s>".formatted(foundMethod);

                int contentStart = index + startTag.length();

                String content = text.substring(contentStart, methodEnd);

                Component methodComponent = parser(
                        content,
                        currentColor,
                        Map.of()
                );

                Object methodDataValue = method.get(foundMethod);

                if (methodDataValue instanceof Map<?, ?> methodData) {

                    methodComponent = applyHover(
                            methodComponent,
                            methodData.get("hover"),
                            defaultColor
                    );

                    methodComponent = applyClick(
                            methodComponent,
                            methodData.get("click")
                    );
                }


                parsedComponent = parsedComponent.append(methodComponent);
                index = methodEnd + endTag.length();
                continue;

            }

            //color
            for (NamedTextColor color : NamedTextColor.NAMES.values()) {
                if (text.startsWith("<%s>".formatted(color.toString()), index)) {
                    foundColor = color;
                    break;
                }

            }


            if (foundColor != null) {
                currentColor = foundColor;
                String tag = "<%s>".formatted(foundColor);
                index += tag.length();
            } else {
                char c = text.charAt(index);
                parsedComponent = parsedComponent.append(Component.text(c, currentColor));
                index++;
            }

        }

        return parsedComponent;
    }

    private Component applyHover(
            Component component,
            Object hoverData,
            NamedTextColor defaultColor
    ) {
        if (!(hoverData instanceof List<?> hoverList)) {
            return component;
        }

        if (hoverList.isEmpty()) {
            return component;
        }

        Component hoverComponent = Component.empty();

        for (Object hover : hoverList) {
            if (!(hover instanceof String hoverText)) {
                continue;
            }

            if (!hoverComponent.equals(Component.empty())) {
                hoverComponent = hoverComponent.append(Component.newline());
            }

            hoverComponent = hoverComponent.append(
                    parser(hoverText, defaultColor, Map.of())
            );
        }


        return component.hoverEvent(
                HoverEvent.showText(hoverComponent)
        );
    }

    private Component applyClick(
            Component component,
            Object clickData
    ) {
        if (!(clickData instanceof Map<?, ?> clickMap)) {
            return component;
        }

        if (clickMap.isEmpty()) {
            return component;
        }

        Object typeValue = clickMap.get("type");
        Object valueValue = clickMap.get("value");

        if (!(typeValue instanceof String type && valueValue instanceof String value)) {
            return component;
        }


        return switch (type.toLowerCase(Locale.ROOT)) {
            case "url" -> component.clickEvent(
                    ClickEvent.openUrl(value)
            );

            case "command" -> component.clickEvent(
                    ClickEvent.runCommand(value)
            );

            case "copy" -> component.clickEvent(
                    ClickEvent.copyToClipboard(value)
            );

            default -> component;
        };
    }
}
