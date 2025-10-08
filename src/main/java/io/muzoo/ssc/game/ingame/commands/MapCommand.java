package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.utils.GameConstants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MapCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        String mapPath = playManager.getCurrentMapPath();
        printMap(mapPath);

        // Print out the current location
        Gate currentGate = playManager.getCurrentGate();
        System.out.println(GameConstants.LIGHT_PURPLE +
               "                   ──────────────────────────────────────────" );
        System.out.println("                          You are currently at: " + GameConstants.RESET +
                currentGate.getName());
        System.out.println(GameConstants.LIGHT_PURPLE +
               "                   ──────────────────────────────────────────" + GameConstants.RESET);
        return false;
    }

    private void printMap(String mapFilePath) {
        try (InputStream inputStream = getClass().getResourceAsStream(mapFilePath);
             BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

            if (inputStream == null) {
                System.out.println("Map file not found: " + mapFilePath);
                return;
            }

            System.out.println();
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error reading map file: " + e.getMessage());
        }
    }
}
