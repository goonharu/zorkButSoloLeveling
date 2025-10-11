package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Knights extends AbstractMonster {
    public Knights() {
        super("Knights", 2300, 120, ElementType.LIGHT, 150, 30, 30);
    }

    @Override public void roar() {
        System.out.println("Gleaming armor forms a wall—'None shall pass.'");
    }

    @Override public void attackPlayer(Player player) {
        System.out.println("The Knights strike in perfect formation!");
        super.attackPlayer(player);
    }
}
