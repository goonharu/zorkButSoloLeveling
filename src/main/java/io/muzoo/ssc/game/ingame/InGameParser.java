package io.muzoo.ssc.game.ingame;

import java.util.Scanner;

public class InGameParser {

    private final Scanner reader;
    private final InGameCommandWords commands;

    public InGameParser() {
        reader = new Scanner(System.in);
        commands = new InGameCommandWords();
    }

    public InGameCommand getCommand() {
        System.out.println("> ");
        String inputLine = reader.nextLine().trim();

        String word1 = null;
        String word2 = null;

        if (!inputLine.isEmpty()) {
            String[] parts = inputLine.split("\\s+", 2);
            word1 = parts[0];
            if (parts.length > 1) word2 = parts[1];
        }

        InGameCommandWord commandWord = commands.getCommandWord(word1);
        return new InGameCommand(commandWord, word2);
    }
}
