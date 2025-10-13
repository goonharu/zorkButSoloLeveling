package io.muzoo.ssc.game.player;

import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.HealthBarDisplay;

public class Player {

    private String name;
    private int hp;
    private int maxHp;
    private int atk;
    private int magicDmg;
    private double critRate;
    private double critDmg;
    private int gold;
    private boolean inDungeon = false;

    private final Inventory inventory;

    public Player(String name) {
        this.name = name;
        this.maxHp = 100;
        this.hp = maxHp;
        this.atk = 10; // set this back to 10
        this.magicDmg = 10;
        this.critRate = 0.0;
        this.critDmg = 0.0;
        this.gold = 10000; // set this back to 10

        this.inventory = new Inventory();
    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAtk() {
        return atk;
    }

    public int getMagicDmg() {
        return magicDmg;
    }

    public double getCritRate() {
        return critRate;
    }

    public double getCritDmg() {
        return critDmg;
    }

    public int getGold() {
        return gold;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public void setHp(int hp) {
        this.hp = Math.min(hp, maxHp);
    }

    public void restoreFullHp() {
        this.hp = this.maxHp;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public void setMagicDmg(int magicDmg) {
        this.magicDmg = magicDmg;
    }

    public void setCritRate(double critRate) {
        this.critRate = critRate;
    }

    public void setCritDmg(double critDmg) {
        this.critDmg = critDmg;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    // Basic Functions
    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
        HealthBarDisplay.display("Player", hp, maxHp);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void increaseAtk(int bonus) {
        atk += bonus;
    }

    // Adjust stats from items or leveling
    public void addGold(int amount) {
        gold += amount;
    }

    public void spendGold(int amount) {
        gold = Math.max(0, gold - amount);
    }

    public void applyBossDefeatBonuses(int hpGain, int atkGain, int magicGain) {
        int oldMaxHp = maxHp;
        int oldAtk = atk;
        int oldMagic = magicDmg;

        maxHp += hpGain;
        atk += atkGain;
        magicDmg += magicGain;

        // Cap current HP at new max
        if (hp > maxHp) hp = maxHp;

        System.out.printf(
            "%n%sBoss defeated! Stats increased!%s%n" +
            "  • Max HP: %d → %d%n" +
            "  • ATK: %d → %d%n" +
            "  • Magic DMG: %d → %d%n",
            GameConstants.LIGHT_PURPLE, GameConstants.RESET,
            oldMaxHp, maxHp,
            oldAtk, atk,
            oldMagic, magicDmg
        );
    }

    public boolean isInDungeon() {
        return inDungeon;
    }

    public void setInDungeon(boolean inDungeon) {
        this.inDungeon = inDungeon;
    }


}
