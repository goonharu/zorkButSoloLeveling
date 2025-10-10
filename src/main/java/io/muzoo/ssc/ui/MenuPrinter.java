package io.muzoo.ssc.ui;

import io.muzoo.ssc.utils.GameConstants;

import java.io.PrintStream;

public final class MenuPrinter {

    private MenuPrinter() {}

    public static void printStartUpCommands(PrintStream out) {
        out.println(GameConstants.LIGHT_PURPLE + GameConstants.CENTER + "              " +GameConstants.WELCOME_MESSAGE + GameConstants.RESET);
        out.println(GameConstants.PURPLE + GameConstants.CENTER  + "These are the commands you can use at the start:" + GameConstants.RESET);
        out.println();

        for (String cmd : GameConstants.STARTUP_COMMANDS) {
            out.println(GameConstants.DARK_PURPLE + GameConstants.CENTER + GameConstants.BULLET + GameConstants.RESET + cmd);
        }

        out.println();
        out.println(GameConstants.LIGHT_PURPLE + GameConstants.CENTER + GameConstants.START_PROMPT+ GameConstants.RESET);
        out.println();
    }
}
