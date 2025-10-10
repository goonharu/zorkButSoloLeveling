package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.map.Gate;

public class LeaveCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        Gate gate = playManager.getCurrentGate();
        if (gate == null || !gate.getName().equalsIgnoreCase("Rest Spot")) {
            System.out.println("There's nothing to leave here.");
            return false;
        }

        System.out.println("You step away from the shop counter.");

        System.out.println(playManager.getGateMap().getVisibleExits(gate, playManager.getPlayer()));
        return false;
    }
}
