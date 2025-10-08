package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;

public class QuitCommand extends GameCommand{

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        System.out.println("Ending mission...");
        return true;
    }
}
