package io.muzoo.ssc.game.world;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.map.Gate;

import java.util.*;

public class WorldItemManager {

    private final Map<Gate, List<Item>> gateItems = new HashMap<>();

    public void addItemToGate(Gate gate, Item item) {
        gateItems.computeIfAbsent(gate, k -> new ArrayList<>()).add(item);
    }

    public void removeItemFromGate(Gate gate, Item item) {
        List<Item> items = gateItems.get(gate);
        if (items != null) {
            items.remove(item);
            if (items.isEmpty()) gateItems.remove(gate);
        }
    }

    public List<Item> getItemsInGate(Gate gate) {
        return gateItems.getOrDefault(gate, Collections.emptyList());
    }

    private String norm(String s) {
        return s == null ? "" : s.toLowerCase().replaceAll("[^a-z0-9]+", "");
    }

    public Item findItemInGate(Gate gate, String itemName) {
        String target = norm(itemName);
        for (Item item : getItemsInGate(gate)) {
            if (norm(item.getName()).equals(target)) return item;
        }
        return null;
    }

    public boolean canTakeItemsFromGate(Gate gate) {
        // First Seoul Version and Secret Chamber is allowed.
        if (gate.getName().equalsIgnoreCase("seoul") || gate.getName().equalsIgnoreCase("secret chamber")) {
            // for new seoul after gate 3
            if(gate.hasBoss()) {
                return gate.isBossDefeated();
            }
            return true;
        }
        // Other gates require boss defeat
        return gate.isBossDefeated();
    }

    public String getItemListString(Gate gate) {
        List<Item> items = getItemsInGate(gate);
        if (items.isEmpty()) return "No items here.";
        StringBuilder sb = new StringBuilder();
        for (Item i : items) sb.append(i.getName()).append(", ");
        return sb.substring(0, sb.length() - 2);
    }


    public void addItemsByIds(Gate gate, java.util.List<String> ids) {
        for (String id : ids) {
            try {
                addItemToGate(gate, ItemFactory.createItem(id));
            } catch (Exception e) {
                System.err.println("Unknown item id: " + id);
         }
       }
    }
}
