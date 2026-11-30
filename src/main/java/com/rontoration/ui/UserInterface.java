package com.rontoration.ui;

import java.util.Scanner;

public class UserInterface {
    private final static Scanner scanner = new Scanner(System.in);

    public static void display() {
        while (true) {
            ConsoleHelper.homeScreenMenu();
            int menuOption = Integer.parseInt(ConsoleHelper.getValidUserInput("Please enter menu option: ", "^[120]$", "Error: Please enter valid menu option 1, 2, or 0 to exit program."));
            switch (menuOption) {
                case 1 -> ConsoleHelper.fullMenu();
                case 2 -> ConsoleHelper.newOrderMenu();
                case 0 -> {
                    return;
                }
            }

        }
    }
}
