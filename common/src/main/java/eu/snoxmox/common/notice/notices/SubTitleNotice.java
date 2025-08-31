package eu.snoxmox.common.notice.notices;

import eu.snoxmox.common.chat.ColorUtil;
import eu.snoxmox.common.notice.Notice;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.time.Duration;

@RequiredArgsConstructor
public class SubTitleNotice implements Notice {


    private final String message;

    @Override
    public void send(Player player) {
        String[] parts = message.split("\n");
        String subTitle = parts.length > 1 ? parts[1] : parts[0];
        String title = parts.length > 1 ? parts[0] : "";
        Title toShow = Title.title(
                ColorUtil.color(title),
                ColorUtil.color(subTitle),
                Title.Times.times(
                        Duration.ofMillis(50 * 30),
                        Duration.ofMillis(50 * 70),
                        Duration.ofMillis(50 * 30)
                ));
        player.showTitle(toShow);
    }

    @Override
    public void broadcast() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            send(player);
        }
    }
}
