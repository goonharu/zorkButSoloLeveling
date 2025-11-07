package io.muzoo.ssc;

import io.muzoo.ssc.menucommands.*;
import io.muzoo.ssc.menucommands.MenuCommand;
import io.muzoo.ssc.menucommands.MenuCommandWords;
import io.muzoo.ssc.parser.Command;
import io.muzoo.ssc.parser.CommandWord;
import io.muzoo.ssc.parser.Parser;
import io.muzoo.ssc.ui.IntroScreen;

public class Game {

    private final Parser parser;
    private final MenuCommandWords commandWords;

    public Game() {
        parser = new Parser();
        commandWords = new MenuCommandWords();
        registerMenuCommands();
    }

    private void registerMenuCommands() {
        commandWords.register(CommandWord.PLAY, new PlayMenuCommand());
        commandWords.register(CommandWord.SAVE, new SaveMenuCommand());
        commandWords.register(CommandWord.LOAD, new LoadMenuCommand());
        commandWords.register(CommandWord.HELP, new HelpMenuCommand());
        commandWords.register(CommandWord.EXIT, new ExitMenuCommand());
    }

    public Parser getParser() {
        return parser;
    }

    public void play() {
        new IntroScreen().show(System.out);
        boolean finished = false;

        while (!finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
    }

    private void printMenu() {
        new IntroScreen().show(System.out);
    }

    private boolean processCommand(Command command) {
        CommandWord commandWord = command.getCommandWord();
        MenuCommand action = commandWords.get(commandWord);

        if (action == null) {
            System.out.println("Invalid option.");
            return false;
        }

        return action.execute(this, command);
    }

}
