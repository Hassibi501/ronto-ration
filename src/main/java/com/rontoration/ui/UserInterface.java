package com.rontoration.ui;

import com.rontoration.models.Entree;
import com.rontoration.models.EntreeCategory;
import com.rontoration.models.Order;
import com.rontoration.models.Size;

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
                case 1 -> buildCustomEntree(activeOrder);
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

    private void buildCustomEntree(Order activeOrder) {
        Screen.entreeBuilderHeader();

        EntreeCategory selectedCategory = promptEntreeCategory();
        String selectedBaseStyle = promptEntreeBaseStyle(selectedCategory);
        Size selectedSize = promptEntreeSize(selectedCategory, selectedBaseStyle);
        boolean isPodracerThrusterSeared = promptPodracerThrusterSeared();

        Entree completedEntree = new Entree(selectedCategory, selectedBaseStyle, selectedSize, isPodracerThrusterSeared);
        activeOrder.addItem(completedEntree);
        Screen.entreeConfirmation(completedEntree);
    }

    private EntreeCategory promptEntreeCategory() {
        Screen.entreeCategoryMenu();

        int categoryMenuChoice = ConsoleInput.getMenuInput(
                "Select entree category (1-3):",
                "^[123]$",
                "Please enter 1, 2, or 3 to choose an entree category."
        );

        System.out.println();

        return EntreeCategory.fromMenuChoice(categoryMenuChoice);
    }

    private String promptEntreeBaseStyle(EntreeCategory selectedCategory) {
        Screen.entreeBaseStyleMenu(selectedCategory);

        int baseStyleMenuChoice = ConsoleInput.getMenuInput(
                "Select base style (1-4):",
                "^[1234]$",
                "Please enter 1, 2, 3, or 4 to choose a base style."
        );

        System.out.println();

        return selectedCategory.getBaseStyle(baseStyleMenuChoice);
    }


    private Size promptEntreeSize(EntreeCategory selectedCategory, String selectedBaseStyle) {
        Screen.entreeSizeMenu(selectedCategory, selectedBaseStyle);

        String rawSizeInput = ConsoleInput.getValidUserInput(
                "Select size (1-3 or Jawa/Smuggler/Smug/Hutt):",
                "(?i)^(1|2|3|jawa|smuggler|smug|hutt)$",
                "Please enter 1, 2, 3, or Jawa, Smuggler, Smug, or Hutt."
        );

        System.out.println();

        return Size.fromInput(rawSizeInput);
    }

    private boolean promptPodracerThrusterSeared() {
        Screen.entreePrepPromptHeader();

        boolean isPodracerThrusterSeared = ConsoleInput.getYesNoInput(
                "Podracer-Thruster Seared? (Y/N — Included):",
                "Please enter Y/Yes or N/No."
        );

        System.out.println();

        return isPodracerThrusterSeared;
    }

    private void handleCheckout(Order activeOrder) {
        if (!activeOrder.canCheckOut()) {
            Screen.displayError("Cannot checkout an empty order. Add at least one entree, drink, or street snack first.");
            return;
        }

        Screen.displayMessage("Proceeding to Checkout...");
    }

}// Class
