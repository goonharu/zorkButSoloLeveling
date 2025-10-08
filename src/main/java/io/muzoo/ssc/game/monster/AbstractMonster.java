package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public abstract class AbstractMonster implements Monster {

    protected String name;
    protected int hp;
    protected int atk;
    protected ElementType elementType;

    public AbstractMonster(String name, int hp, int atk, ElementType elementType) {
        this.name = name;
        this.hp = hp;
        this.atk = atk;
        this.elementType = elementType;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHp() {
        return hp;
    }

    @Override
    public int getAtk() {
        return atk;
    }

    @Override
    public ElementType getElementType() {
        return elementType;
    }

    @Override
    public boolean isDead() {
        return hp <= 0;
    }

    @Override
    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
        System.out.println(name + " takes " + damage + " damage! (" + hp + " HP left)");
        if (hp <= 0) {
            System.out.println(name + " has been defeated!");
        }
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println(name + " attacks the hunter for " + atk + " damage!");
        player.takeDamage(atk);
        if (player.getHp() <= 0) {
            System.out.println("You have been defeated by " + name + "...");
        }
    }
}
