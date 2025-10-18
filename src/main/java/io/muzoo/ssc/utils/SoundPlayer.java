package io.muzoo.ssc.utils;

import javax.sound.sampled.*;
import java.io.*;

// Sound effects
public class SoundPlayer {

    public static void playSound(String filePath) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(filePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            System.err.println("Failed to play sound: " + filePath);
        }
    }
}
