package io.muzoo.ssc.game.ingame;

import java.util.Scanner;
import java.util.Set;

public class InGameParser {

    private final Scanner reader;
    private final InGameCommandWords commands;

    // for compound commands like - attack with
    private static final Set<String> COMPOUND_COMMANDS = Set.of(
            "attack with"
    );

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
        // 1) Try to match a compound command at the start (e.g., "attack with")
        String lower = inputLine.toLowerCase();
        String matchedCompound = null;
        for (String cc : COMPOUND_COMMANDS) {
            if (lower.startsWith(cc + " ") || lower.equals(cc)) {
                matchedCompound = cc;
                break;
            }
        }

        if (matchedCompound != null) {
            word1 = matchedCompound;                              // e.g. "attack with"
            word2 = inputLine.substring(matchedCompound.length()) // remainder after the phrase
                              .trim();                            // e.g. "dull blade"
        } else {
            // 2) Fallback: single-word command + remainder as argument
            int firstSpace = inputLine.indexOf(' ');
            if (firstSpace == -1) {
                word1 = inputLine;        // e.g. "map"
            } else {
                word1 = inputLine.substring(0, firstSpace);          // e.g. "take"
                word2 = inputLine.substring(firstSpace + 1).trim();  // e.g. "dull blade"
            }
        }
    }

        InGameCommandWord commandWord = commands.getCommandWord(word1);
        return new InGameCommand(commandWord, word2);
    }
}
