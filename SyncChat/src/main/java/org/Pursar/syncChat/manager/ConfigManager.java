package org.Pursar.syncChat.manager;

import org.Pursar.syncChat.SyncChat;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {

    private final SyncChat plugin;
    private final FileConfiguration config;

    private String format;

    public ConfigManager(SyncChat plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();

        loadConfig();
    }

    private void loadConfig() {
        this.format = config.getString("format", "&f%player% &7: &e%message%");
    }

    public void reloadConfig() {
        plugin.reloadConfig();
        loadConfig();
    }

    public String getFormat() {
        return format;
    }
}
