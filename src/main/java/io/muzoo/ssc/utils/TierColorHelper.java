package io.muzoo.ssc.utils;

import io.muzoo.ssc.game.enums.ElementType;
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

    private static String getElementColor(ElementType element) {
        switch (element) {
            case FIRE:     return GameConstants.RED;
            case WATER:    return GameConstants.BLUE;
            case ELECTRIC: return GameConstants.YELLOW;
            case LIGHT:    return GameConstants.WHITE;
            case DARK:     return GameConstants.MAGENTA;
            case NEUTRAL:
            default:       return GameConstants.TIER_COMMON;
        }
    }

     public static String getColoredElementTag(ElementType element) {
        if (element == null) return "";
        String pretty = element.name().substring(0,1) + element.name().substring(1).toLowerCase();
        return getElementColor(element) + "[" + pretty + "]" + GameConstants.RESET;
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

    public static String formatItemName(String itemName, ItemTier tier, ElementType element) {
        String tierTag = getColoredTierTag(tier);
        String elementTag = (element != null) ? " " + getColoredElementTag(element) : "";
        return tierTag + elementTag + " " + itemName + GameConstants.RESET;
    }

    // Overload: format without element
    public static String formatItemName(String itemName, ItemTier tier) {
        return getColoredTierTag(tier) + " " + itemName;
    }
}
