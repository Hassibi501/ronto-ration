package com.rontoration.ui;

import com.rontoration.io.ReceiptFileManager;
import com.rontoration.models.CantinaPour;
import com.rontoration.models.CantinaPourFlavor;
import com.rontoration.models.Entree;
import com.rontoration.models.EntreeCategory;
import com.rontoration.models.Order;
import com.rontoration.models.PantryCategory;
import com.rontoration.models.PantryItem;
import com.rontoration.models.Size;
import com.rontoration.models.StreetSnack;
import com.rontoration.models.StreetSnackType;

import java.io.IOException;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
                }
            }
        }
    }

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
                case 2 -> addCantinaPour(activeOrder);
                case 3 -> addStreetSnack(activeOrder);
                case 4 -> {
                    if (handleCheckout(activeOrder)) {
                        return;
                    }
                }
                case 0 -> {
                    Screen.displayCenteredMessage("Order canceled. Returning to the Home Terminal.");
                    return;
                }
            }
        }
    }

    private void buildCustomEntree(Order activeOrder) {
        Screen.entreeBuilderHeader();

        EntreeCategory selectedCategory = promptEntreeCategory();
        String selectedBaseStyle = promptEntreeBaseStyle(selectedCategory);
        Size selectedSize = promptEntreeSize(selectedCategory, selectedBaseStyle);
        Map<PantryItem, Integer> selectedPantryItems = promptEntreePantry(selectedSize);
        boolean isPodracerThrusterSeared = promptPodracerThrusterSeared();

        Entree completedEntree = new Entree(
                selectedCategory,
                selectedBaseStyle,
                selectedSize,
                selectedPantryItems,
                isPodracerThrusterSeared
        );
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

    private Map<PantryItem, Integer> promptEntreePantry(Size selectedSize) {
        Map<PantryItem, Integer> selectedPantryItems = new LinkedHashMap<>();

        for (PantryCategory pantryCategory : PantryCategory.values()) {
            promptPantrySection(pantryCategory, selectedSize, selectedPantryItems);
        }

        return selectedPantryItems;
    }

    private void promptPantrySection(
            PantryCategory pantryCategory,
            Size selectedSize,
            Map<PantryItem, Integer> selectedPantryItems
    ) {
        List<PantryItem> sectionItems = PantryItem.getByCategory(pantryCategory);
        int maxOption = sectionItems.size();
        String optionRegex = "^[0-" + maxOption + "]$";
        String promptMessage = "Add item (1-" + maxOption + ") or 0 when done:";
        String errorMessage = "Please enter a number from 1 to " + maxOption + ", or 0 when done.";

        while (true) {
            Screen.entreePantryMenu(pantryCategory, selectedSize, selectedPantryItems);

            int choice = ConsoleInput.getMenuInput(promptMessage, optionRegex, errorMessage);
            System.out.println();

            if (choice == 0) {
                return;
            }

            PantryItem chosenItem = sectionItems.get(choice - 1);
            selectedPantryItems.merge(chosenItem, 1, Integer::sum);
        }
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

    private void addCantinaPour(Order activeOrder) {
        Screen.cantinaPourHeader();

        Size selectedSize = promptCantinaPourSize();
        CantinaPourFlavor selectedFlavor = promptCantinaPourFlavor(selectedSize);

        CantinaPour completedDrink = new CantinaPour(selectedSize, selectedFlavor);
        activeOrder.addItem(completedDrink);
        Screen.cantinaPourConfirmation(completedDrink);
    }

    private Size promptCantinaPourSize() {
        Screen.cantinaPourSizeMenu();

        String rawSizeInput = ConsoleInput.getValidUserInput(
                "Select size (1-3 or Jawa/Smuggler/Smug/Hutt):",
                "(?i)^(1|2|3|jawa|smuggler|smug|hutt)$",
                "Please enter 1, 2, 3, or Jawa, Smuggler, Smug, or Hutt."
        );

        System.out.println();
        return Size.fromInput(rawSizeInput);
    }

    private CantinaPourFlavor promptCantinaPourFlavor(Size selectedSize) {
        Screen.cantinaPourFlavorMenu(selectedSize);

        int flavorMenuChoice = ConsoleInput.getMenuInput(
                "Select flavor (1-7):",
                "^[1-7]$",
                "Please enter a number from 1 to 7 to choose a flavor."
        );

        System.out.println();
        return CantinaPourFlavor.fromMenuChoice(flavorMenuChoice);
    }

    private void addStreetSnack(Order activeOrder) {
        Screen.streetSnackHeader();

        StreetSnackType selectedSnackType = promptStreetSnack();
        StreetSnack completedSnack = new StreetSnack(selectedSnackType);

        activeOrder.addItem(completedSnack);
        Screen.streetSnackConfirmation(completedSnack);
    }

    private StreetSnackType promptStreetSnack() {
        Screen.streetSnackMenu();

        int snackMenuChoice = ConsoleInput.getMenuInput(
                "Select street snack (1-5):",
                "^[1-5]$",
                "Please enter a number from 1 to 5 to choose a street snack."
        );

        System.out.println();
        return StreetSnackType.fromMenuChoice(snackMenuChoice);
    }

    private boolean handleCheckout(Order activeOrder) {
        if (!activeOrder.canCheckOut()) {
            Screen.displayError("Cannot checkout an empty order. Add at least one entree, drink, or street snack first.");
            return false;
        }

        Screen.checkoutScreen(activeOrder);
        Screen.checkoutMenu();

        int checkoutChoice = ConsoleInput.getMenuInput(
                "Please enter Checkout option (1 or 0):",
                "^[10]$",
                "Please enter 1 to confirm order or 0 to cancel order."
        );

        System.out.println();

        if (checkoutChoice == 0) {
            activeOrder.clear();
            Screen.displayCenteredMessage("Order canceled. Returning to the Home Terminal.");
            return true;
        }

        try {
            Path savedReceiptPath = ReceiptFileManager.saveReceipt(activeOrder);
            activeOrder.clear();
            Screen.displayMessage("Order confirmed! Receipt saved to: " + savedReceiptPath);
            return true;
        } catch (IOException exception) {
            Screen.displayError("Could not save receipt file: " + exception.getMessage());
            return false;
        }
    }
}
