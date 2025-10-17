package io.muzoo.ssc.game.map;

import io.muzoo.ssc.game.monster.Monster;

import java.util.HashMap;
import java.util.Map;

public class Gate {
    private final String name;
    private final String description;
    private transient Map<String, Gate> exits;

    // Key Mechanics
    private String requiredItemId = null;
    private boolean isLocked = false;

    // boss related field
    private Monster boss;
    private boolean bossDefeated = false;
    private boolean bossAnnounced = false;

    public Gate(String name, String description) {
        this.name = name;
        this.description = description;
        this.exits = new HashMap<>();
    }

    public void setExit(String direction, Gate neighbor) {
        if (exits == null) {
            exits = new HashMap<>();
        }
        exits.put(direction.toLowerCase(), neighbor);
    }

    public Map<String, Gate> getAllExits() {
        if (exits == null) {
            exits = new HashMap<>();
        }
        return exits;
    }

    public Gate getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }

    public String getExitString() {
        if (exits.isEmpty()) {
            return "No visible exits";
        }

        StringBuilder exitList = new StringBuilder("Exits: ");
        for (String dir : exits.keySet()) {
            exitList.append(dir).append(" ");
        }
        return exitList.toString().trim();
    }

    // Bosses
    public void setBoss(Monster boss) {
        this.boss = boss;
    }

    public Monster getBoss() {
        return boss;
    }

    public boolean hasBoss() {
        return boss != null && !bossDefeated;
    }

    public boolean isBossDefeated() {
        return bossDefeated;
    }

    public void setBossDefeated(boolean bossDefeated) {
        this.bossDefeated = bossDefeated;
    }

    public boolean isBossAnnounced() {
        return bossAnnounced;
    }

    public void setBossAnnounced(boolean bossAnnounced) {
        this.bossAnnounced = bossAnnounced;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // key Mechanics
    public void requireItem(String itemId) {
        this.requiredItemId = itemId;
        this.isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public String getRequiredItemId() {
        return requiredItemId;
    }

    public void unlock() {
        this.isLocked = false;
    }
}
