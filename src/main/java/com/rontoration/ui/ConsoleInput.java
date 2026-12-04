package com.rontoration.ui;

import java.util.Scanner;

public class ConsoleInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static String getValidUserInput(String promptMessage, String regex, String errorMessage) {
        while (true) {
            System.out.print(TextFormatter.formatCenteredLine(promptMessage).stripTrailing() + " ");

            String userInput = scanner.nextLine().trim();

            if (userInput.isEmpty()) {
                System.out.println("Error: Input can not be empty.");
                continue;
            }

            if (!userInput.matches(regex)) {
                System.out.println(errorMessage);
                continue;
            }

            return userInput;
        }
    }
}
