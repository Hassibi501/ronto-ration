package com.rontoration.ui;

public class UserInterface {
    public void display() {
        Screen.startupDisplay();

        while (true) {
            Screen.homeScreenMenu();

            int menuOption = Integer.parseInt(ConsoleInput.getValidUserInput(
                    "Please enter menu option: ",
                    "^[1230]$",
                    "Error: Please enter valid menu option 1, 2, 3 or 0 to exit program."
            ));

            System.out.println();
            switch (menuOption) {
                case 1 -> Screen.fullMenu();
                case 2 -> Screen.newOrderMenu();
                case 3 -> Screen.howToOrderDisplay();
                case 0 -> {
                    return;
                }// case 0
            }// switch
        }// while
    }// display()
}// Class
