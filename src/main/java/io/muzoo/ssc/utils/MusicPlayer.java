package io.muzoo.ssc.utils;

import javax.sound.sampled.*;
import java.io.*;
// BGM
public class MusicPlayer {

    private Clip wavClip;

    public void playWav(String filePath, boolean loop) {
        stop();
        if (!filePath.toLowerCase().endsWith(".wav")) {
            System.err.println("Unsupported audio formate: " + filePath);
        }

        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(filePath));
            wavClip = AudioSystem.getClip();
            wavClip.open(audioInputStream);
            if (loop) wavClip.loop(Clip.LOOP_CONTINUOUSLY);
            wavClip.start();
        } catch (Exception e) {
            System.err.println("Failed to play wav: " + e.getMessage());
        }
    }

    public void stop() {
        if (wavClip != null && wavClip.isRunning()) {
            wavClip.stop();
            wavClip.close();
        }
    }
}
