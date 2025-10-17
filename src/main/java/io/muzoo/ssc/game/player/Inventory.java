package io.muzoo.ssc.game.player;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.items.Weapon;

import java.util.List;
import java.util.ArrayList;

public class Inventory {

    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    // Case/space-insensitive match (handles "healing potion" / "HealingPotion" / "Healing  Potion")
    private String norm(String s) {
        return s == null ? "" : s.toLowerCase().replaceAll("\\s+", "");
    }

    public Item findItem(String name) {
        String target = norm(name);
        for (Item item: items) {
            if (norm(item.getName()).equals(target)) {
                return item;
            }
        }
        return null;
    }

    // To find key
    public boolean hasItem(String name) {
        return findItem(name) != null;
    }

    // find Weapon
    public Weapon findWeaponByName(String weaponName) {
        for (Item item : items) {
            if (item instanceof Weapon && item.getName().equalsIgnoreCase(weaponName)) {
                return (Weapon) item;
            }
        }
        return null;
    }

    public Item findByName(String name) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<Item> getItems() {
        return items;
    }

    public void restoreItems() {
        if (items == null || items.isEmpty()) return;

        List<Item> rebuilt = new ArrayList<>();
        for (Item item : items) {
            if (item == null || item.getName() == null) continue;
            Item recreated = ItemFactory.createItem(item.getName().toLowerCase().replaceAll("[^a-z0-9]", ""));
            if (recreated != null) {
                rebuilt.add(recreated);
            } else {
                System.out.println("⚠️ Unknown inventory item: " + item.getName());
            }
        }
        items = rebuilt;
    }

}
