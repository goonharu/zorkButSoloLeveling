package io.muzoo.ssc.parser;

import java.util.Scanner;

public class Parser {

    private Scanner reader;
    private CommandWords commands;

    public Parser() {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    public Command getCommand() {
        String inputLine;

        String word1 = null;
        String word2 = null;

        System.out.println("> ");
        inputLine = reader.nextLine();

        Scanner tokenizer = new Scanner(inputLine);
        if (tokenizer.hasNext()) {
            word1 = tokenizer.next();
            if (tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        CommandWord commandWord = commands.getCommandWord(word1);
        return new Command(commandWord, word2);
    }

    public void showCommands() {
        commands.showAll(System.out);
    }
}
