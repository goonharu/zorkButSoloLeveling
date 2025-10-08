package io.muzoo.ssc.parser;

import io.muzoo.ssc.ui.MenuPrinter;

import java.io.PrintStream;
import java.util.HashMap;

public class CommandWords {

    private final HashMap<String, CommandWord> validCommands;

    public CommandWords() {
        validCommands = new HashMap<>();
        for (CommandWord command : CommandWord.values()) {
            if (command != CommandWord.UNKNOWN) {
                validCommands.put(command.toString(), command);
            }
        }
    }

    public CommandWord getCommandWord(String commandWord) {
        if (commandWord == null) {
            return CommandWord.UNKNOWN;
        }

        CommandWord command = validCommands.get(commandWord.toLowerCase());
        return (command != null) ? command : CommandWord.UNKNOWN;
    }

    public boolean isCommand(String aString) {
        return validCommands.containsKey(aString.toLowerCase());
    }

    public void showAll(PrintStream out) {
        MenuPrinter.printStartUpCommands(out);
    }
}
