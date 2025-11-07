package io.muzoo.ssc.menucommands;

import io.muzoo.ssc.Game;
import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.parser.Command;
import io.muzoo.ssc.save.GameSave;
import io.muzoo.ssc.save.SaveLoadService;

public class SaveMenuCommand implements MenuCommand {

    @Override
    public boolean execute(Game game, Command command) {
        if (PlayManager.activeInstance == null) {
            System.out.println("You must be in a game to save!");
            return false;
        }

        if (!command.hasSecondWord()) {
            System.out.println("Usage: save <name>");
            return false;
        }

        String saveName = command.getSecondWord().trim();
        if (saveName.isEmpty()) {
            System.out.println("⚠ Invalid save name. Usage: save <name>");
            return false;
        }

        var pm = PlayManager.activeInstance;
        GameSave saveData = new GameSave();
        saveData.setPlayer(pm.getPlayer());
        saveData.setGateMap(pm.getGateMap());
        saveData.setShopService(pm.getRestSpotService());
        saveData.setDroppedItems(pm.getGateMap().getDroppedItemManager().getAllDroppedItemIds());
        saveData.setUnclaimedLoots(pm.getGateMap().getWorldItemManager().getUnclaimedLootsIds());
        saveData.setCurrentGateName(pm.getCurrentGate().getName());
        saveData.setMapStage(pm.getMapStage());

        SaveLoadService.save(saveData, saveName);
        return false;
    }
}
