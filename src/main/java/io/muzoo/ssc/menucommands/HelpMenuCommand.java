package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.Game;
import io.muzoo.ssc.parser.Command;

public class HelpMenuCommand implements MenuCommand {

    @Override
    public boolean execute(Game game, Command command) {
        game.getParser().showCommands();
        return false;
    }
}
