package org.Pursar.syncChat.command;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.Pursar.syncChat.SyncChat;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AdminCommand implements CommandExecutor {

    private final SyncChat plugin;

    public AdminCommand(SyncChat plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender cs, Command cmd, String label, String[] args) {
        if (!(cs instanceof Player player)) {
            cs.sendMessage("플레이어만 입력이 가능합니다.");
            return false;
        }

        if (!player.hasPermission("syncchat.admin")) {
            player.sendMessage(Component.text("명령어를 사용할 권한이 없습니다.", NamedTextColor.RED));
            return false;
        }

        plugin.getConfigManager().reloadConfig();
        player.sendMessage(Component.text("콘피그를 다시 불러왔습니다.", NamedTextColor.GREEN));
        return true;
    }
}
