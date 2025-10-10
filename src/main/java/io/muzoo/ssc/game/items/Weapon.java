package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public abstract class Weapon extends Item {

    protected int physicalDamage;
    protected int magicDamage;
    protected ElementType elementType;

    public Weapon(String name, String description, int physicalDamage, int magicDamage, ElementType elementType, ItemTier tier) {
        super(name, description, tier);
        this.physicalDamage = physicalDamage;
        this.magicDamage = magicDamage;
        this.elementType = elementType;
    }


    public int getPhysicalDamage() {
        return physicalDamage;
    }

    public int getMagicDamage() { return magicDamage; }

    public ElementType getElementType() {
        return elementType;
    }

    @Override
    public void use(Player player, Monster target) {
        System.out.println("Equip this weapon to attack enemies — not usable directly.");
    }

}
