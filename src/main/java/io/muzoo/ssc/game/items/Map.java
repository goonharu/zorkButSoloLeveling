package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class Map extends Item {

    private final int stageToUnlock;

    public Map(String name, String description, int stageToUnlock) {
        super(name, description);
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
