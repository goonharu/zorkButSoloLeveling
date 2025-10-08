package io.muzoo.ssc.game.enums;

/**
 * Defines elemental affinities for monsters and weapons.
 */
public enum ElementType {
    FIRE,
    WATER,
    ELECTRIC,
    LIGHT,
    DARK,
    NEUTRAL,
    NONE;

    /**
     * Returns a damage multiplier based on weapon vs monster interaction.
     * Example multipliers:
     *  - Fire > Electric (1.5x)
     *  - Water > Fire (1.5x)
     *  - Electric > Water (1.5x)
     *  - Light > Dark (1.5x)
     *  - Dark > Light (1.5x)
     *  - Neutral always 1.0x
     */
    public double getMultiplierAgainst(ElementType target) {
        if (this == NONE || target == NONE) return 1.0;
        if (this == NEUTRAL || target == NEUTRAL) return 1.0;

        switch (this) {
            case FIRE:
                if (target == ELECTRIC) return 2.0;
                if (target == WATER) return 0.5;
                break;
            case WATER:
                if (target == FIRE) return 2.0;
                if (target == ELECTRIC) return 0.5;
                break;
            case ELECTRIC:
                if (target == WATER) return 2.0;
                if (target == FIRE) return 0.5;
                break;
            case LIGHT:
                if (target == DARK) return 2.0;
                if (target == LIGHT) return 0.5;
                break;
            case DARK:
                if (target == LIGHT) return 2.0;
                if (target == DARK) return 0.5;
                break;
        }
        return 1.0;
    }
}
