package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class PsychoHunter extends AbstractMonster {

    public PsychoHunter() {
        super("Psycho Hunter", 500, 25, ElementType.FIRE, 30, 0, 5);
    }

    @Override
    public void roar() {
        System.out.println("A murderous aura erupts — the Psycho Hunter locks eyes with you!");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("The Psycho Hunter lunges with blazing fury at " + player.getName() + "!");
        super.attackPlayer(player);
    }
}
