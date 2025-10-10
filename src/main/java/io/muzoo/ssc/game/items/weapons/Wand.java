package io.muzoo.ssc.game.items.weapons;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.items.Weapon;

public class Wand extends Weapon {

    public Wand(String name, String description, int magicDamage, ElementType elementType, ItemTier tier) {
        super(name, description, 0, magicDamage, elementType, tier);

    }
}
