package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.HealthBarDisplay;

public class HealingPotion extends Item {

    private final int healAmount;

    public HealingPotion(String name, String description, int healAmount) {
        this(name, description, healAmount, ItemTier.COMMON);
    }

    public HealingPotion(String name, String description, int healAmount, ItemTier tier) {
        super(name, description, tier);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Player player, Monster target) {
       int before = player.getHp();
        player.heal(healAmount);
        int after = player.getHp();
        System.out.printf(
            "%sYou drank %s and restored %d HP!%s%n",
            GameConstants.GREEN, name, (after - before), GameConstants.RESET
        );

        // Show the updated HP bar
        HealthBarDisplay.display("Player", player.getHp(), player.getMaxHp());
    }

    @Override
    public boolean isConsumable() {
        return true;
    }

}
