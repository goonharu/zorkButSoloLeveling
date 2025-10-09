package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class Gold extends Item {

    private final int amount;

    public Gold(int amount) {
        super(amount + " Gold", "Currency to purchase rare items.", ItemTier.COMMON);
        this.amount = amount;
    }

    public int getAmount() { return amount; }

    @Override
    public void use(Player player, Monster target) {
        player.addGold(amount);
        System.out.println("You gained " + amount + " gold. (Total: " + player.getGold() + ")");
    }
}
