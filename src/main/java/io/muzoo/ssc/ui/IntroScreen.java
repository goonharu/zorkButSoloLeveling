package io.muzoo.ssc.ui;

import io.muzoo.ssc.utils.GameConstants;

import java.io.*;

public class IntroScreen {

    private static final String BANNER_FILE = "/banner.txt";


    public void show(PrintStream out) {
        printBanner(out);
        out.println();
        MenuPrinter.printStartUpCommands(out);
    }

    private void printBanner(PrintStream out) {
        try (InputStream inputStream = getClass().getResourceAsStream(BANNER_FILE);
             BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                if (inputStream == null) {
                    out.println("Error: Banner file not found");
                    return;
                }
                String[] gradient = {
                    GameConstants.LIGHT_PURPLE, GameConstants.PURPLE, GameConstants.DARK_PURPLE,
                    GameConstants.PURPLE, GameConstants.LIGHT_PURPLE, GameConstants.BLACK,
                    GameConstants.DARK_PURPLE, GameConstants.LIGHT_PURPLE
                };

                int lineIndex = 0;
                String line;
                while((line = reader.readLine()) != null) {
                    String color = gradient[lineIndex % gradient.length];
                    out.println(color + line + GameConstants.RESET);
                    lineIndex++;
                }
        } catch (IOException e) {
            out.println("Error reading banner file: " + e.getMessage());
        }

    }

}
