package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public class GiantSerpent extends AbstractMonster {

    // set atk and hp to 250, 20
    public GiantSerpent() {
        super("Giant Serpent", 250, 20, ElementType.WATER, 30, 5, 0);
    }

    @Override
    public void roar() {
        System.out.println("The Giant Serpent hisses loudly, shaking the ground as water surges around!");
    }

    @Override
    public void setHasRoared(boolean hasRoared) {
        super.setHasRoared(hasRoared);
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("The Giant Serpent lashes out with a tidal strike against " + player.getName() + "!");
        super.attackPlayer(player);
    }
}
