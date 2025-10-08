package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;

public abstract class Weapon extends Item {

    protected int baseDamage;
    protected ElementType elementType;

    public Weapon(String name, String description, int baseDamage, ElementType elementType) {
        super(name, description);
        this.baseDamage = baseDamage;
        this.elementType = elementType;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public ElementType getElementType() {
        return elementType;
    }
}
