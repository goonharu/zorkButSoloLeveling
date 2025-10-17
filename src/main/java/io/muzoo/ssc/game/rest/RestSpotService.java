package io.muzoo.ssc.game.rest;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.MapItem;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.items.Weapon;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.TierColorHelper;

import java.util.LinkedHashMap;
import java.util.Map;

public class RestSpotService {

    private static final String REST_NAME = "Rest Spot";

    // Stable order for menu numbers
    private final Map<String, Integer> priceTable = new LinkedHashMap<>();

    public RestSpotService() {
        priceTable.put("Healing Potion", 10);
        priceTable.put("Map-V2", 20);
        priceTable.put("Map-V3", 50);
        priceTable.put("blank", 150);
        priceTable.put("Demon King's Long Sword", 5000);
    }

    public void onEnter(Gate gate, PlayManager playManager) {
        if (gate == null) return;

        if (!gate.getName().equalsIgnoreCase(REST_NAME)) return;

        Player player = playManager.getPlayer();
        player.restoreFullHp();
        System.out.println(
                GameConstants.GREEN + "You feel rejuvenated. Your Hp has been fully restored! HP: "
                        + player.getHp() + GameConstants.RESET);

        // Show shop
        printShopMenu(player);
    }

    public void printShopMenu(Player player) {
        System.out.println();
        System.out.println(GameConstants.LIGHT_PURPLE + GameConstants.CENTER + "     === Rest Spot - Shop ===" + GameConstants.RESET);
        System.out.println(GameConstants.CENTER + "         Your Gold: " + player.getGold());

        if (priceTable.isEmpty()) {
            System.out.println("                " +"The shop is currently out of stock.");
            System.out.println("                " + "Type:  leave  to continue adventuring");
        }

        int idx = 1;
        for (var entry : priceTable.entrySet()) {
            Item preview = toFactoryItem(entry.getKey());
            String lineName;
            if (preview != null) {
                String display = (preview instanceof Weapon)
                        ? TierColorHelper.formatItemName(preview.getName(), preview.getTier(),
                                ((Weapon) preview).getElementType())
                        : TierColorHelper.formatItemName(preview.getName(), preview.getTier());
                lineName = display;
            } else {
                lineName = entry.getKey();
            }
            System.out.printf(GameConstants.CENTER + "%d) %s - %d gold%n", idx++, lineName, entry.getValue());
        }
        System.out.println("                " + "Type:  buy <number>  or  buy <item name>   (e.g., 'buy 1' or 'buy healing potion')");
        System.out.println("                " + "Type:  leave  to continue adventuring");
    }

    /**
     * Purchase flow:
     * - Deduct gold
     * - Add item to inventory
     * - If MapItem: unlock stage immediately and remove from shop
     * - If Weapon: remove from shop (one-time purchase)
     * - Reprint updated menu
     */
    public boolean attemptPurchase(String query, PlayManager playManager) {
        if (query == null || query.isBlank()) {
            System.out.println("Buy what?");
            return false;
        }

        Player player = playManager.getPlayer();

        String normalized = normalize(query);

        // Check if the query is an index or name
        int wantedIndex = -1;
        try {
            wantedIndex = Integer.parseInt(normalized);
        } catch (NumberFormatException ignored) {}

        String wantedName = null;
        int i = 1;
        for (String name : priceTable.keySet()) {
            if (wantedIndex == i || normalize(name).equals(normalized)) {
                wantedName = name;
                break;
            }
            i++;
        }

        if (wantedName == null) {
            System.out.println("That item is not sold here.");
            return false;
        }

        int price = priceTable.get(wantedName);
        if (player.getGold() < price) {
            System.out.println("You don't have enough gold.");
            return false;
        }

        Item item = toFactoryItem(wantedName);
        if (item == null) {
            System.out.println("Item unavailable right now.");
            return false;
        }

        // Deduct gold and give item
        player.spendGold(price);
        player.getInventory().addItem(item);

        // Purchase confirmation
        String confirmation = (item instanceof Weapon)
                ? TierColorHelper.formatItemName(item.getName(), item.getTier(),
                    ((Weapon) item).getElementType())
                : TierColorHelper.formatItemName(item.getName(), item.getTier());

        System.out.printf("You bought %s for %d gold. (Gold left: %d)%n",
                confirmation, price, player.getGold());

        if (item instanceof MapItem)  {
            int stage = ((MapItem) item).getStageToUnlock();
            playManager.unlockMapStage(stage);
            // Map items are one time offers
            priceTable.remove(wantedName);
        }

        if (item instanceof Weapon
                || item.getName().toLowerCase().startsWith("map-v")
                || item.getName().toLowerCase().startsWith("blank")) {
            priceTable.remove(wantedName);
        }

        // Print updated menu after successful purchase
        printShopMenu(player);
        return true;
    }

    // Helper Methods

    private String normalize(String s) {
        return s.toLowerCase().trim().replaceAll("\\s+", "");
    }

    private Item toFactoryItem(String displayName) {
        switch (displayName.toLowerCase()) {
            case "healing potion":
                return ItemFactory.createItem("healingpotion");
            case "map-v2":
                return ItemFactory.createItem("mapv2");
            case "map-v3":
                return ItemFactory.createItem("mapv3");
            case "blank":
                return ItemFactory.createItem("blank");
            case "demon king's long sword":
                return ItemFactory.createItem("demonkingslongsword");
            default:
                return null;
        }
    }

    public Map<String, Integer> getPriceTable() {
        return priceTable;
    }

    public void setPriceTable(Map<String, Integer> newTable) {
        priceTable.clear();
        priceTable.putAll(newTable);
    }

}
