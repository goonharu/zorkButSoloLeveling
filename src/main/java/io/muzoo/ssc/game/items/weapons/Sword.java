package io.muzoo.ssc.game.items.weapons;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.items.Weapon;

public class Sword extends Weapon {

    public Sword(String name, String description, int physicalDamage, int magicDamage, ElementType elementType, ItemTier tier) {
        super(name, description, physicalDamage, magicDamage, elementType, tier);
    }

    // overload for critical stats
    public Sword(String name, String description, int physicalDamage, int magicDamage,
                 ElementType elementType, ItemTier tier,
                 double critRate, double critDamage) {
        super(name, description, physicalDamage, magicDamage, elementType, tier, critRate, critDamage);
    }

    // overload for stun chance
    public Sword(String name, String description, int physicalDamage, int magicDamage,
                 ElementType elementType, ItemTier tier,
                 double critRate, double critDamage, double stunChance) {
        super(name, description, physicalDamage, magicDamage, elementType, tier, critRate, critDamage, stunChance);
    }
}
