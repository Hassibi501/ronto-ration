package com.rontoration.ui;

import java.util.Scanner;

public class ConsoleInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static String getValidUserInput(String promptMessage, String regex, String errorMessage) {
        while (true) {
            System.out.print(TextFormatter.formatCenteredLine(promptMessage).stripTrailing() + " ");

            String userInput = scanner.nextLine().trim();

            if (userInput.isEmpty()) {
                System.out.println();
                Screen.displayError("Input cannot be empty.");
                continue;
            }

            if (!userInput.matches(regex)) {
                System.out.println();
                Screen.displayError(errorMessage);
                continue;
            }

            return userInput;
        }
    }

    public static int getMenuInput(String promptMessage, String regex, String errorMessage) {
        return Integer.parseInt(getValidUserInput(promptMessage, regex, errorMessage));
    }

    public static boolean getYesNoInput(String promptMessage, String errorMessage) {
        String validYesNoInput = getValidUserInput(
                promptMessage,
                "(?i)^(y|yes|n|no)$",
                errorMessage
        );

        return validYesNoInput.equalsIgnoreCase("y") || validYesNoInput.equalsIgnoreCase("yes");
    }
}
