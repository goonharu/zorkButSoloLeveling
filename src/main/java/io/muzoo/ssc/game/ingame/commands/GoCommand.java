package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.map.AccessController;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.map.GateMap;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.game.world.DroppedItemManager;
import io.muzoo.ssc.ui.PrintTutorial;
import io.muzoo.ssc.utils.AudioManager;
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

        AudioManager.playGameBGMForGate(targetGate.getName());

        String gateName = targetGate.getName().toLowerCase();
        String fromName = currentGate.getName().toLowerCase();

        // Entering or staying in dungeon
        if (gateName.equals("dungeon") || gateName.startsWith("floor") || gateName.equals("final floor")) {
            player.setInDungeon(true);
        }
        // Leaving dungeon (moving back to outside areas)
        else if (fromName.equals("dungeon") || fromName.startsWith("floor") || fromName.equals("final floor")) {
            player.setInDungeon(false);
        }

        // If moving up between dungeon floors, restore full HP
        if (player.isInDungeon() && direction.equalsIgnoreCase("up")
                && (fromName.startsWith("floor") || fromName.equals("dungeon"))
                && (gateName.startsWith("floor") || gateName.equals("final floor"))) {
            player.restoreFullHp();
            System.out.println(GameConstants.GREEN +
                "You ascend deeper into the Dungeon. Your wounds fade — HP fully restored!" +
                GameConstants.RESET);
        }

        System.out.println("\n" + targetGate.getName());
        System.out.println(targetGate.getDescription());
        System.out.println(map.getVisibleExits(targetGate, player));

        DroppedItemManager dropManager = map.getDroppedItemManager();
        var dropped = dropManager.getDroppedItems(targetGate);
        if (!dropped.isEmpty()) {
            System.out.println(GameConstants.YELLOW + "Dropped Items here:" + GameConstants.RESET);
            for (var item : dropped) {
                System.out.println(" - " + item.getName());
            }
        }

        // Rest Spot
        playManager.getRestSpotService().onEnter(targetGate, playManager);

        // Boss Alert
        if (targetGate.hasBoss() && !targetGate.isBossDefeated()) {
            System.out.println(GameConstants.RED + "⚠ You sense a powerful presence nearby..." + GameConstants.RESET);
            System.out.println("Something dangerous lurks within this gate.");
            targetGate.setBossAnnounced(true);
        }

        if (gateName.equalsIgnoreCase("gate 1") && !targetGate.isBossDefeated() && !playManager.isTutorialShown()) {
            PrintTutorial.showTutorial();
            playManager.setTutorialShown(true);
        }

        if (targetGate.getName().equalsIgnoreCase("Secret Chamber")) {
             System.out.println(GameConstants.LIGHT_PURPLE +
                     "Greeting, Gacha Gamer. I see your desire for far greater power." + GameConstants.RESET);
            System.out.println(GameConstants.YELLOW +
                    "The drop rate of Kamish's Wrath is 0.1%. Good luck!" + GameConstants.RESET);
            System.out.println(GameConstants.DARK_PURPLE +
                    "Type 'roll' to test your fate..." + GameConstants.RESET);
        }
        return false;
    }
}
