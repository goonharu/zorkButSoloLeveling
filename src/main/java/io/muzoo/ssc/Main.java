package io.muzoo.ssc;

import io.muzoo.ssc.assignment.tracker.SscAssignment;
import io.muzoo.ssc.utils.AudioManager;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        AudioManager.playMenuBGM();
        Game begin = new Game();
        begin.play();
    }
}

