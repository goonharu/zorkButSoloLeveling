package io.muzoo.ssc;

import io.muzoo.ssc.command.Command;
import io.muzoo.ssc.parser.Parser;

public class Game {

    private final Parser parser;
    private String mapName;

    public Game() {
        parser = new Parser();
    }

    public void play() {
        printMenu();

        boolean finished = false;
        while (!finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println();
    }

    private void printMenu() {
        new IntroScreen().show(System.out);
    }

    private boolean processCommand(Command command) {
        String commandWord = command.getCommandWord();

        if (commandWord == null) {
            System.out.println("Invalid Option.");
            return false;
        }
        switch (commandWord) {
            case "play":
                handlePlay(command);
                break;

            case "help":
                parser.showCommands();
                break;

            case "exit":
                System.out.println("Exiting game...");
                return true;

            default:
                System.out.println("Unknown command");
                break;
        }
        return false;
    }

    private void handlePlay(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Play what? You must specify a map name.");
            return;
        }

        mapName = command.getSecondWord();
        System.out.println("Selected map: " + mapName);
        // load the map
    }
}
