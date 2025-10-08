package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public interface Monster {

    String getName();
    int getHp();
    int getAtk();
    boolean isDead();

    ElementType getElementType();

    void takeDamage(int damage);
    void attackPlayer(Player player);
}
