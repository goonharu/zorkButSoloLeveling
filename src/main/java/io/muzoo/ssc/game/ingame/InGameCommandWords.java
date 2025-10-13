package io.muzoo.ssc.game.ingame;

import io.muzoo.ssc.game.ingame.commands.*;
import java.util.HashMap;

public class InGameCommandWords {

    private final HashMap<InGameCommandWord, GameCommand> commands = new HashMap<>();
    private final HashMap<String, InGameCommandWord> wordLookUp = new HashMap<>();

    public InGameCommandWords() {

        for (InGameCommandWord cmd : InGameCommandWord.values()) {
            if (cmd != InGameCommandWord.UNKNOWN) {
                wordLookUp.put(cmd.toString(), cmd);
            }
        }

        commands.put(InGameCommandWord.MAP, new MapCommand());
        commands.put(InGameCommandWord.QUIT, new QuitCommand());
        commands.put(InGameCommandWord.GO, new GoCommand());
        commands.put(InGameCommandWord.INFO, new InfoCommand());
        commands.put(InGameCommandWord.TAKE, new TakeCommand());
        commands.put(InGameCommandWord.ATTACK_WITH, new AttackWithCommand());
        commands.put(InGameCommandWord.USE, new UseCommand());
        commands.put(InGameCommandWord.BUY, new BuyCommand());
        commands.put(InGameCommandWord.LEAVE, new LeaveCommand());
        commands.put(InGameCommandWord.ROLL, new RollCommand());
        commands.put(InGameCommandWord.HELP, new HelpCommand());
        commands.put(InGameCommandWord.DROP, new DropCommand());
    }

    /**
     * Converts a user-typed string into an InGameCommandWord enum.
     */
    public InGameCommandWord getCommandWord(String input) {
        if (input == null) return InGameCommandWord.UNKNOWN;
        InGameCommandWord cmd = wordLookUp.get(input.toLowerCase());
        return (cmd != null) ? cmd : InGameCommandWord.UNKNOWN;
    }

    /**
     * Retrieves the actual GameCommand object associated with a command word.
     */
    public GameCommand get(InGameCommandWord commandWord) {
        return commands.get(commandWord);
    }
}
