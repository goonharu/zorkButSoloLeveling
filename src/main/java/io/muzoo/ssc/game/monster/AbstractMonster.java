package io.muzoo.ssc.game.monster;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.HealthBarDisplay;

public abstract class AbstractMonster implements Monster {

    protected String name;
    protected int hp;
    protected int maxHp;
    protected int atk;
    protected ElementType elementType;

    // has Roared?
    private boolean hasRoared = false;

    // Stats drop
    protected int rewardHp;
    protected int rewardAtk;
    protected int rewardMagic;

    public AbstractMonster(String name, int hp, int atk, ElementType elementType, int rewardHp, int rewardAtk, int rewardMagic) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.atk = atk;
        this.elementType = elementType;
        this.rewardHp = rewardHp;
        this.rewardAtk = rewardAtk;
        this.rewardMagic = rewardMagic;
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
        HealthBarDisplay.display(name, hp, maxHp);
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println(name + " attacks the hunter for " + atk + " damage!");
        player.takeDamage(atk);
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

    // Stats getters
    @Override
    public int getRewardHp() { return rewardHp; }

    @Override
    public int getRewardAtk() { return rewardAtk; }

    @Override
    public int getRewardMagic() { return rewardMagic; }

    @Override
    public void reset() {
        this.hp = this.maxHp;
        this.hasRoared = false;
    }


}
