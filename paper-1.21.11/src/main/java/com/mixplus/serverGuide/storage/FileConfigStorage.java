package com.mixplus.serverGuide.storage;


import com.mixplus.library.utils.MapUtils;
import com.mixplus.serverGuide.common.storage.ConfigStorage;
import com.mixplus.serverGuide.common.storage.ServerGuideConfig;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class FileConfigStorage implements ConfigStorage {
    private final JavaPlugin plugin;
    private FileConfiguration fileConfiguration;
    private ServerGuideConfig serverGuideConfig;

    private final List<String> rule = new LinkedList<>();
    private final Map<String, List<String>> rules = new LinkedHashMap<>();

    private final List<String> info = new LinkedList<>();
    private final Map<String, List<String>> infos = new LinkedHashMap<>();

    private final Map<String, Object> method = new LinkedHashMap<>();

    public FileConfigStorage(JavaPlugin plugin) {
        this.plugin = plugin;
        this.fileConfiguration = plugin.getConfig();

        plugin.saveResource("config.yml", false);

    }

    @Override
    public void save() {
        plugin.saveConfig();

    }

    @Override
    public void load() {
        this.allClear();

        this.rule.addAll(fileConfiguration.getStringList("rule"));
        this.info.addAll(fileConfiguration.getStringList("info"));

        ConfigurationSection methodSection = fileConfiguration.getConfigurationSection("method");

        if (methodSection != null) {
            method.putAll(toMap(methodSection));
        }

        ConfigurationSection rulesSection = fileConfiguration.getConfigurationSection("rules");

        if (rulesSection != null) {
            rules.putAll(MapUtils.convertValues(
                    toMap(rulesSection),
                    value -> {
                        if (value instanceof List<?> list) {
                            return list.stream()
                                    .map(String.class::cast)
                                    .toList();
                        }

                        throw new IllegalArgumentException(
                                "Expected List<String>, got: " + value.getClass()
                        );
                    }
            ));
        }

        ConfigurationSection infosSection = fileConfiguration.getConfigurationSection("infos");

        if (infosSection != null) {
            infos.putAll(MapUtils.convertValues(
                    toMap(infosSection),
                    value -> {
                        if (value instanceof List<?> list) {
                            return list.stream()
                                    .map(String.class::cast)
                                    .toList();
                        }

                        throw new IllegalArgumentException(
                                "Expected List<String>, got: " + value.getClass()
                        );
                    }
            ));
        }

        this.serverGuideConfig = new ServerGuideConfig(
                rule,
                rules,
                info,
                infos,
                method
        );

    }

    @Override
    public void reload() {
        plugin.reloadConfig();
        this.fileConfiguration = plugin.getConfig();
        this.load();

    }

    @Override
    public void setRule(List<String> rule) {
        this.rule.clear();
        this.rule.addAll(rule);

        fileConfiguration.set("rule", rule);
    }

    @Override
    public void setInfo(List<String> info) {
        this.info.clear();
        this.info.addAll(info);

        this.fileConfiguration.set("info", info);
    }

    @Override
    public void setMethod(Map<String, Object> method) {
        this.method.clear();
        this.method.putAll(method);

        this.fileConfiguration.set("method", method);
    }

    @Override
    public ServerGuideConfig get() {
        return serverGuideConfig;
    }

    @Override
    public void allClear() {
        this.rule.clear();
        this.info.clear();
        this.method.clear();

    }

    private Map<String, Object> toMap(ConfigurationSection section) {
        Map<String, Object> result = new LinkedHashMap<>();

        for (String key : section.getKeys(false)) {
            Object value = section.get(key);

            if (value instanceof ConfigurationSection child) {
                value = toMap(child);
            }

            result.put(key, value);
        }

        return result;
    }
}
