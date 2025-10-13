package io.muzoo.ssc.utils;

public class HealthBarDisplay {

    private static final int BAR_LENGTH = 35;

    public static void display(String name, int currentHp, int maxHp) {
        if (maxHp <= 0) return;

        double ratio = (double) currentHp / maxHp;
        int filled = (int) Math.round(ratio * BAR_LENGTH);

        // Color depends on remaining HP %
        String color;
        if (ratio > 0.6) color = GameConstants.GREEN;
        else if (ratio > 0.3) color = GameConstants.YELLOW;
        else color = GameConstants.RED;

        System.out.printf("%s%s%s HP:%n", GameConstants.YELLOW, name, GameConstants.RESET);

        System.out.print(GameConstants.LIGHT_PURPLE + "[" + GameConstants.RESET);

        // Animated fill: draw gradually
        for (int i = 0; i < BAR_LENGTH; i++) {
            try {
                Thread.sleep(25);
            } catch (InterruptedException ignored) {}

            if (i < filled)
                System.out.print(color + "■" + GameConstants.RESET);
            else
                System.out.print(GameConstants.DARK_PURPLE + "□" + GameConstants.RESET);
        }

        System.out.print(GameConstants.LIGHT_PURPLE + "] " + GameConstants.RESET);
        System.out.printf("%s%d/%d%s%n", GameConstants.YELLOW, currentHp, maxHp, GameConstants.RESET);
    }
}
