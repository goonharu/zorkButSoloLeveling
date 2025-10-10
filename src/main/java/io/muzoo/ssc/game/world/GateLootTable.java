package io.muzoo.ssc.game.world;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;

import java.util.*;

public class GateLootTable {

    private final Map<String, List<String>> lootTable = new HashMap<>();

    public GateLootTable() {
        lootTable.put("seoul", new ArrayList<>(Arrays.asList("dullblade", "mapv1")));

        lootTable.put("gate 1", new ArrayList<>(Arrays.asList("demonicfiresword", "gold10", "healingpotion")));
        lootTable.put("gate 2", new ArrayList<>(Arrays.asList("lightningwand","simple key", "gold10", "healingpotion")));
        lootTable.put("gate 3", new ArrayList<>(Arrays.asList("venomfang", "gold10", "healingpotion")));
        lootTable.put("rest spot", Collections.emptyList());
        lootTable.put("the door", new ArrayList<>(Arrays.asList("knightkiller", "gold100", "healingpotion")));
        lootTable.put("gate 4", Collections.emptyList());
        lootTable.put("red gate", Collections.emptyList());
        lootTable.put("dungeon", Collections.emptyList());
    }

    public List<Item> getDropsForGate(String gateName) {
        List<String> itemIDs = lootTable.getOrDefault(gateName.toLowerCase(), Collections.emptyList());
        List<Item> drops = new ArrayList<>();

        for (String id : itemIDs) {
            try {
                drops.add(ItemFactory.createItem(id));
            } catch (Exception e) {
                System.err.println("Unknown item in loot table: " + id);
            }
        }

        return drops;
    }

    // For the new seoul
    public void addDynamicLoot(String gateName, List<String> newItemIds) {
       List<String> existing = lootTable.computeIfAbsent(gateName.toLowerCase(), k -> new ArrayList<>());
       existing.addAll(newItemIds);
    }

}
