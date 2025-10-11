package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class Ceberus extends AbstractMonster {

    public Ceberus() {
        super("Ceberus", 1200, 60, ElementType.FIRE, 100, 20, 20);
    }

    @Override
    public void roar() {
        System.out.println("Three heads roar in unison—the gatekeeper of flame awakens!");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("Ceberus breathes gouts of fire!");
        super.attackPlayer(player);
    }
}
