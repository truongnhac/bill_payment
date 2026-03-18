package app;

import command.CommandProcessor;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CommandProcessor processor = new CommandProcessor();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String input = scanner.nextLine();

            if (input.equals("EXIT")) {
                break;
            }

            String[] commandArgs = input.trim().split("\\s+");
            processor.process(commandArgs);
        }

        scanner.close();
    }
}