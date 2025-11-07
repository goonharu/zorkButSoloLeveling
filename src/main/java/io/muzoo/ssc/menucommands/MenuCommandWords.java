package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.parser.CommandWord;
import java.util.EnumMap;
import java.util.Map;

public class MenuCommandWords {

    private final Map<CommandWord, MenuCommand> commands = new EnumMap<>(CommandWord.class);

    public void register(CommandWord word, MenuCommand command) {
        commands.put(word, command);
    }

    public MenuCommand get(CommandWord word) {
        return commands.get(word);
    }

    public boolean isCommand(CommandWord word) {
        return commands.containsKey(word);
    }
}
