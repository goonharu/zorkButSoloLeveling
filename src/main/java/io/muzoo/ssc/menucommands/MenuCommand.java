package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.Game;
import io.muzoo.ssc.parser.Command;

public interface MenuCommand {
    boolean execute(Game game, Command command);
}
