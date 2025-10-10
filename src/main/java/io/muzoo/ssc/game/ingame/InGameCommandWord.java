package io.muzoo.ssc.game.ingame;

public enum InGameCommandWord {
    MAP("map"),
    GO("go"),
    ATTACK_WITH("attack with"),
    TAKE("take"),
    USE("use"),
    INFO("info"),
    QUIT("quit"),
    BUY("buy"),
    LEAVE("leave"),
    UNKNOWN("?");

    private final String commandString;

    InGameCommandWord(String commandString) {
        this.commandString = commandString;
    }

    public String toString() {
        return commandString;
    }
}
