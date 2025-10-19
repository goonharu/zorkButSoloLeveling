package io.muzoo.ssc;

import io.muzoo.ssc.game.rest.RestSpotService;
import io.muzoo.ssc.parser.Command;
import io.muzoo.ssc.parser.CommandWord;
import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.parser.Parser;
import io.muzoo.ssc.save.GameSave;
import io.muzoo.ssc.save.SaveLoadService;
import io.muzoo.ssc.ui.IntroScreen;

public class Game {

    private final Parser parser;
    private String mapName;

    public Game() {
        parser = new Parser();
    }

    public void play() {
        printMenu();

        boolean finished = false;
        while (!finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println();
    }

    private void printMenu() {
        new IntroScreen().show(System.out);
    }

    private boolean processCommand(Command command) {
        CommandWord commandWord = command.getCommandWord();

        if (commandWord == CommandWord.UNKNOWN) {
            System.out.println("Invalid Option.");
            return false;
        }

        switch (commandWord) {
            case PLAY:
                handlePlay(command);
                break;

            case SAVE:
                handleSave(command);
                break;

            case LOAD:
                handleLoad(command);
                break;

            case HELP:
                parser.showCommands();
                break;

            case EXIT:
                System.out.println("Exiting game...");
                return true;

            default:
                System.out.println("Unknown command");
                break;
        }
        return false;
    }

    private void handlePlay(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Usage: play <name>");
            return;
        }

        mapName = command.getSecondWord().trim();
        PlayManager playManager = new PlayManager(mapName);
        playManager.start();
    }

    private void handleSave(Command command) {
        if (PlayManager.activeInstance == null) {
            System.out.println("You must be in a game to save!");
            return;
        }

        if (!command.hasSecondWord()) {
            System.out.println("Usage: save <name>");
            return;
        }

        String saveName = command.getSecondWord().trim();
        if (saveName.isEmpty()) {
            System.out.println("⚠ Invalid save name. Usage: save <name>");
            return;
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
    }

    private void handleLoad(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Usage: load <name>");
            return;
        }

        String saveName = command.hasSecondWord() ? command.getSecondWord().trim() : "save";

         if (saveName.isEmpty()) {
            System.out.println("⚠ Invalid load name. Usage: load <name>");
            return;
        }

        GameSave saveData = SaveLoadService.load(saveName);
        if (saveData == null) return;

        if (saveData.getGateMap() == null || saveData.getPlayer() == null) {
            System.out.println("Invalid or incomplete save data. Could not load game.");
            return;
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
    }
}
