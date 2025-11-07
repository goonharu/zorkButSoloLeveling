package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.Game;
import io.muzoo.ssc.parser.Command;

public class ExitMenuCommand implements MenuCommand {

    @Override
    public boolean execute(Game game, Command command) {
        System.out.println("Exiting game...");
        return true; // signals to quit loop
    }
}
