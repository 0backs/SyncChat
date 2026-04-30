package org.Pursar.syncChat.listener;

import com.google.gson.JsonObject;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.Pursar.syncChat.SyncChat;
import org.Pursar.syncChat.manager.ConfigManager;
import org.Pursar.syncChat.manager.JsonManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class PluginListener implements PluginMessageListener {

    private final SyncChat plugin;
    private final ConfigManager configManager;
    private final JsonManager jsonManager;

    public PluginListener(SyncChat plugin) {
        this.plugin = plugin;
        this.configManager = plugin.getConfigManager();
        this.jsonManager = plugin.getJsonManager();
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] data) {
        if (!channel.equals(SyncChat.CHANNEL)) {
            return;
        }

        JsonObject json = jsonManager.deserialize(data);

        String sender = json.get("player").getAsString();
        String message = json.get("message").getAsString();
        String format = configManager.getFormat()
                .replace("%player%", sender)
                .replace("%message%", message);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            Bukkit.broadcast(LegacyComponentSerializer.legacyAmpersand().deserialize(format));
        });
    }
}
