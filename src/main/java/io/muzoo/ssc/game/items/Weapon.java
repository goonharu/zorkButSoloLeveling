package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public abstract class Weapon extends Item {

    protected int physicalDamage;
    protected int magicDamage;
    protected ElementType elementType;
    protected double critRate;   // percentage (0–100)
    protected double critDamage; // percentage (0–100 extra dmg on crits)
    protected double stunChance;

    // standard weapon
    public Weapon(String name, String description, int physicalDamage, int magicDamage, ElementType elementType, ItemTier tier) {
        this(name, description, physicalDamage, magicDamage, elementType, tier, 0, 0, 0);
    }

    // Constructor with crit stats
    public Weapon(String name, String description, int physicalDamage, int magicDamage,
                  ElementType elementType, ItemTier tier,
                  double critRate, double critDamage) {
        this(name, description, physicalDamage, magicDamage, elementType, tier, critRate, critDamage, 0);
    }

    // weapon with critical stats
    public Weapon(String name, String description, int physicalDamage, int magicDamage,
                  ElementType elementType, ItemTier tier,
                  double critRate, double critDamage, double stunChance) {
        super(name, description, tier);
        this.physicalDamage = physicalDamage;
        this.magicDamage = magicDamage;
        this.elementType = elementType;
        this.critRate = critRate;
        this.critDamage = critDamage;
        this.stunChance = stunChance;
    }

    public int getPhysicalDamage() {
        return physicalDamage;
    }

    public int getMagicDamage() { return magicDamage; }

    public ElementType getElementType() {
        return elementType;
    }

    public double getCritRate() { return critRate; }

    public double getCritDamage() { return critDamage; }

    public double getStunChance() { return stunChance; }

    @Override
    public void use(Player player, Monster target) {
        System.out.println("Equip this weapon to attack enemies — not usable directly.");
    }

}
