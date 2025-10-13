package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Hydra extends AbstractMonster {
    // set hp back to 1800, atk 80
    public Hydra() {
        super("Hydra", 180000, 8000,  ElementType.DARK,   120,  25, 25);
    }

    @Override public void roar() {
        System.out.println("The Hydra hisses—each head writhes with malice.");
    }

    @Override public void attackPlayer(Player player) {
        System.out.println("The Hydra lashes out with a flurry of bites!");
        super.attackPlayer(player);
    }
}
