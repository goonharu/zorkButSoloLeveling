package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public abstract class Weapon extends Item {

    protected int baseDamage;
    protected ElementType elementType;

    public Weapon(String name, String description, int baseDamage, ElementType elementType) {
        this(name, description, baseDamage, elementType, ItemTier.COMMON);
    }

    public Weapon(String name, String description, int baseDamage, ElementType elementType, ItemTier tier) {
        super(name, description, tier);
        this.baseDamage = baseDamage;
        this.elementType = elementType;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public ElementType getElementType() {
        return elementType;
    }

    @Override
    public void use(Player player, Monster target) {
        System.out.println("Equip this weapon to attack enemies — not usable directly.");
    }

}
