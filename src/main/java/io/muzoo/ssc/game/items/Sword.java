package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;

public class Sword extends Weapon {

    public Sword(String name, String description, int atkDamage, ElementType elementType) {
        this(name, description, atkDamage, elementType, ItemTier.COMMON);
    }

    public Sword(String name, String description, int atkDamage, ElementType elementType, ItemTier tier) {
        super(name, description, atkDamage, elementType, tier);
    }
}
