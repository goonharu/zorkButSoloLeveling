package io.muzoo.ssc;

import io.muzoo.ssc.ui.MenuPrinter;
import io.muzoo.ssc.utils.GameConstants;

import java.io.PrintStream;

public class IntroScreen {

    private static final String[] BANNER = {
            "               ███████╗ ██████╗ ██╗      ██████╗     ██╗     ███████╗██╗   ██╗███████╗██╗     ██╗███╗   ██╗ ██████╗ ",
        "               ██╔════╝██╔═══██╗██║     ██╔═══██╗    ██║     ██╔════╝██║   ██║██╔════╝██║     ██║████╗  ██║██╔════╝ ",
        "               ███████╗██║   ██║██║     ██║   ██║    ██║     █████╗  ██║   ██║█████╗  ██║     ██║██╔██╗ ██║██║  ███╗",
        "               ╚════██║██║▄▄ ██║██║     ██║   ██║    ██║     ██╔══╝  ██║   ██║██╔══╝  ██║     ██║██║╚██╗██║██║   ██║",
        "               ███████║╚██████╔╝███████╗╚██████╔╝    ███████╗███████╗╚██████╔╝███████╗███████╗██║██║ ╚████║╚██████╔╝",
        "               ╚══════╝ ╚══▀▀═╝ ╚══════╝ ╚═════╝     ╚══════╝╚══════╝ ╚═════╝ ╚══════╝╚══════╝╚═╝╚═╝  ╚═══╝ ╚═════╝ ",
        "",
        "                                                   " + GameConstants.TITLE_GLOW + "  A  R  I  S  E  " + GameConstants.TITLE_GLOW
    };


    public void show(PrintStream out) {
        String[] gradient = {
            GameConstants.LIGHT_PURPLE, GameConstants.PURPLE, GameConstants.DARK_PURPLE,
            GameConstants.PURPLE, GameConstants.LIGHT_PURPLE, GameConstants.BLACK,
            GameConstants.DARK_PURPLE, GameConstants.LIGHT_PURPLE
        };
        out.println();
        for (int i = 0; i < BANNER.length; i++) {
            String color = gradient[i % gradient.length];
            out.println(color + BANNER[i] + GameConstants.RESET);
        }
        out.println();

        MenuPrinter.printStartUpCommands(out);
    }

}
