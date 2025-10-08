package io.muzoo.ssc.game.ingame;

public enum InGameCommandWord {
    MAP("map"),
    GO("go"),
    ATTACK("attack"),
    TAKE("take"),
    USE("use"),
    INFO("info"),
    QUIT("quit"),
    UNKNOWN("?");

    private final String commandString;

    InGameCommandWord(String commandString) {
        this.commandString = commandString;
    }

    public String toString() {
        return commandString;
    }
}
