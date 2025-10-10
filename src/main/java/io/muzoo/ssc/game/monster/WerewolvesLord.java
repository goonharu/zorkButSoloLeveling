package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class WerewolvesLord extends AbstractMonster {

    public WerewolvesLord() {

        super("Werewolves Lord", 100, 10, ElementType.FIRE);

        // Reward Values
        this.rewardHp = 10;
        this.rewardAtk = 5;
        this.rewardMagic = 0;

    }

    @Override
    public void roar() {
        System.out.println("The Werewolves Lord howls, with its jaws covering with metal gears.");
    }

    @Override
    public void setHasRoared(boolean hasRoared) {
        super.setHasRoared(hasRoared);
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("The Werewolves Lord launched at the " + player.getName());
        super.attackPlayer(player);
    }
}
