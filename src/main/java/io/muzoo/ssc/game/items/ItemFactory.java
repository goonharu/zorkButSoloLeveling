package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;

public class ItemFactory {

    public static Item createItem(String itemId) {
        if (itemId == null) return null;

        switch (itemId.toLowerCase()) {
            case "dullblade":
                return new Sword(
                        "Dull Blade",
                        "A worn blade. + 10 Atk, Neutral Element.",
                        10,
                        ElementType.NEUTRAL,
                        ItemTier.COMMON
                );

            case "healingpotion":
                return new HealingPotion(
                        "Healing Potion",
                        "Restores 50 HP.",
                        50,
                        ItemTier.UNCOMMON
                );

            case "mapv1":
                return new Map(
                        "Map-V1",
                        "A parchment that reveals nearby Gates.",
                        1,
                        ItemTier.COMMON
                );

            default:
                throw new IllegalArgumentException("Unknow item ID: " + itemId);
        }
    }
}
