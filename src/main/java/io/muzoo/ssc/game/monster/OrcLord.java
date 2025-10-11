package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class OrcLord extends AbstractMonster {

    public OrcLord() {
        super("Orc Lord", 800, 60, ElementType.LIGHT, 50, 0, 10);
    }

    @Override
    public void roar() {
        System.out.println("⚔ The Orc Lord bellows: 'You dare challenge me, mortal?!'");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("The Orc manifested curse spells onto " + player.getName());
        super.attackPlayer(player);
    }

}
