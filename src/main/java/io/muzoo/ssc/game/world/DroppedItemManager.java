package io.muzoo.ssc.game.world;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.map.Gate;

import java.util.*;
import java.util.stream.Collectors;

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

    public Map<String, List<Item>> getAllDroppedItems() {
        return new HashMap<>(droppedItems);
    }

    public Map<String, List<String>> getAllDroppedItemIds() {
        Map<String, List<String>> ids = new HashMap<>();
        for (var entry : droppedItems.entrySet()) {
            List<String> itemIds = entry.getValue().stream()
                    .map(this::toId)
                    .collect(Collectors.toList());
            ids.put(entry.getKey(), itemIds);
        }
        return ids;
    }

    public void loadDroppedItemsFromIds(Map<String, List<String>> map) {
        droppedItems.clear();
        if (map == null) return;

        for (var entry : map.entrySet()) {
            List<Item> reconstructed = new ArrayList<>();
            for (String id : entry.getValue()) {
                try {
                    reconstructed.add(ItemFactory.createItem(id.toLowerCase()));
                } catch (Exception e) {
                    System.err.println("Unknown dropped item id: " + id);
                }
            }
            droppedItems.put(entry.getKey(), reconstructed);
        }
    }

    public void loadDroppedItems(Map<String, List<Item>> map) {
        droppedItems.clear();
        if (map != null) {
            droppedItems.putAll(map);
        }
    }

    private String toId(Item item) {
        return normalize(item.getName());
    }

    private String normalize(String s) {
        return s== null ? "" : s.toLowerCase().replaceAll("[^a-z0-9]+", "");
    }
}
