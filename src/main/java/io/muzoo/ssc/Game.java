package io.muzoo.ssc;

import io.muzoo.ssc.parser.Command;
import io.muzoo.ssc.parser.CommandWord;
import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.parser.Parser;
import io.muzoo.ssc.ui.IntroScreen;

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
        CommandWord commandWord = command.getCommandWord();

        if (commandWord == CommandWord.UNKNOWN) {
            System.out.println("Invalid Option.");
            return false;
        }

        switch (commandWord) {
            case PLAY:
                handlePlay(command);
                break;

            case HELP:
                parser.showCommands();
                break;

            case EXIT:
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

        mapName = command.getSecondWord().trim();
        PlayManager playManager = new PlayManager(mapName);
        playManager.start();
    }
}
