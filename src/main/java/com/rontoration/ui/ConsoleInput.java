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
                System.out.println(TextFormatter.formatIndentedParagraph("Error: Input can not be empty.", TextFormatter.COMPACT_MENU_LEFT_MARGIN));
                System.out.println();
                continue;
            }

            if (!userInput.matches(regex)) {
                System.out.println();
                System.out.println(TextFormatter.formatCenteredLine(errorMessage));
                System.out.println();
                continue;
            }

            return userInput;
        }
    }

    public static int getMenuInput(String promptMessage, String regex, String errorMessage) {
        return Integer.parseInt(getValidUserInput(promptMessage, regex, errorMessage));
    }
}
