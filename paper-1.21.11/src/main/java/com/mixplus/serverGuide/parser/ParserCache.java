package com.mixplus.serverGuide.parser;

import com.mixplus.serverGuide.common.storage.ParserMode;
import net.kyori.adventure.text.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParserCache {

    private final Map<ParserMode, Map<String, List<Component>>> cache = new LinkedHashMap<>();

    public void set(ParserMode mode, String id, List<Component> message) {

        this.cache.computeIfAbsent(mode, k -> new LinkedHashMap<>())
                .put(getKey(mode, id), message);

    }

    public List<Component> get(ParserMode mode, String id) {
        Map<String, List<Component>> modeCache = cache.get(mode);

        if (modeCache == null) {
            return null;
        }



        return modeCache.get(
                getKey(mode, id)
        );
    }

    public boolean contains(ParserMode mode, String id) {
        Map<String, List<Component>> modeCache = cache.get(mode);

        if (modeCache == null) {
            return false;
        }

        return modeCache.containsKey(getKey(mode, id));
    }

    public void clear() {
        this.cache.clear();
    }

    private String getKey(ParserMode mode, String id) {
        return switch (mode) {
            case Info -> "info";
            case Rule -> "rule";
            case Infos, Rules -> id;
        };
    }
}
