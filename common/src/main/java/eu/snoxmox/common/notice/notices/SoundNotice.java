package eu.snoxmox.common.notice.notices;

import eu.snoxmox.common.notice.Notice;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class SoundNotice implements Notice {


    private final String message;

    @Override
    public void send(Player player) {
        player.playSound(player, Sound.valueOf(message), 1.0f, 1.0f);
    }

    @Override
    public void broadcast() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.playSound(player, Sound.valueOf(message), 1.0f, 1.0f);
        }
    }
}
