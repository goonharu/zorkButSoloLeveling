package io.muzoo.ssc.game.map;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.monster.WerewolvesLord;
import io.muzoo.ssc.game.world.GateLootTable;
import io.muzoo.ssc.game.world.WorldItemManager;
import io.muzoo.ssc.utils.GameConstants;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GateMap {

    private final Map<String, Gate> gates = new HashMap<>();
    private final WorldItemManager worldItemManager;
    private final GateLootTable lootTable;

    // progression flags
    private boolean gate3Unlocked = false;
    private boolean doorUnlocked = false;
    private boolean finalAreaUnlocked = false;

    private final Gate startingGate;

    private final Gate seoul, gate1, gate2, gate3, rest, theDoor, gate4, redGate, dungeon;

    public GateMap() {
        worldItemManager = new WorldItemManager();
        lootTable = new GateLootTable();

        // All Gates
        seoul = new Gate("Seoul", "The city, filled with gates and awakened hunters.");
        gate1 = new Gate("Gate 1", "A Rank-D Gate pulsating with low-level Werewolves ");
        gate2 = new Gate("Gate 2", "A hot riot place filled with Goblins");
        gate3 = new Gate("Gate 3","A colder, darker gate with a Great Serpent." );
        rest = new Gate("Rest Spot", "A safe zone where you can heal and reload.");
        theDoor = new Gate("The Door", "A mysterious door which requires a simple key.");
        gate4 = new Gate("Gate 4", "A portal connecting to the base of Orc.");
        redGate = new Gate("Red Gate", "A Gate filled with chaos");
        dungeon = new Gate("Dungeon", "An area specific for Heroes who want to kill the Demon King and Ascend to the other side,");

        gates.put("seoul", seoul);
        gates.put("gate1", gate1);
        gates.put("gate2", gate2);
        gates.put("gate3", gate3);
        gates.put("rest", rest);
        gates.put("door", theDoor);
        gates.put("gate4", gate4);
        gates.put("redgate", redGate);
        gates.put("dungeon", dungeon);

        // Bosses in each Gates
        gate1.setBoss(new WerewolvesLord());

        // starting map
        link(seoul, "east", gate1, "west");
        link(gate1, "south", gate2, "north");
        link(gate2, "east", rest, "west");

        // locked connections (added later)
        link(gate2, "west", gate3, "east");
        link(gate3, "north", seoul, "south");
        link(rest, "south", theDoor, "north");
        link(seoul, "west", gate4, "east");
        link(gate4, "south", redGate, "north");
        link(gate3, "south", dungeon, "north");

        // Initialize loot for each gate
        populateGateLoots();

        // Starting location
        startingGate = seoul;
    }

    private void link(Gate a, String dirA, Gate b, String dirB) {
        a.setExit(dirA, b);
        b.setExit(dirB, a);
    }

    /**
     * Adds drops from the loot table into the WorldItemManager.
     */
    private void populateGateLoots() {
        for (Gate gate : gates.values()) {
            List<Item> drops = lootTable.getDropsForGate(gate.getName());
            for (Item item : drops) {
                worldItemManager.addItemToGate(gate, item);
            }
        }
    }

    public boolean canAccess(Gate from, String direction) {
        Gate target = from.getExit(direction);
        if (target == null) return false;

        String name = target.getName().toLowerCase();

        if (!gate3Unlocked && (name.contains("gate 3") || name.contains("the door") ||
                name.contains("gate 4") || name.contains("red gate") || name.contains("dungeon"))) {
            return false;
        }

        if (!doorUnlocked && (name.contains("the door") || name.contains("gate 4") ||
                name.contains("red gate") || name.contains("dungeon"))) {
            return false;
        }

        if (!finalAreaUnlocked && (name.contains("gate 4") || name.contains("red gate") ||
                name.contains("dungeon"))) {
            return false;
        }

        return true;
    }

    public String getVisibleExits(Gate from) {
        if (from == null) return "No visible exits.";

        StringBuilder sb = new StringBuilder("Exits: ");
        boolean any = false;

        for (String direction : from.getAllExits().keySet()) {
            if (canAccess(from, direction)) {
                sb.append(direction).append(" ");
                any = true;
            }
        }

        if (!any) {
            return "No visible exits.";
        }
        return sb.toString().trim();
    }

    private void newAreaAlert() {
        System.out.println(GameConstants.TITLE_GLOW + "A new area unlocked. Check the Map." + GameConstants.TITLE_GLOW);
    }

    // After clearing Gate 2
    public void unlockGate3() {
        if (gate3Unlocked) return;
        gate3Unlocked = true;
        newAreaAlert();
    }


    // After a battle in Seoul
    public void unlockDoor() {
        if (doorUnlocked) return;
        doorUnlocked = true;
        newAreaAlert();
    }

    // After defeating the Door
    public void unlockFinalArea() {
        if (finalAreaUnlocked) return;
        finalAreaUnlocked = true;
        newAreaAlert();
    }

    public Gate getStartingGate() {
        return startingGate;
    }

    public WorldItemManager getWorldItemManager() {
        return worldItemManager;
    }

    public Gate getGate(String name) {
        return gates.get(name.toLowerCase());
    }

    /**
     * Prints the available drops for the gate (if any).
     */
    public void printDropsForGate(Gate gate) {
        String drops = worldItemManager.getItemListString(gate);
        if (!drops.equals("No items here.")) {
            System.out.println(GameConstants.LIGHT_PURPLE + "Possible Drops: " + GameConstants.RESET + drops);
        }
    }
}
