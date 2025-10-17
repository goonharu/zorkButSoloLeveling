package io.muzoo.ssc.game.world;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.map.Gate;

import java.util.*;
import java.util.stream.Collectors;

public class WorldItemManager {

    private transient Map<Gate, List<Item>> gateItems = new HashMap<>();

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

    public Map<String, List<String>> getUnclaimedLootsIds() {
        Map<String, List<String>> serialized = new HashMap<>();
        for (Map.Entry<Gate, List<Item>> entry : gateItems.entrySet()) {
            String gateKey = norm(entry.getKey().getName());
            List<String> ids = entry.getValue().stream()
                    .map(this::toId)
                    .collect(Collectors.toList());
            serialized.put(gateKey, ids);
        }
        return serialized;
    }

    public void loadUnclaimedLootsFromIds(Map<String, List<String>> map, Map<String, Gate> gateRegistry) {
        gateItems.clear();
        if (map == null || gateRegistry == null) return;

        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String normName = norm(entry.getKey());
            Gate gate = gateRegistry.get(normName);
            if (gate == null) continue;

            List<Item> rebuilt = new ArrayList<>();
            for (String id : entry.getValue()) {
                try {
                    Item item = ItemFactory.createItem(id.toLowerCase());
                    rebuilt.add(item);
                } catch (Exception e) {
                    System.err.println("Unknown unclaimed loot id: " + id);
                }
            }
            if (!rebuilt.isEmpty()) {
                gateItems.put(gate, rebuilt);
            }
        }
    }

    private String toId(Item item) {
        return norm(item.getName());
    }
}

