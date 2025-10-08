package io.muzoo.ssc.parser;

import io.muzoo.ssc.ui.MenuPrinter;

import java.io.PrintStream;
import java.util.HashSet;

public class CommandWords {

    private final HashSet<String> validCommands;

    public CommandWords() {
        validCommands = new HashSet<>();
        validCommands.add("play");
        validCommands.add("load");
        validCommands.add("save");
        validCommands.add("help");
        validCommands.add("exit");
    }

    public boolean isCommand(String aString) {
        return validCommands.contains(aString);
    }

    public String getCommandWord(String word) {
        if (isCommand(word)) {
            return word;
        } else {
            return null;
        }
    }

    public void showAll(PrintStream out) {
        MenuPrinter.printStartUpCommands(out);
    }
}
