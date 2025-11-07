package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.Game;
import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.rest.RestSpotService;
import io.muzoo.ssc.parser.Command;
import io.muzoo.ssc.save.GameSave;
import io.muzoo.ssc.save.SaveLoadService;

public class LoadMenuCommand implements MenuCommand {

    @Override
    public boolean execute(Game game, Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Usage: load <name>");
            return false;
        }

        String saveName = command.getSecondWord().trim();
        if (saveName.isEmpty()) {
            System.out.println("⚠ Invalid load name. Usage: load <name>");
            return false;
        }

        GameSave saveData = SaveLoadService.load(saveName);
        if (saveData == null) return false;

        if (saveData.getGateMap() == null || saveData.getPlayer() == null) {
            System.out.println("Invalid or incomplete save data. Could not load game.");
            return false;
        }

        saveData.getGateMap().initTransientFields();
        saveData.getPlayer().getInventory().restoreItems();

        PlayManager pm = new PlayManager(saveData.getGateMap());
        pm.setRestSpotService(new RestSpotService());
        pm.setPlayer(saveData.getPlayer());
        pm.setRestSpotService(saveData.getShopService());
        pm.getGateMap().getDroppedItemManager().loadDroppedItemsFromIds(saveData.getDroppedItems());
        pm.getGateMap().getWorldItemManager().loadUnclaimedLootsFromIds(
                saveData.getUnclaimedLoots(),
                saveData.getGateMap().getAllGates()
        );
        pm.setCurrentGate(saveData.getGateMap().getGate(saveData.getCurrentGateName()));
        pm.setMapStage(saveData.getMapStage());

        pm.start();
        return false;
    }
}
