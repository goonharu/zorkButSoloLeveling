package io.muzoo.ssc.save;

import io.muzoo.ssc.game.map.GateMap;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.game.rest.RestSpotService;
import io.muzoo.ssc.game.items.Item;
import java.util.List;
import java.util.Map;

public class GameSave {

    private Player player;
    private GateMap gateMap;
    private RestSpotService shopService;
    private Map<String, List<String>> droppedItems;
    private Map<String, List<String>> unclaimedLoots;
    private String currentGateName;
    private int mapStage;

    public Player getPlayer() { return player; }
    public GateMap getGateMap() { return gateMap; }
    public RestSpotService getShopService() { return shopService; }
    public Map<String, List<String>> getDroppedItems() { return droppedItems; }
    public Map<String, List<String>> getUnclaimedLoots() { return unclaimedLoots; }
    public String getCurrentGateName() { return currentGateName; }

    public void setPlayer(Player player) { this.player = player; }
    public void setGateMap(GateMap gateMap) { this.gateMap = gateMap; }
    public void setShopService(RestSpotService shopService) { this.shopService = shopService; }
    public void setDroppedItems(Map<String, List<String>> droppedItems) { this.droppedItems = droppedItems; }
    public void setUnclaimedLoots(Map<String, List<String>> unclaimedLoots) { this.unclaimedLoots = unclaimedLoots; }
    public void setCurrentGateName(String currentGateName) { this.currentGateName = currentGateName; }
    public int getMapStage() { return mapStage; }
    public void setMapStage(int mapStage) { this.mapStage = mapStage; }
}
