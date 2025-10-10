package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.map.AccessController;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.map.GateMap;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;

public class GoCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        if (!command.hasSecondWord()) {
            System.out.println("Go Where?");
            return false;
        }

        String direction = command.getSecondWord().toLowerCase();
        GateMap map = playManager.getGateMap();
        Gate currentGate = playManager.getCurrentGate();

        // Check if the direction exits
        Gate targetGate = currentGate.getExit(direction);
        if (targetGate == null) {
            System.out.println("You can't go that way.");
            return false;
        }

        Player player = playManager.getPlayer();
        AccessController access = map.getAccessController();
        AccessController.AccessResult result = access.checkAccess(currentGate, direction, player);

        // Check if the path is unlocked
        if (!result.allowed()) {
            if (!result.keyNeeded()) {
                System.out.println("That path is sealed. Try another time.");
            }
            return false;
        }

        // Move the player
        playManager.setCurrentGate(targetGate);

        System.out.println("\n" + targetGate.getName());
        System.out.println(targetGate.getDescription());
        System.out.println(map.getVisibleExits(targetGate, player));

        // Rest Spot
        playManager.getRestSpotService().onEnter(targetGate, playManager);

        // Boss Alert
        if (targetGate.hasBoss() && !targetGate.isBossDefeated() && !targetGate.isBossAnnounced()) {
            System.out.println(GameConstants.RED + "⚠ You sense a powerful presence nearby..." + GameConstants.RESET);
            System.out.println("Something dangerous lurks within this gate.");
            targetGate.setBossAnnounced(true);
        }

        return false;
    }
}
