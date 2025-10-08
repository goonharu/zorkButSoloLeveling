package io.muzoo.ssc.parser;


/**
 * Enumeration of all valid command words.
 * Unknown commands use UNKNOWN.
 */
public enum CommandWord {
    PLAY("play"),
    LOAD("load"),
    SAVE("save"),
    HELP("help"),
    EXIT("exit"),
    UNKNOWN("?");

    private final String commandString;

    CommandWord(String commandString) {
        this.commandString = commandString;
    }

    public String toString() {
        return commandString;
    }
}
