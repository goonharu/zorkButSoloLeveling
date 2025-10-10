package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.items.weapons.Sword;
import io.muzoo.ssc.game.items.weapons.Wand;

public class ItemFactory {

    public static Item createItem(String itemId) {
        if (itemId == null) return null;

        switch (itemId.toLowerCase()) {
            case "dullblade":
                return new Sword(
                        "Dull Blade",
                        "A worn-out sword that still cuts true. +10 Physical Neutral Damage.",
                        10,0,
                        ElementType.NEUTRAL,
                        ItemTier.COMMON
                );

            case "demonicfiresword":
                return new Sword(
                        "Demonic Fire Sword",
                        "A blade engulfed in flames. +25 Physical Fire Damage.",
                        25, 0,
                        ElementType.FIRE,
                        ItemTier.RARE
                );

            case "lightningwand":
                return new Wand(
                        "Lightning Wand",
                        "A wand crackling with electric energy. +25 Magic Lightning Damage.",
                        25,
                        ElementType.ELECTRIC,
                        ItemTier.RARE
                );

            case "demonkingslongsword":
                return new Sword(
                        "Demon King's Long Sword",
                        "Forged in darkness, this blade radiates overwhelming power.",
                        300, 300,
                        ElementType.DARK,
                        ItemTier.IMMORTAL,
                        50, 100
                );


            case "healingpotion":
                return new HealingPotion(
                        "Healing Potion",
                        "Restores 50 HP.",
                        50,
                        ItemTier.UNCOMMON
                );

            case "mapv1":
                return new MapItem(
                        "Map-V1",
                        "A parchment that reveals nearby Gates.",
                        1,
                        ItemTier.COMMON
                );

            case "mapv2":
                return new MapItem(
                        "Map-V2",
                        "A parchment that reveals nearby Gates.",
                        2,
                        ItemTier.UNCOMMON
                );

            case "mapv3":
                return new MapItem(
                        "Map-V3",
                        "A parchment that reveals nearby Gates.",
                        3,
                        ItemTier.RARE
                );

            case "simple key":
            case "simplekey":
                return new SimpleKey();


            case "gold10":
                return new Gold(10);

            default:
                throw new IllegalArgumentException("Unknown item ID: " + itemId);
        }
    }
}
