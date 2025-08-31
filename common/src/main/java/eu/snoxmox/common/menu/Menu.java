package eu.snoxmox.common.menu;

import eu.snoxmox.common.chat.ColorUtil;
import eu.snoxmox.common.menu.holder.MenuHolder;
import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class Menu {

    @Getter protected final Component title;
    protected final InventoryType type;
    protected final int size;
    @Getter@Setter private boolean clickCancel = true;
    @Getter protected ConcurrentHashMap<Integer, Consumer<InventoryClickEvent>> itemsAction = new ConcurrentHashMap<>();

    public Menu(String title, InventoryType type, int size) {
        this.title = ColorUtil.color(title);
        this.type = type;
        this.size = size;
    }

    public Menu(String title, int size) {
        this.title = ColorUtil.color(title);
        this.type = InventoryType.CHEST;
        this.size = size;
    }

    public Inventory build() {
        return new MenuHolder(this, size, title).getInventory();
    }

    protected void setItemsAction(int slot, Consumer<InventoryClickEvent> action) {
        if (itemsAction == null) {
            itemsAction = new ConcurrentHashMap<>();
        }
        itemsAction.put(slot, action);
    }


}
