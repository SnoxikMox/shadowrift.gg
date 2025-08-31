package eu.snoxmox.common.menu;

import eu.snoxmox.common.menu.holder.MenuHolder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;
import java.util.function.Consumer;

public class MenuBuilder extends Menu {

    private final Inventory inventory;

    public MenuBuilder(String title, InventoryType type, int size) {
        super(title, type, size);
        this.inventory = super.build();
    }

    public MenuBuilder(String title, int size) {
        super(title, size);
        this.inventory = super.build();
    }

    public MenuBuilder addItem(int slot, ItemStack itemStack) {
        if (slot < 0 || slot >= inventory.getSize()) {
            throw new IndexOutOfBoundsException("Slot " + slot + " is out of bounds for inventory size " + inventory.getSize());
        }
        inventory.setItem(slot, itemStack);
        return this;
    }

    public MenuBuilder addItem(ItemStack itemStack) {
        int slot = inventory.firstEmpty();
        if (slot == -1) {
            Bukkit.getLogger().warning("No empty slot available in inventory(" +
                    ((MenuHolder) Objects.requireNonNull(inventory.getHolder())).getMenu().getTitle() +") of size " + inventory.getSize() + ". Item not added: " + itemStack);
            return this;
        }
        inventory.setItem(slot, itemStack);
        return this;
    }

    public MenuBuilder addItem(int slot, ItemStack itemStack, Consumer<InventoryClickEvent> action) {
        addItem(slot, itemStack);
        setItemsAction(slot, action);
        return this;
    }

    public MenuBuilder addItem(ItemStack itemStack, Consumer<InventoryClickEvent> action) {
        int slot = inventory.firstEmpty();
        if (slot == -1) {
            Bukkit.getLogger().warning("No empty slot available in inventory(" +
                    ((MenuHolder) Objects.requireNonNull(inventory.getHolder())).getMenu().getTitle() +") of size " + inventory.getSize() + ". Item not added: " + itemStack);
            return this;
        }
        inventory.setItem(slot, itemStack);
        setItemsAction(slot, action);
        return this;
    }

    public void open(Player player) {
        player.openInventory(inventory);
    }

}
