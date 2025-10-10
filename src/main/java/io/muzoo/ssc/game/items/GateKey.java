package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class GateKey extends Item {

    protected String name;
    protected String description;
    ItemTier tier;

    public GateKey(String name, String description, ItemTier tier) {
        super(name, description, tier);

    }

    @Override
    public void use(Player player, Monster target) {
        System.out.println("You turn the " + this.name + " in your hand — it feels warm with faint magic. Try going to a sealed room.");
    }

    @Override
    public boolean isConsumable() {
        return true;
    }
}
