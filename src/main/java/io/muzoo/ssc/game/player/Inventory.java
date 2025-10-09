package io.muzoo.ssc.game.player;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.Weapon;

import java.util.List;
import java.util.ArrayList;

public class Inventory {

    private final List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public Item findItem(String name) {
        for (Item item: items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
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

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<Item> getItems() {
        return items;
    }
}
