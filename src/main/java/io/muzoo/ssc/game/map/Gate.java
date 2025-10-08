package io.muzoo.ssc.game.map;

import java.util.HashMap;
import java.util.Map;

public class Gate {
    private final String name;
    private final String description;
    private final Map<String, Gate> exits;

    public Gate(String name, String description) {
        this.name = name;
        this.description = description;
        this.exits = new HashMap<>();
    }

    public void setExist(String direction, Gate neighbor) {
        exits.put(direction.toLowerCase(), neighbor);
    }

    public Gate getExits(String direction) {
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

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
