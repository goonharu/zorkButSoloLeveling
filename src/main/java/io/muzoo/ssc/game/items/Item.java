package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public abstract class Item {
    private final String name;
    private final String description;

    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }

    public abstract void use(Player player, Monster target);
}
