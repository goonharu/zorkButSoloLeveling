package io.muzoo.ssc.utils;


public class GameConstants {

    private GameConstants() {}

    // Color Codes
    public static final String RESET = "\u001B[0m";
    public static final String LIGHT_PURPLE = "\u001B[95m";   // bright lavender
    public static final String PURPLE = "\u001B[35m";         // base purple
    public static final String DARK_PURPLE = "\u001B[38;5;55m"; // deeper violet
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW  = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN    = "\u001B[36m";
    public static final String WHITE   = "\u001B[37m";

    // Tier Colors
    public static final String TIER_COMMON      = "\u001B[37m";  // White / Gray
    public static final String TIER_UNCOMMON    = "\u001B[32m";  // Green
    public static final String TIER_RARE        = "\u001B[34m";  // Blue
    public static final String TIER_SUPER_RARE  = "\u001B[35m";  // Purple (Magenta)
    public static final String TIER_ULTRA_RARE  = "\u001B[36m";  // Cyan / Aqua
    public static final String TIER_LEGENDARY   = "\u001B[33m";  // Gold / Yellow
    public static final String TIER_IMMORTAL    = "\u001B[91m";  // Bright Red (Glowing vibe)


    // Symbols
    public static final String BULLET = " » ";
    public static final String DIVIDER = "------------------------------------------------------------";
    public static final String TITLE_GLOW = "✦";
    public static final String CENTER = "                                   ";

    // Message
    public static final String WELCOME_MESSAGE = "Welcome, Hunter.";
    public static final String START_PROMPT = "Type your command to begin your journey...";

    // Commands
    public static final String[] STARTUP_COMMANDS = {
        "play {map-name}   - Start a new game using the specified map file",
        "load {save-name}  - Load a previously saved game",
        "save {save-name}  - Save the current game state",
        "help              - Show this command list again",
        "exit              - Exit the game"
    };

}
