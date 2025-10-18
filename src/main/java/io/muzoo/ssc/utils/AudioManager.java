package io.muzoo.ssc.utils;

import java.util.HashMap;
import java.util.Map;

public class AudioManager {

    private static final Map<String, MusicPlayer> bgmMap = new HashMap<>();
    private static MusicPlayer currentBGM;

    // ---------- MENU / BGM ----------
    public static void playMenuBGM() {
        playBGM("menu", "src/main/resources/assets/music/menu.wav", true);
    }

    public static void playGameBGMForGate(String gateName) {
        String normalized = gateName.toLowerCase().replaceAll("[^a-z0-9]", "");
        String path;

        switch (normalized) {
            case "jeju" -> path = "src/main/resources/assets/music/beru.wav";
            case "restspot" -> path = "src/main/resources/assets/music/restspot.wav";
            case "thedoor" -> path = "src/main/resources/assets/music/igris.wav";
            case "dungeon", "dungeonf1", "dungeonf2", "dungeonf3", "dungeonf4" -> path = "src/main/resources/assets/music/dungeon.wav";
            case "dungeonf5" -> path = "src/main/resources/assets/music/floor5.wav";
            default -> path = "src/main/resources/assets/music/default.wav";
        }

        playBGM(normalized, path, true);
    }

    private static void playBGM(String id, String path, boolean loop) {
        stopCurrentBGM();
        MusicPlayer player = bgmMap.computeIfAbsent(id, k -> new MusicPlayer());
        player.playWav(path, loop);
        currentBGM = player;
    }

    public static void stopCurrentBGM() {
        if (currentBGM != null) currentBGM.stop();
    }

    // ---------- SOUND EFFECTS ----------
    public static void playAttackSound() {
        SoundPlayer.playSound("src/main/resources/assets/effects/attack.wav");
    }

    public static void playDeathSound() {
        SoundPlayer.playSound("src/main/resources/assets/effects/dead.wavv");
    }
}
