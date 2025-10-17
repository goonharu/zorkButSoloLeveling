package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.utils.GameConstants;

import java.util.Arrays;

public class RollCommand extends GameCommand {

    private static final double DROP_RATE = 0.1;
    private static final int PITY_LIMIT = 1000;
    private static int rollCount = 0;
    private static boolean obtained = false;

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        // if obtained, stop
        if (obtained) {
            System.out.println(GameConstants.YELLOW +
                "You already possess Kamish's Wrath. The chamber remains silent." +
                GameConstants.RESET);
            return false;
        }

        String currentGate = playManager.getCurrentGate().getName().toLowerCase();
        if (!currentGate.equals("secret chamber")) {
            System.out.println("You can only gamble in the Secret Chamber");
            return false;
        }

        String secretWord = command.hasSecondWord() ?command.getSecondWord().toLowerCase() : "";

        // Easter Egg
        if (secretWord.equalsIgnoreCase("ilovesungjiah")) {
            obtainWeapon(playManager);
            return false;
        }

        rollCount++;
        System.out.println(GameConstants.LIGHT_PURPLE +
            "Rolling for Kamish's Wrath... (" + rollCount + "/" + PITY_LIMIT + ")" +
            GameConstants.RESET);
        drawProgressBar(rollCount, PITY_LIMIT);

        double chance = Math.random() * 100;

        if (chance < DROP_RATE || rollCount >= PITY_LIMIT) {
            obtainWeapon(playManager);
        } else {
            System.out.println(GameConstants.DARK_PURPLE +
                "Skill Issue." + GameConstants.RESET);
        }

        return false;
    }

    private void drawProgressBar(int rolls, int max) {
        int filled = (int) ((double) rolls / max * 10);
        StringBuilder bar = new StringBuilder(GameConstants.YELLOW + "🔮 [");
        for (int i = 0; i < 10; i++) {
            if (i < filled) bar.append(GameConstants.LIGHT_PURPLE).append("■");
            else bar.append(GameConstants.DARK_PURPLE).append("□");
        }
        bar.append(GameConstants.YELLOW).append("] ").append(rolls).append("/").append(max).append(GameConstants.RESET);
        System.out.println(bar);
    }

    private void obtainWeapon(PlayManager playManager) {
        obtained = true;
         System.out.println(GameConstants.YELLOW +
            "✨ Divine light erupts from the altar! ✨" + GameConstants.RESET);
        System.out.println(GameConstants.LIGHT_PURPLE +
            "You have obtained the Immortal weapon — Kamish's Wrath!" +
            GameConstants.RESET);

        playManager.getGateMap()
                .getWorldItemManager()
                .addItemsByIds(
                        playManager.getCurrentGate(),
                        Arrays.asList("kamishswrath")
                );

        System.out.println(GameConstants.LIGHT_PURPLE +
                "Possible Drops: Kamish's Wrath (Immortal, Dark)" +
                GameConstants.RESET);
    }

    public static void resetGacha() {
        rollCount = 0;
        obtained = false;
    }
}
