package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.utils.GameConstants;

import java.util.LinkedHashMap;
import java.util.Map;

public class HelpCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        System.out.println(GameConstants.LIGHT_PURPLE + "\n=== Command List ===" + GameConstants.RESET);

        Map<String, String> commands = new LinkedHashMap<>();

        // Core actions
        commands.put("go <direction>", "Move to the another gate. Example: go east");
        commands.put("attack with <weapon>", "Attack the enemy using your weapon.");
        commands.put("take <item>", "Pick up an item from the area.");
        commands.put("use <item>", "Use a potion or special item from your inventory.");
        commands.put("info", "Display your current stats (HP, ATK, Magic, Gold, Inventory, Current Location).");

        // Map / progression
        commands.put("map", "Show your current map progress.");
        commands.put("buy <item>", "Attempt to buy items at the rest spot/shop.");
        commands.put("leave", "Leave the shop.");

        // Special / story
        commands.put("roll", "Attempt to roll for rare loot in the Secret Chamber.");
        commands.put("help", "Show this command list again.");
        commands.put("quit", "Exit the game session.");

        // Print commands in nice formatting
        for (Map.Entry<String, String> entry : commands.entrySet()) {
            System.out.printf(
                "%s%-20s%s %s%n",
                GameConstants.CYAN, entry.getKey(), GameConstants.RESET, entry.getValue()
            );
        }

        System.out.println(GameConstants.LIGHT_PURPLE + "======================" + GameConstants.RESET);
        return false;
    }
}
