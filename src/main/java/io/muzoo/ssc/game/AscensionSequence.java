package io.muzoo.ssc.game;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class AscensionSequence {

    private final PlayManager playManager;

    public AscensionSequence(PlayManager playManager) {
        this.playManager = playManager;
    }

    public void trigger(BufferedReader reader) {
        try (InputStream inputStream = getClass().getResourceAsStream("/outro.txt");
             BufferedReader fileReader = new BufferedReader(new InputStreamReader(inputStream))) {

            if (inputStream == null) {
                System.out.println("Error: ARISE banner not found.");
                return;
            }

            int colorIndex = 0;
            String[] colors = {
                    GameConstants.DARK_PURPLE,
                    GameConstants.PURPLE,
                    GameConstants.LIGHT_PURPLE
            };

            System.out.println();
            String line;
            while ((line = fileReader.readLine()) != null) {
                System.out.println(colors[colorIndex % colors.length] + line + GameConstants.RESET);
                colorIndex++;
            }

            String center = GameConstants.CENTER + GameConstants.CENTER + GameConstants.CENTER ;
            System.out.println();
            System.out.println(GameConstants.LIGHT_PURPLE + center + "A new monarch has evolved." + GameConstants.RESET);
            System.out.println();

            System.out.print(center + "End the game? (yes / no): ");

            String input = reader.readLine().trim().toLowerCase();

            if (input.equals("no") || input.equals("n")) {
                returnPlayerToDungeonEntrance();
            } else {
                System.out.println(GameConstants.PURPLE + GameConstants.CENTER + GameConstants.CENTER +
                        "                            The world kneels before the Monarch of Shadows..." + GameConstants.RESET);
            }

        } catch (IOException e) {
            System.out.println("Failed to display ARISE banner: " + e.getMessage());
        }
    }

    private void returnPlayerToDungeonEntrance() {
        Player player = playManager.getPlayer();
        Gate dungeonEntrance = playManager.getGateMap().getGate("dungeon");

        if (dungeonEntrance == null) {
            System.out.println("Error: Dungeon entrance not found!");
            return;
        }

        player.setInDungeon(false);
        playManager.setCurrentGate(dungeonEntrance);

        System.out.println(GameConstants.PURPLE + GameConstants.CENTER + GameConstants.CENTER +
                        "                            You stand as Monarch. The story continues..." + GameConstants.RESET);
        System.out.println(GameConstants.PURPLE + GameConstants.CENTER + GameConstants.CENTER +
                "                            The abyss recedes. You step out at the Dungeon entrance..." + GameConstants.RESET);
        System.out.println("\n" + GameConstants.LIGHT_PURPLE + dungeonEntrance.getName() + GameConstants.RESET);
        System.out.println(dungeonEntrance.getDescription());
        System.out.println(playManager.getGateMap().getVisibleExits(dungeonEntrance, player));
        dungeonEntrance.setBossDefeated(true);
        playManager.getGateMap().printDropsForGate(dungeonEntrance);
    }
}
