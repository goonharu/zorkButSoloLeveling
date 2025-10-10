package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class GoblinLord extends AbstractMonster {

    public GoblinLord() {
        super("Goblin Lord", 250, 20, ElementType.ELECTRIC);

        this.rewardHp = 30;
        this.rewardAtk = 5;
        this.rewardMagic = 0;
    }

     @Override
    public void roar() {
        System.out.println("The Goblin Lord crackles with lightning.");
    }

    @Override
    public void setHasRoared(boolean hasRoared) {
        super.setHasRoared(hasRoared);
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("The Goblin Lord launched at the " + player.getName());
        super.attackPlayer(player);
    }
}
