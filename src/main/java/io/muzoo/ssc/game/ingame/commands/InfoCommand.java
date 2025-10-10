package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.player.Inventory;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.TierColorHelper;

public class InfoCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {

        Player player = playManager.getPlayer();
        Gate currentGate = playManager.getCurrentGate();

        // Player Stats
        System.out.println(GameConstants.LIGHT_PURPLE + "\n─────────────── Hunter Info ───────────────" + GameConstants.RESET);
        System.out.printf("Name       : %s%n", player.getName());
        System.out.printf("HP         : %d / %d%n", player.getHp(), player.getMaxHp());
        System.out.printf("Attack     : %d%n", player.getAtk());
        System.out.printf("Magic Dmg  : %d%n", player.getMagicDmg());
        System.out.printf("Crit Rate  : %.1f%%%n", player.getCritRate());
        System.out.printf("Crit Dmg   : %.1f%%%n", player.getCritDmg());
        System.out.printf("Gold       : %d%n", player.getGold());
        System.out.println(GameConstants.LIGHT_PURPLE + "───────────────────────────────────────────" + GameConstants.RESET);

        // Inventory
        Inventory inventory = player.getInventory();
        System.out.println();
        System.out.println(GameConstants.LIGHT_PURPLE + "─────────────── Inventory ───────────────" + GameConstants.RESET);

        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            for (Item item : inventory.getItems()) {
                String tierdName = TierColorHelper.formatItemName(item.getName(), item.getTier());
                System.out.println("- " + tierdName);
            }
        }

        System.out.println(GameConstants.LIGHT_PURPLE + "───────────────────────────────────────────" + GameConstants.RESET);

        // Current Location
        System.out.println();
        System.out.println(GameConstants.LIGHT_PURPLE + "─────────────── Current Location ───────────────" + GameConstants.RESET);
        System.out.println("Location   : " + currentGate.getName());
        System.out.println("Description: " + currentGate.getDescription());
        System.out.println(playManager.getGateMap().getVisibleExits(currentGate, player));
        System.out.println(GameConstants.LIGHT_PURPLE + "───────────────────────────────────────────" + GameConstants.RESET);

        return false;
    }
}
