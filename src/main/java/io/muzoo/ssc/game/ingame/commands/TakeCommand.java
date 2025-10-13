package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.items.Gold;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.MapItem;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.game.world.DroppedItemManager;
import io.muzoo.ssc.game.world.WorldItemManager;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.TierColorHelper;

import java.util.List;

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
        DroppedItemManager dropManager = playManager.getGateMap().getDroppedItemManager();

        List<Item> droppedItems = dropManager.getDroppedItems(currentGate);
        Item foundItem = droppedItems.stream()
                .filter(i -> i.getName().toLowerCase().equals(itemName))
                .findFirst()
                .orElse(null);

        boolean fromDropped = true;
        if (foundItem == null) {
            fromDropped = false;
            // Check boss-defeated restriction only for world loot
            if (!itemManager.canTakeItemsFromGate(currentGate)) {
                System.out.println(GameConstants.DARK_PURPLE +
                        "The Boss has not been defeated yet. Defeat it and you will be rewarded." +
                        GameConstants.RESET);
                return false;
            }

            foundItem = itemManager.findItemInGate(currentGate, itemName);
        }


        if (foundItem == null) {
            System.out.println("No such item here.");
            return false;
        }

        // If gold, add to the player's gold and dont add to inventory
        if (foundItem instanceof Gold) {
            ((Gold) foundItem).use(playManager.getPlayer(), null);
            itemManager.removeItemFromGate(currentGate, foundItem);
            return false;
        }

        // Move to inv
        player.getInventory().addItem(foundItem);
        if (fromDropped) {
            dropManager.removeDroppedItem(currentGate, foundItem);
        } else {
            itemManager.removeItemFromGate(currentGate, foundItem);
        }

        String tierdName = TierColorHelper.formatItemName(foundItem.getName(), foundItem.getTier());
        System.out.printf(GameConstants.LIGHT_PURPLE +
            "You picked up: %s%n" + GameConstants.RESET, tierdName);
        System.out.println("Description: " + foundItem.getDescription());

        if (foundItem instanceof MapItem) {
            ((MapItem) foundItem).applyUnlock(playManager);
        }
        return false;
    }
}
