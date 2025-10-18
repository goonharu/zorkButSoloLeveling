package io.muzoo.ssc.game.map;

import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.monster.*;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.game.world.DroppedItemManager;
import io.muzoo.ssc.game.world.GateLootTable;
import io.muzoo.ssc.game.world.WorldItemManager;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.MusicPlayer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GateMap {

    private final Map<String, Gate> gates = new HashMap<>();
    private transient WorldItemManager worldItemManager;
    private transient GateLootTable lootTable;
    private transient AccessController accessController;
    private transient DroppedItemManager droppedItemManager;
    private transient MusicPlayer bgm;

    // progression flags
    private boolean gate3Unlocked = false;
    private boolean finalAreaUnlocked = false;
    private boolean simpleKeyUsed = false;
    private boolean curseKeyUsed = false;
    private boolean dungeonKeyUsed = false;
    private boolean runeStoneUsed = false;
    private boolean psychoHunterSpawned = false;

    private final Gate startingGate;

    private final Gate seoul, gate1, gate2, gate3, rest, theDoor, gate4, redGate, dungeon;
    // dungeon floors
    private final Gate dungeonF1, dungeonF2, dungeonF3, dungeonF4, dungeonF5;

    private final Gate jeju, secretChamber;

    public GateMap() {
        worldItemManager = new WorldItemManager();
        lootTable = new GateLootTable();
        this.accessController = new AccessController(this);
        droppedItemManager = new DroppedItemManager();

        // All Gates
        seoul = new Gate("Seoul", "The city, filled with gates and awakened hunters.");
        gate1 = new Gate("Gate 1", "A Rank-D Gate pulsating with low-level Werewolves ");
        gate2 = new Gate("Gate 2", "A hot riot place filled with Goblins");
        gate3 = new Gate("Gate 3","A colder, darker gate with a Great Serpent." );
        rest = new Gate("Rest Spot", "A safe zone where you can heal and reload.");
        theDoor = new Gate("The Door", "A mysterious door with a Knight guarding its throne.");
        gate4 = new Gate("Gate 4", "⚔ You step into the radiant halls of the Orc Lord. Light blazes, and your shadow trembles...");
        redGate = new Gate("Red Gate", "A Gate filled with chaos");
        dungeon = new Gate("Dungeon",
                "An area specific for Heroes who want to kill the Demon King and Ascend to the other side. Warning You cannot leave the dungeon.");
        dungeonF1 = new Gate("Floor 1", "The entrance of the dungeon guarded by 3 headed mythical creature");
        dungeonF2 = new Gate("Floor 2", "A deserted snow field protected by fierce Ice Dragons");
        dungeonF3 = new Gate("Floor 3", "A vast castle room with a multiple headed immortal creature");
        dungeonF4 = new Gate("Floor 4", "An entrance to the Monarch's throne guarded by its knights");
        dungeonF5 = new Gate("Final Floor", "The floor the Demon Monarch resides.");

        jeju = new Gate("Jeju", "A desolate island shrouded in divine light. The King of Ants awaits.");
        secretChamber = new Gate("Secret Chamber", "A hidden sanctuary — something powerful rests here...");


        gates.put("seoul", seoul);
        gates.put("gate1", gate1);
        gates.put("gate2", gate2);
        gates.put("gate3", gate3);
        gates.put("restspot", rest);
        gates.put("thedoor", theDoor);
        gates.put("gate4", gate4);
        gates.put("redgate", redGate);
        gates.put("dungeon", dungeon);
        gates.put("floor1", dungeonF1);
        gates.put("floor2", dungeonF2);
        gates.put("floor3", dungeonF3);
        gates.put("floor4", dungeonF4);
        gates.put("finalfloor", dungeonF5);
        gates.put("jeju", jeju);
        gates.put("secretchamber", secretChamber);


        // key Mechanics
        rest.requireItem("Simple Key");
        theDoor.requireItem("Curse Key");
        dungeon.requireItem("blank");
        jeju.requireItem("Monarch's Rune Stone");

        // Bosses in each Gates
        gate1.setBoss(new WerewolvesLord());
        gate2.setBoss(new GoblinLord());
        gate3.setBoss(new GiantSerpent());
        theDoor.setBoss(new Igris());
        gate4.setBoss(new OrcLord());
        redGate.setBoss(new Baruka());
        dungeonF1.setBoss(new Ceberus());
        dungeonF2.setBoss(new Velzard());
        dungeonF3.setBoss(new Hydra());
        dungeonF4.setBoss(new Knights());
        dungeonF5.setBoss(new DemonKing());
        jeju.setBoss(new Beru());

        linkWorld();

        // Initialize loot for each gate
        populateGateLoots();

        // Starting location
        startingGate = seoul;
    }

    private void link(Gate a, String dirA, Gate b, String dirB) {
        a.setExit(dirA, b);
        b.setExit(dirB, a);
    }

    public Map<String, Gate> getAllGates() {
        return gates;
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

    public AccessController getAccessController() {
        return accessController;
    }

    public String getVisibleExits(Gate from, Player player) {
        if (from == null) return "No visible exits.";

        StringBuilder sb = new StringBuilder("Exits: ");
        boolean any = false;

        for (String direction : from.getAllExits().keySet()) {
            Gate target = from.getExit(direction);

            if (from.getName().equalsIgnoreCase("Seoul") && target.getName().equalsIgnoreCase("Jeju")) {
                continue; // hide north to Jeju
            }
            if (from.getName().equalsIgnoreCase("Rest Spot") && target.getName().equalsIgnoreCase("Secret Chamber")) {
                continue; // hide up to Secret Chamber
            }

            if (accessController.checkAccessSilent(from, direction, player)) {
                sb.append(direction).append(", ");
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

    /** Spawn Psycho Hunter in Seoul after Giant Serpent is defeated. */
    public void spawnPsychoHunterInSeoul() {
        Gate seoulGate = getGate("seoul");
        if (seoulGate == null) {
            System.out.println("⚠️ Could not spawn Psycho Hunter — Seoul gate missing.");
            return;
        }

        Monster existingBoss = seoulGate.getBoss();
        if (existingBoss != null && existingBoss.getName().equalsIgnoreCase("Psycho Hunter")) {
            // Boss already exists, don't respawn
            System.out.println("🧠 Debug: Psycho Hunter already in Seoul (preserved state)");
            return;
        }

        // reset/assign boss state on Seoul
        seoulGate.setBoss(new PsychoHunter());
        seoulGate.setBossDefeated(false);
        seoulGate.setBossAnnounced(false);
        psychoHunterSpawned = true;
        System.out.println("A sinister presence emerges back in Seoul...");

         // Debug line
        System.out.println("🧠 Debug: Psycho Hunter boss set on gate = " + seoulGate.getName());
    }

    // After clearing Gate 2
    public void unlockGate3() {
        if (gate3Unlocked) return;
        gate3Unlocked = true;
        newAreaAlert();
    }


    // After defeating the Door
    public void unlockFinalArea() {
        if (finalAreaUnlocked) return;
        finalAreaUnlocked = true;
        newAreaAlert();
    }

    public boolean isGate3Unlocked() {
        return gate3Unlocked;
    }

    public boolean isFinalAreaUnlocked() {
        return finalAreaUnlocked;
    }

    public Gate getStartingGate() {
        return startingGate;
    }

    public WorldItemManager getWorldItemManager() {
        return worldItemManager;
    }

    public GateLootTable getLootTable() {
        return lootTable;
    }

    public boolean isPsychoHunterSpawned() {
        return psychoHunterSpawned;
    }

    public void setPsychoHunterSpawned(boolean spawned) {
        this.psychoHunterSpawned = spawned;
    }

    public boolean simpleKeyUsed() {
        return simpleKeyUsed;
    }

    public void setSimpleKeyUsed(boolean used) {
        this.simpleKeyUsed = used;
    }

    public boolean curseKeyUsed() {
        return curseKeyUsed;
    }

    public void setCurseKeyUsed(boolean used) {
        this.curseKeyUsed = used;
    }

    public boolean dungeonKeyUsed() {
        return dungeonKeyUsed;
    }

    public void setDungeonKeyUsed(boolean used) {
        this.dungeonKeyUsed = used;
    }

    public boolean runeStoneused() {
        return runeStoneUsed;
    }

    public void setRuneStoneUsed(boolean used) {
        this.runeStoneUsed = used;
    }

    public Gate getGate(String name) {
        if (name == null) return null;
        String key = name.toLowerCase().replaceAll("[^a-z0-9]", "");
        return gates.get(key);
    }

    public DroppedItemManager getDroppedItemManager() {
        return droppedItemManager;
    }


    /**
     * Prints the available drops for the gate (if any).
     */
    public void printDropsForGate(Gate gate) {
        String loot = worldItemManager.getItemListString(gate);
        String dropped = droppedItemManager.getDroppedItemList(gate);

        if (!loot.equals("No items here.")) {
            System.out.println(GameConstants.LIGHT_PURPLE + "Possible Drops: " + GameConstants.RESET + loot);
        }
        if (!dropped.equals("No items dropped here.")) {
            System.out.println(GameConstants.YELLOW + dropped + GameConstants.RESET);
        }
    }

    public void resetDungeonBosses() {
        Gate[] dungeonFloors = {
            getGate("floor1"),
            getGate("floor2"),
            getGate("floor3"),
            getGate("floo4"),
            getGate("finalfloor")
        };
        for (Gate floor : dungeonFloors) {
            if (floor != null && floor.getBoss() != null) {
                floor.getBoss().reset();
                floor.setBossDefeated(false);
                floor.setBossAnnounced(false);
                System.out.println(GameConstants.DARK_PURPLE +
                        "[Dungeon Reset] " + floor.getName() + " boss revived: " +
                        floor.getBoss().getName() + GameConstants.RESET);
            }
        }
        System.out.println(GameConstants.RED +
            "The dungeon trembles... Its guardians rise once again." +
            GameConstants.RESET);
    }

    public void initTransientFields() {
        if (bgm == null) bgm = new MusicPlayer();
        this.worldItemManager = new WorldItemManager();
        this.lootTable = new GateLootTable();
        this.accessController = new AccessController(this);
        this.droppedItemManager = new DroppedItemManager();


        // rebind references
        Gate seoul = getGate("seoul");
        Gate gate1 = getGate("gate1");
        Gate gate2 = getGate("gate2");
        Gate gate3 = getGate("gate3");
        Gate rest = getGate("restspot");
        Gate theDoor = getGate("thedoor");
        Gate gate4 = getGate("gate4");
        Gate redGate = getGate("redgate");
        Gate dungeon = getGate("dungeon");
        Gate dungeonF1 = getGate("floor1");
        Gate dungeonF2 = getGate("floor2");
        Gate dungeonF3 = getGate("floor3");
        Gate dungeonF4 = getGate("floor4");
        Gate dungeonF5 = getGate("finalfloor");
        Gate jeju = getGate("jeju");
        Gate secretChamber = getGate("secretchamber");

        relinkWorld(seoul, gate1, gate2, gate3, rest, theDoor,
                gate4, redGate, dungeon,
                dungeonF1, dungeonF2, dungeonF3, dungeonF4, dungeonF5,
                jeju, secretChamber);

        if (psychoHunterSpawned) {
            spawnPsychoHunterInSeoul();
        }

    }

    private void linkWorld() {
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

        // dungeon floors
        link(dungeon, "up", dungeonF1, "down");
        link(dungeonF1, "up", dungeonF2, "down");
        link(dungeonF2, "up", dungeonF3, "down");
        link(dungeonF3, "up", dungeonF4, "down");
        link(dungeonF4, "up", dungeonF5, "down");

        // Hidden / special links
        link(seoul, "north", jeju, "south");
        link(rest, "up", secretChamber, "down");
    }

    private void relinkWorld(
        Gate seoul, Gate gate1, Gate gate2, Gate gate3, Gate rest, Gate theDoor,
        Gate gate4, Gate redGate, Gate dungeon,
        Gate dungeonF1, Gate dungeonF2, Gate dungeonF3, Gate dungeonF4, Gate dungeonF5,
        Gate jeju, Gate secretChamber) {

        if (seoul == null || gate1 == null || gate2 == null) return;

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

        // dungeon floors
        link(dungeon, "up", dungeonF1, "down");
        link(dungeonF1, "up", dungeonF2, "down");
        link(dungeonF2, "up", dungeonF3, "down");
        link(dungeonF3, "up", dungeonF4, "down");
        link(dungeonF4, "up", dungeonF5, "down");

        // Hidden / special links
        link(seoul, "north", jeju, "south");
        link(rest, "up", secretChamber, "down");

    }
}
