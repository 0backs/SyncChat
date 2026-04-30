package org.Pursar.syncChatProxy.handler;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import org.Pursar.syncChatProxy.SyncChatProxy;
import org.slf4j.Logger;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public class MessageHandler {

    private final ProxyServer server;
    private final Logger logger;

    public MessageHandler(ProxyServer server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    @Subscribe
    public void onPluginMessage(PluginMessageEvent event) {
        if (!event.getIdentifier().equals(SyncChatProxy.CHANNEL)) {
            return;
        }

        if (!(event.getSource() instanceof ServerConnection)) {
            return;
        }

        event.setResult(PluginMessageEvent.ForwardResult.handled());
        byte[] raw = event.getData();

        try {
            for (RegisteredServer rs : server.getAllServers()) {
                rs.sendPluginMessage(SyncChatProxy.CHANNEL, raw);
            }
        } catch (Exception e) {
            logger.error("플러그인 메시지 처리 중, 오류가 발생했습니다. : ", e);
        }
    }
}
