package io.muzoo.ssc.game.map;

import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;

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

        if (!gateMap.isGate3Unlocked() && (name.contains("gate 3") ||
                name.contains("gate 4") || name.contains("red gate") || name.contains("dungeon"))) {
            return new AccessResult(false, false, null);
        }

        if (!gateMap.isFinalAreaUnlocked() && (name.contains("gate 4") || name.contains("red gate") ||
                name.contains("dungeon"))) {
            return new AccessResult(false, false, null);
        }

        if (player != null && player.isInDungeon() && from.getName().equalsIgnoreCase("Floor 1") && direction.equalsIgnoreCase("down")) {
            if (!silent) System.out.println(GameConstants.DARK_PURPLE + "A powerful barrier prevents you from leaving the Dungeon! Perhaps, try beating the guardian at the top of the dungeon?" + GameConstants.RESET);
            return new AccessResult(false, false, null);
        }

        // Key lock
        if (target.isLocked()) {
            String required = target.getRequiredItemId();     // e.g., "Simple Key"
            boolean hasKey = player != null && player.getInventory().findItem(required) != null;

            if (!hasKey) {
                if (!silent) System.out.println("The path is locked. You need a " + required + ".");
                return new AccessResult(false, true, required);
            }

            if (silent) {
                return new AccessResult(true, false, null);
            }

            var keyItem = player.getInventory().findItem(required);
            if (keyItem != null) {
                player.getInventory().removeItem(keyItem);
            }
            target.unlock();
            if (!silent) {
                System.out.println("You used " + required + " to unlock " + target.getName() + "!");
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
