package org.Pursar.syncChat;

import org.Pursar.syncChat.command.AdminCommand;
import org.Pursar.syncChat.listener.ChatListener;
import org.Pursar.syncChat.listener.PluginListener;
import org.Pursar.syncChat.manager.ConfigManager;
import org.Pursar.syncChat.manager.JsonManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class SyncChat extends JavaPlugin {

    public static final String CHANNEL = "syncchat:main";

    private static SyncChat instance;

    private ConfigManager configManager;
    private JsonManager jsonManager;
    private PluginListener pluginListener;
    
    @Override
    public void onEnable() {
        saveDefaultConfig();

        instance = this;
        configManager = new ConfigManager(this);
        jsonManager = new JsonManager(this);
        pluginListener = new PluginListener(this);

        getServer().getMessenger().registerOutgoingPluginChannel(this, CHANNEL);
        getServer().getMessenger().registerIncomingPluginChannel(this, CHANNEL, pluginListener);

        getServer().getPluginManager().registerEvents(new ChatListener(this), this);

        getCommand("screload").setExecutor(new AdminCommand(this));

        getLogger().info("플러그인이 활성화 되었습니다.");
    }

    @Override
    public void onDisable() {
        getServer().getMessenger().unregisterOutgoingPluginChannel(this, CHANNEL);
        getServer().getMessenger().unregisterIncomingPluginChannel(this, CHANNEL, pluginListener);
        getLogger().info("플러그인이 비활성화 되었습니다.");
    }

    public static SyncChat getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public JsonManager getJsonManager() {
        return jsonManager;
    }
}
