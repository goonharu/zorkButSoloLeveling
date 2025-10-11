package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Baruka extends AbstractMonster {

    public Baruka() {
        super("Baruka", 1000, 60, ElementType.ELECTRIC, 50, 0, 10);
    }

    @Override
    public void roar() {
        System.out.println("Crackling arcs dance across the chamber—Baruka - The Leader of The Elves - raises his grimoire!");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("Baruka unleashes a surge of lightning!");
        super.attackPlayer(player);
    }
}
