package eu.snoxmox.common.notice;

import org.bukkit.entity.Player;

public interface Notice {

    void send(Player player);

    void broadcast();

}
