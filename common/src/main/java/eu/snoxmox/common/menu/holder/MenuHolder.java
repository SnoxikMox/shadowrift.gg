package eu .snoxmox.common.menu.holder;

import eu.snoxmox.common.menu.Menu;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.jetbrains.annotations.NotNull;

public final class MenuHolder implements InventoryHolder {

    @Getter private final Menu menu;
    private final Inventory inventory;

    public MenuHolder(Menu menu, int size, Component title) {
        this.menu = menu;
        this.inventory = Bukkit.createInventory(this, size, title);
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }
}
