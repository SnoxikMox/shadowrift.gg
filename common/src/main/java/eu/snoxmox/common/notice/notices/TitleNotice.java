package eu.snoxmox.common.notice.notices;

import eu.snoxmox.common.chat.ColorUtil;
import eu.snoxmox.common.notice.Notice;
import eu.snoxmox.common.notice.NoticeBuilder;
import eu.snoxmox.common.notice.NoticeType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.time.Duration;

@RequiredArgsConstructor
public class TitleNotice implements Notice {

    private final String message;

    @Override
    public void send(Player player) {
        String[] parts = message.split("\n");
        String title = parts[0];
        String subtitle = parts.length > 1 ? parts[1] : "";
        Title toShow = Title.title(
                ColorUtil.color(title),
                ColorUtil.color(subtitle),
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
