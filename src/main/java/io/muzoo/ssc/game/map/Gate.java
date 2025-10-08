package io.muzoo.ssc.game.map;

import java.util.HashMap;
import java.util.Map;

public class Gate {
    private final String name;
    private final String description;
    private final Map<String, Gate> exits;
    private boolean defeated = false;

    public Gate(String name, String description) {
        this.name = name;
        this.description = description;
        this.exits = new HashMap<>();
    }

    public void setExit(String direction, Gate neighbor) {
        exits.put(direction.toLowerCase(), neighbor);
    }

    public Map<String, Gate> getAllExits() {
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

    public boolean isDefeated() {
        return defeated;
    }

    public void setDefeated(boolean defeated) {
        this.defeated = defeated;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
