package com.rontoration.ui;

public class UserInterface {
    public void display() {
        Screen.startupDisplay();

        while (true) {
            Screen.homeScreenMenu();

            int menuOption = ConsoleInput.getMenuInput(
                    "Please enter menu option: ",
                    "^[1230]$",
                    "Error: Please enter valid menu option 1, 2, 3 or 0 to exit program."
            );

            System.out.println();
            switch (menuOption) {
                case 1 -> Screen.fullMenu();
                case 2 -> newOrderScreen();
                case 3 -> Screen.howToOrderDisplay();
                case 0 -> {
                    return;
                }// case 0
            }// switch
        }// while
    }// display()

    public void newOrderScreen() {
        while (true) {
            Screen.newOrderMenu();
            int menuOption = ConsoleInput.getMenuInput(
                    "Please enter menu option: ",
                    "^[12340]$",
                    "Error: Please enter valid menu option 1, 2, 3, 4 or 0 to cancel order."
            );

            System.out.println();
            switch (menuOption) {
                case 1 -> System.out.println("case 1");
                case 2 -> System.out.println("case 2");
                case 3 -> System.out.println("case 3");
                case 4 -> System.out.println("case 4");
                case 0 -> {
                    System.out.println("exiting to home terminal");
                    return;
                }// case 0
            }// switch
        }

    }
}// Class
