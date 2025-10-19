package io.muzoo.ssc.game;

import io.muzoo.ssc.game.ingame.*;
import io.muzoo.ssc.game.ingame.commands.GameCommand;
import io.muzoo.ssc.game.ingame.commands.RollCommand;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.map.GateMap;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.game.rest.RestSpotService;
import io.muzoo.ssc.utils.AudioManager;
import io.muzoo.ssc.utils.GameConstants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PlayManager {

    private String mapName;
    private final InGameParser parser;
    private final InGameCommandWords commandWords;
    private final GateMap gateMap;
    private Gate currentGate;
    private Player player;
    private int mapStage = 0;
    private transient RestSpotService restSpotService;
    private final AscensionSequence ascensionSequence;
    public static PlayManager activeInstance;
    private boolean tutorialShown = false;

    public PlayManager(String mapName) {
        this.mapName = mapName;
        this.parser = new InGameParser();
        this.commandWords = new InGameCommandWords();
        this.gateMap = new GateMap();
        this.currentGate = gateMap.getStartingGate();
        this.player = new Player("Hunter");
        this.restSpotService = new RestSpotService();
        this.ascensionSequence = new AscensionSequence(this);
    }

    public PlayManager(GateMap loadedMap) {
        this.mapName = "Loaded Save";
        this.parser = new InGameParser();
        this.commandWords = new InGameCommandWords();
        this.gateMap = loadedMap;  // use the map from save file
        this.currentGate = loadedMap.getStartingGate();
        this.player = new Player("Hunter"); // placeholder, will be replaced by save data
        this.restSpotService = new RestSpotService();
        this.ascensionSequence = new AscensionSequence(this);
    }


    public void start() {
        RollCommand.resetGacha();
        activeInstance = this;
        printMissionHeader();
        printStoryIntro("/story_intro.txt");
        System.out.println("\n" + GameConstants.LIGHT_PURPLE + "Your mission begins now. Type 'help' or 'map' to begin." + GameConstants.RESET);

        enterGate(currentGate);

        // Main in-game loop
        boolean finished = false;
        while (!finished) {
            InGameCommand command = parser.getCommand();
            finished = processCommand(command);
        }

        System.out.println(GameConstants.PURPLE + "Mission terminated." + GameConstants.RESET);
    }


    private boolean processCommand(InGameCommand command) {
        InGameCommandWord commandWord = command.getCommandWord();
        GameCommand action = commandWords.get(commandWord);

        if (action == null) {
            System.out.println("Invalid option.");
            return false;
        }

        return action.execute(this, command);

    }

    public void enterGate(Gate gate) {
        this.currentGate = gate;

        AudioManager.stopCurrentBGM();
        AudioManager.playGameBGMForGate(currentGate.getName());
        System.out.println("\n" + GameConstants.LIGHT_PURPLE + gate.getName() + GameConstants.RESET);
        System.out.println(gate.getDescription());
        System.out.println(gateMap.getVisibleExits(gate, player));
        // show possible drops
        gateMap.printDropsForGate(gate);
    }

    public Gate getCurrentGate() {
        return currentGate;
    }

    public void setCurrentGate(Gate gate) {
        this.currentGate = gate;
    }

    public GateMap getGateMap() {
        return gateMap;
    }

    public Player getPlayer() {
        return player;
    }

    private void printMissionHeader() {
        System.out.println(GameConstants.LIGHT_PURPLE + "Starting new mission: " + mapName + GameConstants.RESET);
    }

    private void printStoryIntro(String filePath) {
        try (InputStream inputStream = getClass().getResourceAsStream(filePath); BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

            if (inputStream == null) {
                System.out.println("Error: story file not found.");
                return;
            }

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                Thread.sleep(60);
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Failed to load story: " + e.getMessage());
        }
    }

    public void unlockMapStage(int newStage) {
        if (newStage > mapStage) {
            mapStage = newStage;
            System.out.println(GameConstants.LIGHT_PURPLE +
                "Your map shimmers... New locations are now revealed!" +
                GameConstants.RESET);

            if (mapStage >= 2) {
                gateMap.unlockGate3();
            }

            if (mapStage >= 3) {
                gateMap.unlockFinalArea();
            }
        } else {
            System.out.println("Your map already shows these areas.");
        }
    }

    public String getCurrentMapPath() {
        switch (mapStage) {
            case 0: return "/maps/map_stage0.txt";
            case 1: return "/maps/map_stage1.txt";
            case 2: return "/maps/map_stage2.txt";
            case 3: return "/maps/full_map.txt";
            default: return "/maps/map_stage0.txt";
        }
    }

    public RestSpotService getRestSpotService() {
        return restSpotService;
    }

    public AscensionSequence getAscensionSequence() {
        return ascensionSequence;
    }

    public void handlePlayerDeath() {
        AudioManager.playDeathSound();
        AudioManager.stopCurrentBGM();
        Player player = getPlayer();
        player.restoreFullHp();

        if (player.isInDungeon()) {
            // respawn the dungeon bosses
            gateMap.resetDungeonBosses();
            // put the player out of the dungeon
            player.setInDungeon(false);
            System.out.println(GameConstants.PURPLE +
                    "The dungeon rejects your corpse... You awaken outside." +
                    GameConstants.RESET);
        }

        Gate respawnGate;

        if (gateMap.getGate("rest").isLocked()) {
            respawnGate = gateMap.getGate("seoul");
            System.out.println(GameConstants.LIGHT_PURPLE +
                "You collapse... but your consciousness returns to Seoul." +
                GameConstants.RESET);
        } else {
            respawnGate = gateMap.getGate("rest");
            System.out.println(GameConstants.LIGHT_PURPLE +
                "Your body reforms at the Rest Spot... safe once more." +
                GameConstants.RESET);
        }

        setCurrentGate(respawnGate);
        enterGate(respawnGate);
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setRestSpotService(RestSpotService restSpotService) {
         this.restSpotService = (restSpotService != null) ? restSpotService : new RestSpotService();
    }

    public int getMapStage() {
        return mapStage;
    }

    public void setMapStage(int mapStage) {
        this.mapStage = mapStage;
    }

    public boolean isTutorialShown() {
        return tutorialShown;
    }

    public void setTutorialShown(boolean tutorialShown) {
        this.tutorialShown = tutorialShown;
    }


}

