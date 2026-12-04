package com.rontoration.ui;

import com.rontoration.models.Order;

public class UserInterface {
    public void display() {
        Screen.startupDisplay();

        while (true) {
            Screen.homeScreenMenu();

            int menuOption = ConsoleInput.getMenuInput(
                    "Please enter menu option: ",
                    "^[1230]$",
                    "Please enter valid menu option 1, 2, 3 or 0 to exit program."
            );

            System.out.println();
            switch (menuOption) {
                case 1 -> Screen.fullMenu();
                case 2 -> newOrderScreen();
                case 3 -> Screen.howToOrderDisplay();
                case 0 -> {
                    Screen.displayCenteredMessage("Thank you for visiting our restaurant!");
                    return;
                }// case 0
            }// switch
        }// while
    }// display()

    private void newOrderScreen() {
        Order activeOrder = new Order();

        while (true) {
            Screen.liveTicket(activeOrder);
            Screen.newOrderMenu();
            
            int menuOption = ConsoleInput.getMenuInput(
                    "Please enter New Order Menu option: ",
                    "^[12340]$",
                    "Please enter valid menu option 1, 2, 3, 4 or 0 to cancel order."
            );

            System.out.println();

            switch (menuOption) {
                case 1 -> Screen.displayMessage("Custom entree builder is coming soon!");
                case 2 -> Screen.displayMessage("Cantina Pour (Drink) menu is coming soon.");
                case 3 -> Screen.displayMessage("Street Snack (Main Side) menu is coming soon.");
                case 4 -> handleCheckout(activeOrder);
                case 0 -> {
                    Screen.displayCenteredMessage("Order canceled. Returning to the Home Terminal.");
                    return;
                }// case 0
            }// switch
        }
    }

    private void handleCheckout(Order activeOrder) {
        if (!activeOrder.canCheckOut()) {
            Screen.displayError("Cannot checkout an empty order. Add at least one entree, drink, or street snack first.");
            return;
        }

        Screen.displayMessage("Proceeding to Checkout...");
    }

}// Class
