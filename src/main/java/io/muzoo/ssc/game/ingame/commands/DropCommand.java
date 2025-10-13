package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.items.GateKey;
import io.muzoo.ssc.game.items.Gold;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.MapItem;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;

import java.util.Scanner;

public class DropCommand extends GameCommand {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        if (!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        String itemName = command.getSecondWord().toLowerCase();
        Player player = playManager.getPlayer();
        Gate currentGate = playManager.getCurrentGate();
        Item itemToDrop = player.getInventory().findByName(itemName);

        if (itemToDrop == null) {
            System.out.println("You don't have that item.");
            return false;
        }

        if (itemToDrop instanceof GateKey ||
            itemToDrop instanceof Gold ||
            itemToDrop instanceof MapItem) {
            System.out.println(GameConstants.RED + "You cannot drop that item!" + GameConstants.RESET);
            return false;
        }

        System.out.printf("Are you sure you want to drop %s? (yes/no): ", itemToDrop.getName());
        String input = scanner.nextLine().trim().toLowerCase();
        if (!input.equals("yes")) {
            System.out.println("Action cancelled.");
            return false;
        }

        player.getInventory().removeItem(itemToDrop);
        playManager.getGateMap().getDroppedItemManager().addDroppedItem(currentGate, itemToDrop);

        System.out.printf("%sYou dropped %s.%s%n",
                GameConstants.YELLOW, itemToDrop.getName(), GameConstants.RESET);

        System.out.println(playManager.getGateMap().getDroppedItemManager().getDroppedItemList(currentGate));
        return false;
    }
}
