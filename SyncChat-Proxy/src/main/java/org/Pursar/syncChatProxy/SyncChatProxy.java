package org.Pursar.syncChatProxy;

import com.google.inject.Inject;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import org.Pursar.syncChatProxy.handler.MessageHandler;
import org.slf4j.Logger;

import java.nio.file.Path;

@Plugin(
        id = "syncchat-proxy",
         name = "SyncChat-Proxy",
        version = BuildConstants.VERSION,
        authors = {"Pursar"}
)
public class SyncChatProxy {

    public static final MinecraftChannelIdentifier CHANNEL = MinecraftChannelIdentifier.from("syncchat:main");

    private final ProxyServer server;
    private final Logger logger;
    private final Path dataDirectory;

    @Inject
    public SyncChatProxy(ProxyServer server, Logger logger, @DataDirectory Path dataDirectory) {
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }

    @Subscribe
    public void onProxyInit(ProxyInitializeEvent event) {
        server.getChannelRegistrar().register(CHANNEL);
        server.getEventManager().register(this, new MessageHandler(server, logger));

        logger.info("플러그인이 활성화 되었습니다.");
    }
}
