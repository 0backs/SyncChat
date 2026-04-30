package org.Pursar.syncChat.listener;

import com.google.gson.JsonObject;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.Pursar.syncChat.SyncChat;
import org.Pursar.syncChat.manager.JsonManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class ChatListener implements Listener {

    private final SyncChat plugin;
    private final JsonManager jsonManager;

    public ChatListener(SyncChat plugin) {
        this.plugin = plugin;
        this.jsonManager = plugin.getJsonManager();
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    private void onChat(AsyncChatEvent event) {
        event.setCancelled(true);

        Player player = event.getPlayer();
        String message = PlainTextComponentSerializer.plainText().serialize(event.message());

        JsonObject json = new JsonObject();
        json.addProperty("player", player.getName());
        json.addProperty("message", message);

        byte[] data = jsonManager.serialize(json);
        player.sendPluginMessage(plugin, SyncChat.CHANNEL, data);
    }
}
