package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.items.Gold;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.MapItem;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.game.world.WorldItemManager;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.TierColorHelper;

public class TakeCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        if (!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        String itemName = command.getSecondWord();
        Gate currentGate = playManager.getCurrentGate();
        Player player = playManager.getPlayer();
        WorldItemManager itemManager = playManager.getGateMap().getWorldItemManager();

         // Check if gate allows taking drop or is boss defeated
        if (!itemManager.canTakeItemsFromGate(currentGate)) {
            System.out.println(GameConstants.DARK_PURPLE +
                    "The Boss has not been defeated yet. Defeat it and you will be rewarded." + GameConstants.RESET);
            return false;
        }


        Item item = itemManager.findItemInGate(currentGate, itemName);
        if (item == null) {
            System.out.println("No such item here.");
            return false;
        }

        // If gold, add to the player's gold and dont add to inventory
        if (item instanceof Gold) {
            ((Gold) item).use(playManager.getPlayer(), null);
            itemManager.removeItemFromGate(currentGate, item);
            return false;
        }

        // Move to inv
        player.getInventory().addItem(item);
        itemManager.removeItemFromGate(currentGate, item);

        String tierdName = TierColorHelper.formatItemName(item.getName(), item.getTier());
        System.out.printf(GameConstants.LIGHT_PURPLE +
            "You picked up: %s%n" + GameConstants.RESET, tierdName);
        System.out.println("Description: " + item.getDescription());

        if (item instanceof MapItem) {
            ((MapItem) item).applyUnlock(playManager);
        }
        return false;
    }
}
