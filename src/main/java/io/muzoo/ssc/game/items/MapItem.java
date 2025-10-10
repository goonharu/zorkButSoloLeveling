package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.enums.ItemTier;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class MapItem extends Item {

    private final int stageToUnlock;

    public MapItem(String name, String description, int stageToUnlock) {
        this(name, description, stageToUnlock, ItemTier.RARE); // if you keep QUEST, else pick a tier you like
    }

    public MapItem(String name, String description, int stageToUnlock, ItemTier tier) {
        super(name, description, tier);
        this.stageToUnlock = stageToUnlock;
    }

    public int getStageToUnlock() {
        return stageToUnlock;
    }

    @Override
    public void use(Player player, Monster target) {
        System.out.println("This map is already active.");
    }

    /** Called automatically on pickup (TakeCommand). */
    public void applyUnlock(PlayManager playManager) {
        playManager.unlockMapStage(stageToUnlock);
    }
}
