package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Beru extends AbstractMonster {

    public Beru() {
        super("Beru", 300000, 150, ElementType.LIGHT, 0, 0, 0);
    }

    @Override
    public void roar() {
        System.out.println("Beru screeches, shaking heaven and earth!");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("Beru launched himself with a thundering speed, scratching " + player.getName());
        super.attackPlayer(player);
    }
}
