
package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Inventory;
import io.muzoo.ssc.game.player.Player;

public class UseCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        if(!command.hasSecondWord()) {
            System.out.println("Use what?");
            return false;
        }

        String itemName = command.getSecondWord();
        Player player = playManager.getPlayer();
        Inventory inventory = player.getInventory();

        Item item = inventory.findItem(itemName);
        if (item == null) {
            System.out.println("You don't have that item.");
            return false;
        }

        Gate gate = playManager.getCurrentGate();
        Monster target = gate != null ? gate.getBoss() : null;

        item.use(player, target);

        if (item.isConsumable()) {
            inventory.removeItem(item);
        }

        return false;
    }

}
