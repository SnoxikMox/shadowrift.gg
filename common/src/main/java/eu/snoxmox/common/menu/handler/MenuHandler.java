package eu.snoxmox.common.menu.handler;

import eu.snoxmox.common.menu.holder.MenuHolder;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class MenuHandler implements Listener {

    @EventHandler
    void menuClickHandler(InventoryClickEvent event) {
        var inventory = event.getInventory();
        if (inventory.getHolder() == null) return;
        if (!(inventory.getHolder() instanceof MenuHolder menuHolder)) return;

        var slot = event.getRawSlot();
        if (slot < 0 || slot >= inventory.getSize()) return;

        var menu = menuHolder.getMenu();
        event.setCancelled(menu.isClickCancel());

        var action = menu.getItemsAction().get(slot);
        if (action != null) action.accept(event);
    }

}
