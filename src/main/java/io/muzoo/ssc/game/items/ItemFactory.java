package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.items.weapons.Sword;
import io.muzoo.ssc.game.items.weapons.Wand;

public class ItemFactory {

    public static Item createItem(String itemId) {
        if (itemId == null) return null;

        itemId = itemId.trim().toLowerCase().replaceAll("[^a-z0-9]", "");

        switch (itemId) {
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

            case "venomfang":
                return new Sword(
                        "Venom Fang",
                        "A sleek, serpent-fang blade dripping with deadly venom. +25 Physical Water Damage",
                        25, 0,
                        ElementType.WATER,
                        ItemTier.RARE
                );

            case "equivalentexchange":
                return new Wand(
                        "Equivalent Exchange",
                        "A mysterious ring radiating light energy — grants immense magical power at no physical cost. +30 Magic Light Damage",
                        30,
                        ElementType.LIGHT,
                        ItemTier.SUPER_RARE
                );

            case "knightkiller":
                return new Sword(
                        "Knight Killer",
                        "A cursed sword said to slay even kings. It radiates dark energy. +30 Physical Dark Damage",
                        30, 0,
                        ElementType.DARK,
                        ItemTier.SUPER_RARE
                );

            case "orbofavarice":
                return new Wand(
                        "Orb of Avarice",
                        "A curse orb radiating fiery greed. + 40 Magic Fire Damage",
                        40,
                        ElementType.FIRE,
                        ItemTier.SUPER_RARE
                );

            case "baruka's grimoire":
            case "barukasgrimoire":
                return new Wand(
                        "Baruka's Grimoire",
                         "A tome brimming with storm sigils. + 40 Magic Electric Damage",
                        40,
                        ElementType.ELECTRIC,
                        ItemTier.SUPER_RARE
                );

            case "dragonstrident":
                return new Wand(
                    "Dragon's Trident",
                    "A legendary wand pulsing with the power of frozen storms. + 40 Magic Water Damage",
                    40,
                    ElementType.WATER,
                    ItemTier.SUPER_RARE
                );

            case "bluemonsoon":
                return new Sword(
                    "Blue Monsoon",
                    "A blade of pure skyfire—its edge sings against the dark. + 100 Physical Light Damage",
                    100,
                    0,
                    ElementType.LIGHT,
                    ItemTier.ULTRA_RARE
                );


            case "demonkingslongsword":
                return new Sword(
                        "Demon King's Long Sword",
                        "Forged in darkness, this blade radiates overwhelming power. " +
                                "+ 300 Physical and + 300 Magical Dark Damage with + 50% Critical Rate and + 100% Critical Damage",
                        300, 300,
                        ElementType.DARK,
                        ItemTier.LEGENDARY,
                        50, 100
                );

            case "kamishswrath":
                return new Sword(
                        "Kamish's Wrath",
                        "A blade forged from the bones of the first dragon, wreathed in eternal darkness." +
                                "+ 450 Physical and + 450 Magical Dark Damage with + 70% Critical Rate and + 100% Critical Damage and 90% Stun Chance",
                        450, 450,
                        ElementType.DARK,
                        ItemTier.IMMORTAL,
                        70, 100, 90
                );

            case "healingpotion":
                return new HealingPotion(
                        "Healing Potion",
                        "Restores 50 HP.",
                        50,
                        ItemTier.UNCOMMON
                );

            case "map-v1":
            case "mapv1":
                return new MapItem(
                        "Map-V1",
                        "A parchment that reveals nearby Gates.",
                        1,
                        ItemTier.COMMON
                );

            case "map-v2":
            case "mapv2":
                return new MapItem(
                        "Map-V2",
                        "A parchment that reveals nearby Gates.",
                        2,
                        ItemTier.UNCOMMON
                );

            case "map-v3":
            case "mapv3":
                return new MapItem(
                        "Map-V3",
                        "A parchment that reveals nearby Gates.",
                        3,
                        ItemTier.RARE
                );

            case "monarchsrunestone":
            case "runestone":
                return new GateKey(
                        "Monarch's Rune Stone",
                        "A stone held by someone worthy of Monarch's Title. Try Going North of the Capital City.",
                        ItemTier.LEGENDARY
                );

            case "blank":
                return new GateKey(
                        "blank",
                        "A strange key that hums faintly. It might open the Dungeon.",
                        ItemTier.SUPER_RARE
                );

            case "cursekey":
            case "curse key":
                return new GateKey(
                        "Curse Key",
                        "A key cloaked with bizzare aura",
                        ItemTier.RARE
                );

            case "simple key":
            case "simplekey":
                return new GateKey(
                        "Simple Key",
                        "A small bronze key that unlocks certain sealed paths.",
                        ItemTier.UNCOMMON
                );

            case "10gold":
            case "gold10":
                return new Gold(10);

            case "50gold":
            case "gold50":
                return new Gold(50);

            case "100gold":
            case "gold100":
                return new Gold(100);

            case "500gold":
            case "gold500":
                return new Gold(500);

            default:
                System.err.println("⚠️ Unknown item ID during load: " + itemId);
                return null;
        }
    }
}
