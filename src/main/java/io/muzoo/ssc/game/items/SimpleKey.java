package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class SimpleKey extends Item {

    public SimpleKey() {
        super("Simple Key",
                "A small bronze key that unlocks certain sealed paths.",
                ItemTier.UNCOMMON);
    }

    @Override
    public void use(Player player, Monster target) {
        System.out.println("You turn the Simple Key in your hand — it feels warm with faint magic. Try going to a sealed room.");
    }

    @Override
    public boolean isConsumable() {
        return true;
    }
}
