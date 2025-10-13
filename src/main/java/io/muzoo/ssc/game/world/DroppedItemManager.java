package io.muzoo.ssc.game.world;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.map.Gate;

import java.util.*;

public class DroppedItemManager {

    // Each gate holds its own dropped item list
    private final Map<String, List<Item>> droppedItems = new HashMap<>();

    /** Adds an item to the dropped pool for the given gate */
    public void addDroppedItem(Gate gate, Item item) {
        droppedItems
                .computeIfAbsent(gate.getName().toLowerCase(), k -> new ArrayList<>())
                .add(item);
    }

    /** Retrieves items dropped in this gate */
    public List<Item> getDroppedItems(Gate gate) {
        return droppedItems.getOrDefault(gate.getName().toLowerCase(), Collections.emptyList());
    }

    /** Removes an item when the player picks it up */
    public void removeDroppedItem(Gate gate, Item item) {
        List<Item> items = droppedItems.get(gate.getName().toLowerCase());
        if (items != null) items.remove(item);
    }

    /** Displays items dropped in this gate */
    public String getDroppedItemList(Gate gate) {
        List<Item> items = getDroppedItems(gate);
        if (items.isEmpty()) return "No items dropped here.";

        StringBuilder sb = new StringBuilder("Dropped items: ");
        for (Item item : items) {
            sb.append(item.getName()).append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }
}
