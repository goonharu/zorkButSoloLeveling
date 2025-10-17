package io.muzoo.ssc.game;

import io.muzoo.ssc.utils.GameConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TrueEndingSequence {

    private final PlayManager playManager;

    public TrueEndingSequence(PlayManager playManager) {
        this.playManager = playManager;
    }

    public void trigger() {
        try {
            System.out.println(GameConstants.DARK_PURPLE +
                "\nBeru collapses... his obsidian carapace fractures, leaking a pit darkness instead of light or blood..." +
                GameConstants.RESET);
            Thread.sleep(2000);

            System.out.println(GameConstants.LIGHT_PURPLE +
                "\"Oh My Liege.....\"" + GameConstants.RESET);
            Thread.sleep(2500);

            System.out.println(GameConstants.YELLOW +
                "The dungeon quakes violently. Darkness floods every corner..." + GameConstants.RESET);

            Thread.sleep(1500);
            System.out.println(GameConstants.LIGHT_PURPLE +
                "\nFor a moment, you thought you were trapped...." + GameConstants.RESET);
            Thread.sleep(2000);

            System.out.println(GameConstants.CYAN +
                "\n" + playManager.getPlayer().getName() +
                "You feel the darkness stares at you..." + GameConstants.RESET);
            Thread.sleep(2000);


            System.out.println(GameConstants.PURPLE +
                "Suddenly, all the bosses you fought on the way appear before you...." + GameConstants.RESET);
            Thread.sleep(2500);

            System.out.println(GameConstants.YELLOW +
                "\nAnd they kneeled in front of the chosen one..." + GameConstants.RESET);
            Thread.sleep(2000);

            System.out.println(GameConstants.LIGHT_PURPLE +
                "The true monarch of shadow has evolved..." + GameConstants.RESET);
            Thread.sleep(2500);

             // Display the ARISE ASCII slowly
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(getClass().getResourceAsStream("/outro.txt")))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(GameConstants.LIGHT_PURPLE + line + GameConstants.RESET);
                    Thread.sleep(45);
                }
            }
            Thread.sleep(40000);

            System.exit(0);

        } catch (IOException | InterruptedException e) {
            System.out.println("Ending sequence interrupted: " + e.getMessage());
        }
    }
}
