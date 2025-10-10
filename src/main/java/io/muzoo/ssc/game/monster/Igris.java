package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Igris extends AbstractMonster {

    public Igris() {
        super("Igris", 500, 50, ElementType.DARK, 100, 20, 20);
    }

    @Override
    public void roar() {
        System.out.println("The air chills—IGRIS draws his blade, shadows coiling around him!");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("Igris strikes with a sweeping shadow slash!");
        super.attackPlayer(player);
    }
}
