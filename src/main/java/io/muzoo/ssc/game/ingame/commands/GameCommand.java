package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;

/**
 * Abstract base class for all in-game commands.
 */
public abstract class GameCommand {
    /**
     * Executes the command.
     *
     * @param playManager the main game session manager
     * @param command     the parsed player input
     * @return true if the game should end, false otherwise
     */
    public abstract boolean execute(PlayManager playManager, InGameCommand command);
}
