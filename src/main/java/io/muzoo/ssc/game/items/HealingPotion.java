package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class HealingPotion extends Item {

    private final int healAmount;

    public HealingPotion(String name, String description, int healAmount) {
        super(name, description);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Player player, Monster target) {
        player.heal(healAmount);
        System.out.println("You drink the " + getName() + ". Restored " + healAmount + " HP!");
    }

}
