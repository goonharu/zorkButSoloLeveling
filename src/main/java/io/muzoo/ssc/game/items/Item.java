package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public abstract class Item {
    protected final String name;
    protected final String description;
    protected final ItemTier tier;

    public Item(String name, String description) {
        this(name, description, ItemTier.COMMON);
    }

    public Item(String name, String description, ItemTier tier) {
        this.name = name;
        this.description = description;
        this.tier = tier == null ? ItemTier.COMMON : tier;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public ItemTier getTier() { return tier; }

    public abstract void use(Player player, Monster target);

    public boolean isConsumable() { return false; }

    public String tierTag() {
        switch (tier) {
            case UNCOMMON: return "[Uncommon]";
            case RARE: return "[Rare]";
            case SUPER_RARE: return "[Super Rare]";
            case ULTRA_RARE: return "[Ultra Rare]";
            case LEGENDARY: return "[Legendary]";
            case IMMORTAL: return "[Immortal]";
            default: return "[Common]";
        }
    }
}
