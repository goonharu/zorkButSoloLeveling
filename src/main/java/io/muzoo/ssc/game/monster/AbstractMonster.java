package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;

public abstract class AbstractMonster implements Monster {

    protected String name;
    protected int hp;
    protected int atk;
    protected ElementType elementType;
    private boolean hasRoared = false;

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
    public int getAttack() {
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
        hp -= damage;
        if ( hp < 0) hp = 0;
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println(name + " attacks the hunter for " + atk + " damage!");
        player.takeDamage(atk);
        System.out.println("Player HP: " + player.getHp());
        if (player.getHp() <= 0) {
            System.out.println("You have been defeated by " + name + "...");
        }
    }

    @Override
    public boolean hasRoared() {
        return hasRoared;
    }

    @Override
    public void setHasRoared(boolean hasRoared) {  // ✅ fully implemented here
        this.hasRoared = hasRoared;
    }

    @Override
    public void roar() {
        System.out.println(name + " roars!");
    }
}
