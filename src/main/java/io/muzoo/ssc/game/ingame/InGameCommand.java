package io.muzoo.ssc.game.ingame;

public class InGameCommand {

    private final InGameCommandWord commandWord;
    private final String secondWord;

    public InGameCommand(InGameCommandWord commandWord, String secondWord) {
        this.commandWord = commandWord;
        this.secondWord = secondWord;
    }

    public InGameCommandWord getCommandWord() {
        return commandWord;
    }

    public String getSecondWord() {
        return secondWord;
    }

    public boolean hasSecondWord() {
        return secondWord != null;
    }

    public boolean isUnknown() {
        return commandWord == InGameCommandWord.UNKNOWN;
    }
}
