package io.muzoo.ssc.save;

import com.google.gson.*;
import io.muzoo.ssc.game.items.Item;
import io.muzoo.ssc.game.items.ItemFactory;
import io.muzoo.ssc.game.monster.*;
import io.muzoo.ssc.utils.GameConstants;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;

public class SaveLoadService {

    private static final String SAVE_PATH = "savegame.json";

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(Item.class, new JsonDeserializer<Item>() {
                @Override
                public Item deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                        throws JsonParseException {

                    JsonObject obj = json.getAsJsonObject();

                    // Some items might be null or empty
                    if (obj == null || !obj.has("name")) return null;

                    String id = obj.get("name").getAsString();
                    try {
                        // Rebuild from your ItemFactory
                        return ItemFactory.createItem(id);
                    } catch (Exception e) {
                        System.err.println("⚠️ Unknown item during load: " + id);
                        return null;
                    }
                }
            })

            .registerTypeAdapter(Monster.class, new JsonDeserializer<Monster>() {
                @Override
                public Monster deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                        throws JsonParseException {
                    JsonObject obj = json.getAsJsonObject();
                    if (obj == null || !obj.has("name")) return null;
                    String name = obj.get("name").getAsString().toLowerCase();

                    switch (name) {
                        case "werewolves lord": return new WerewolvesLord();
                        case "goblin lord": return new GoblinLord();
                        case "giant serpent": return new GiantSerpent();
                        case "igris": return new Igris();
                        case "orc lord": return new OrcLord();
                        case "baruka": return new Baruka();
                        case "ceberus": return new Ceberus();
                        case "velzard": return new Velzard();
                        case "hydra": return new Hydra();
                        case "knights": return new Knights();
                        case "demon king": return new DemonKing();
                        case "beru": return new Beru();
                        case "psycho hunter": return new PsychoHunter();
                        default:
                            System.err.println("⚠️ Unknown monster during load: " + name);
                            return null;
                    }
                }
            })
            .setPrettyPrinting()
            .create();

    public static void save(GameSave saveData) {
        try (FileWriter writer = new FileWriter(SAVE_PATH)) {
            gson.toJson(saveData, writer);
            System.out.println(GameConstants.GREEN + "✅ Game saved successfully." + GameConstants.RESET);
        } catch (IOException e) {
            System.out.println("❌ Failed to save game: " + e.getMessage());
        }
    }

    public static GameSave load() {
        try (FileReader reader = new FileReader(SAVE_PATH)) {
            GameSave saveData = gson.fromJson(reader, GameSave.class);

            System.out.println(GameConstants.GREEN + "✅ Game loaded successfully." + GameConstants.RESET);
            return saveData;
        } catch (IOException e) {
            System.out.println(GameConstants.RED + "❌ No save file found or corrupted." + GameConstants.RESET);
            return null;
        }
    }
}
