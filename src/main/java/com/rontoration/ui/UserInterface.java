package com.rontoration.ui;

public class UserInterface {
    public static void display() {
        Screen.startupDisplay();

        while (true) {
            Screen.homeScreenMenu();
            int menuOption = Integer.parseInt(ConsoleInput.getValidUserInput("Please enter menu option: ", "^[120]$", "Error: Please enter valid menu option 1, 2, or 0 to exit program."));
            switch (menuOption) {
                case 1 -> Screen.fullMenu();
                case 2 -> Screen.newOrderMenu();
                case 0 -> {
                    return;
                }
            }

        }
    }
}
