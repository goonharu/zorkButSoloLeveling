package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Velzard extends AbstractMonster {

    public Velzard() {
        super("Velzard", 1500, 80, ElementType.WATER, 100, 20, 20);
    }

    @Override
    public void roar() {
        System.out.println("Velzard descends in a storm of frost, freezing the air around you!");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("Velzard unleashes a torrent of icy magic!");
        super.attackPlayer(player);
    }
}
