package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.Game;
import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.parser.Command;

public class PlayMenuCommand implements MenuCommand {

    @Override
    public boolean execute(Game game, Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Usage: play <map_name>");
            return false;
        }

        String mapName = command.getSecondWord().trim();
        PlayManager playManager = new PlayManager(mapName);
        playManager.start();
        return false;
    }

}
