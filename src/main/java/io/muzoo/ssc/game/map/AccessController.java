package io.muzoo.ssc.game.map;

import io.muzoo.ssc.game.player.Player;

public class AccessController {

    private final GateMap gateMap;

    public record AccessResult(boolean allowed, boolean keyNeeded, String requiredItem) {}

    public AccessController(GateMap gateMap) {
        this.gateMap = gateMap;
    }

    public AccessResult checkAccess(Gate from, String direction, Player player, boolean silent) {
        Gate target = from.getExit(direction);
        if (target == null) return new AccessResult(false, false, null);

        String name = target.getName().toLowerCase();

        if (!gateMap.isGate3Unlocked() && (name.contains("gate 3") || name.contains("the door") ||
                name.contains("gate 4") || name.contains("red gate") || name.contains("dungeon"))) {
            return new AccessResult(false, false, null);
        }

        if (!gateMap.isDoorUnlocked() && (name.contains("the door") || name.contains("gate 4") ||
                name.contains("red gate") || name.contains("dungeon"))) {
            return new AccessResult(false, false, null);
        }

        if (!gateMap.isFinalAreaUnlocked() && (name.contains("gate 4") || name.contains("red gate") ||
                name.contains("dungeon"))) {
            return new AccessResult(false, false, null);
        }

        // Key lock
        if (target.isLocked()) {
            String required = target.getRequiredItemId();     // e.g., "Simple Key"
            boolean hasKey = (player != null && player.getInventory().hasItem(required));

            if (!hasKey) {
                if (!silent) System.out.println("The path is locked. You need a " + required + ".");
                return new AccessResult(false, true, required);
            }

        // player has key → unlock & consume
            if (!silent) {
                target.unlock();
                System.out.println("You used " + required + " to unlock the path!");
                var keyItem = player.getInventory().findItem(required);
                if (keyItem != null) player.getInventory().removeItem(keyItem);
            }
        }
        return new AccessResult(true, false, null);
    }

    public AccessResult checkAccess(Gate from, String direction, Player player) {
        return checkAccess(from, direction, player, false);
    }

    public boolean checkAccessSilent(Gate from, String direction, Player player) {
        return checkAccess(from, direction, player, true).allowed;
    }
}
