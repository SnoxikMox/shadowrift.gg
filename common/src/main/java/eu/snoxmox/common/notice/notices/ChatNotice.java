package eu.snoxmox.common.notice.notices;

import eu.snoxmox.common.chat.ColorUtil;
import eu.snoxmox.common.notice.Notice;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class ChatNotice implements Notice {

    private final String message;

    @Override
    public void send(Player player) {
        player.sendMessage(ColorUtil.color(message));
    }

    @Override
    public void broadcast() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendMessage(ColorUtil.color(message));
        }
    }
}
