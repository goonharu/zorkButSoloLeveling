package io.muzoo.ssc.game;

import io.muzoo.ssc.game.ingame.*;
import io.muzoo.ssc.game.ingame.commands.GameCommand;
import io.muzoo.ssc.utils.GameConstants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PlayManager {

    private String mapName;
    private final InGameParser parser;
    private final InGameCommandWords commandWords;

    public PlayManager(String mapName) {
        this.mapName = mapName;
        this.parser = new InGameParser();
        this.commandWords = new InGameCommandWords();
    }

    public void start() {
        printMissionHeader();
        printStoryIntro("/story_intro.txt");

        System.out.println("\n" + GameConstants.LIGHT_PURPLE + "Your mission begins now. Type 'help' or 'map' to begin." + GameConstants.RESET);

        boolean finished = false;

        // Main in-game loop
        while (!finished) {
            InGameCommand command = parser.getCommand();
            finished = processCommand(command);
        }

        System.out.println(GameConstants.PURPLE + "Mission terminated." + GameConstants.RESET);
    }

    private void printMissionHeader() {
        System.out.println(GameConstants.LIGHT_PURPLE + "Starting new mission: " + mapName + GameConstants.RESET);
    }

    private boolean processCommand(InGameCommand command) {
        InGameCommandWord commandWord = command.getCommandWord();
        GameCommand action = commandWords.get(commandWord);

        if (action == null) {
            System.out.println("Invalid option.");
            return false;
        }

        return action.execute(this, command);

    }

    private void printStoryIntro(String filePath) {
        try (InputStream inputStream = getClass().getResourceAsStream(filePath); BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

            if (inputStream == null) {
                System.out.println("Error: story file not found.");
                return;
            }

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                Thread.sleep(60);
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Failed to load story: " + e.getMessage());
        }
    }

    public String getCurrentMapPath() {
        return "/maps/firstMap.txt";
    }
}

