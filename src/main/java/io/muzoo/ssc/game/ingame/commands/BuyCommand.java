package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.map.Gate;

public class BuyCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        Gate gate = playManager.getCurrentGate();
        if (gate == null || !gate.getName().equalsIgnoreCase("Rest Spot")) {
            System.out.println("There is no shop here.");
            return false;
        }

        String req = command.getSecondWord();
        boolean confirmed = playManager.getRestSpotService().attemptPurchase(req, playManager);
        if (!confirmed) {
            System.out.println("Purchase failed.");
        }
        return false;
    }
}
