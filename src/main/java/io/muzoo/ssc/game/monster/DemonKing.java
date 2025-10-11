package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class DemonKing extends AbstractMonster {
    public DemonKing() {
        super("Demon King", 3500, 150, ElementType.DARK, 250, 75, 45);
    }

    @Override public void roar() {
        System.out.println("Darkness descends—'Kneel.'");
    }

    @Override public void attackPlayer(Player player) {
        System.out.println("The Demon King rends reality with a crushing blow!");
        super.attackPlayer(player);
    }
}
