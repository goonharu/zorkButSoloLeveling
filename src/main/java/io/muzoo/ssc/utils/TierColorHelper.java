package io.muzoo.ssc.utils;

import io.muzoo.ssc.game.enums.ItemTier;

public class TierColorHelper {

    /**
     * Returns the correct ANSI color for a given item tier.
     */
    public static String getColor(ItemTier tier) {
        switch (tier) {
            case UNCOMMON:    return GameConstants.TIER_UNCOMMON;
            case RARE:        return GameConstants.TIER_RARE;
            case SUPER_RARE:  return GameConstants.TIER_SUPER_RARE;
            case ULTRA_RARE:  return GameConstants.TIER_ULTRA_RARE;
            case LEGENDARY:   return GameConstants.TIER_LEGENDARY;
            case IMMORTAL:    return GameConstants.TIER_IMMORTAL;
            default:          return GameConstants.TIER_COMMON;
        }
    }

    /**
     * Returns the tier tag formatted with color and reset code.
     * Example: "[Rare]" in blue.
     */
    public static String getColoredTierTag(ItemTier tier) {
        return getColor(tier) + "[" + tier.name().replace("_", " ") + "]" + GameConstants.RESET;
    }

    /**
     * Utility to print a full colored item label.
     * Example: [Rare] Aqua Blade
     */
    public static String formatItemName(String itemName, ItemTier tier) {
        return getColor(tier) + "[" + tier.name().replace("_", " ") + "] " + itemName + GameConstants.RESET;
    }


}
