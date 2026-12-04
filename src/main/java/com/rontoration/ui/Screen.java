package com.rontoration.ui;

import com.rontoration.io.ReceiptFormatter;
import com.rontoration.models.CantinaPour;
import com.rontoration.models.CantinaPourFlavor;
import com.rontoration.models.Entree;
import com.rontoration.models.EntreeCategory;
import com.rontoration.models.Order;
import com.rontoration.models.OrderItem;
import com.rontoration.models.PantryCategory;
import com.rontoration.models.PantryItem;
import com.rontoration.models.Size;
import com.rontoration.models.StreetSnack;
import com.rontoration.models.StreetSnackType;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Screen {
    private static final int USER_MENU_INDENT_COUNT = TextFormatter.COMPACT_MENU_LEFT_MARGIN + 4;
    private static final String COMPACT_BLOCK_CENTERED_DIVIDER = TextFormatter.formatCenteredLine(TextFormatter.formatHorizontalDivider('-', TextFormatter.COMPACT_MENU_WIDTH));
    private static final String MEDIUM_BLOCK_CENTERED_DIVIDER = TextFormatter.formatCenteredLine(TextFormatter.formatHorizontalDivider('-', TextFormatter.MEDIUM_BLOCK_WIDTH));
    private static final int MEDIUM_BLOCK_LEFT_MARGIN = (TextFormatter.MAX_LINE_WIDTH - TextFormatter.MEDIUM_BLOCK_WIDTH) / 2;
    private static final int MEDIUM_MENU_INDENT_COUNT = MEDIUM_BLOCK_LEFT_MARGIN + 4;
    private static final int MEDIUM_MENU_CONTENT_WIDTH = TextFormatter.MEDIUM_BLOCK_WIDTH - 4;

    // =========================================================================
    // Top-Level Screens
    // =========================================================================
    public static void startupDisplay() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader("MOS EISLEY RONTO & RATION"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("\"Forged Under Twin Suns. Flavors of the Galaxy, Cooked Fresh.\""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider('='));

        System.out.println(strBuilder);
    }

    public static void homeScreenMenu() {
        StringBuilder strBuilder = new StringBuilder();

        // Compact interactive menu (45 chars wide)
        addLine(strBuilder, formatCenteredUserMenuBanner("HOME MENU"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("1) View Full Menu", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("2) New Order Screen", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("3) How To Order Guide", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("0) Exit Terminal", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    public static void fullMenu() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, buildEntreesSection());
        addLine(strBuilder, buildPantrySection());
        addLine(strBuilder, buildDrinksAndSnacksSection());

        System.out.println(strBuilder);
    }

    public static void liveTicket(Order order) {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, formatCenteredMediumBanner("CURRENT ORDER TICKET"));

        if (order.isEmpty()) {
            addLine(strBuilder, TextFormatter.formatCenteredLine("Current ticket is empty."));
        } else {
            List<OrderItem> items = order.getItems();

            for (int itemIndex = 0; itemIndex < items.size(); itemIndex++) {
                OrderItem currentItem = items.get(itemIndex);
                String itemNumberedDescription = (itemIndex + 1) + ". " + currentItem.getDescription();
                String formattedItemPrice = String.format("%.1f Cr", currentItem.getPrice());

                addLine(strBuilder, TextFormatter.formatCenteredSplitRow(itemNumberedDescription, formattedItemPrice));

                if (itemIndex < items.size() - 1) {
                    addLine(strBuilder, "");
                }
            }
        }

        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);
        addLine(strBuilder, TextFormatter.formatCenteredSplitRow("Order Total", String.format("%.1f Cr", order.getTotal())));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    public static void newOrderMenu() {
        StringBuilder strBuilder = new StringBuilder();

        // Compact interactive menu (45 chars wide)
        addLine(strBuilder, formatCenteredUserMenuBanner("NEW ORDER MENU"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("1) Build Custom Entrée", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("2) Add Cantina Pour (Drink)", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("3) Add Street Snack (Main Side)", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("4) Checkout", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("0) Cancel Order", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    public static void howToOrderDisplay() {
        StringBuilder strBuilder = new StringBuilder();

        // Hanging indents apply automatically to "1. ", "2. ", "3. " via splitIntoWrappedLines
        addLine(strBuilder, TextFormatter.formatBannerHeader("HOW TO ORDER"));
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("1. Entree Categories: Choose from 1) Street Wraps & Handhelds, 2) Roaster Platters & Grills, or 3) Galactic Bowls & Hearth Stews, pick 1 of 4 base styles, and customize with proteins, rare imports/cheeses, fixings, sauces, and accompaniments."));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("2. Size Slang: Jawa = Small (S), Smuggler or \"Smug\" = Medium (M), and Hutt = Large (L)."));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("3. Menu Navigation: From the Home Screen, select 1) View Full Menu anytime to view the menu board again, 2) New Order Screen to start an order, or 0) Exit Terminal to quit."));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider('='));

        System.out.println(strBuilder);
    }

    // =========================================================================
    // Custom Entree Builder Screens
    // =========================================================================
    public static void displaySectionBanner(String title, String tagline) {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader(title));
        addLine(strBuilder, TextFormatter.formatCenteredLine(tagline));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider('='));

        System.out.println(strBuilder);
    }

    public static void entreeBuilderHeader() {
        displaySectionBanner("CUSTOM ENTREE BUILDER", "\"Crafted Your Way, Fresh Off the Roaster.\"");
    }

    public static void entreeCategoryMenu() {
        StringBuilder strBuilder = new StringBuilder();
        EntreeCategory[] availableCategories = EntreeCategory.values();

        addLine(strBuilder, formatCenteredUserMenuBanner("ENTREE CATEGORY"));

        for (int categoryIndex = 0; categoryIndex < availableCategories.length; categoryIndex++) {
            EntreeCategory currentCategory = availableCategories[categoryIndex];
            String numberedCategoryOption = (categoryIndex + 1) + ") " + currentCategory.getDisplayName();

            addLine(strBuilder, TextFormatter.formatIndentedParagraph(numberedCategoryOption, USER_MENU_INDENT_COUNT));
        }

        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);
        System.out.println(strBuilder);
    }

    public static void entreeBaseStyleMenu(EntreeCategory selectedCategory) {
        if (selectedCategory == null) {
            throw new IllegalArgumentException("Selected entree category cannot be null.");
        }

        StringBuilder strBuilder = new StringBuilder();
        String categoryBannerTitle = selectedCategory.getDisplayName().toUpperCase(Locale.ROOT);

        addLine(strBuilder, formatCenteredUserMenuBanner(categoryBannerTitle));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Choose a Base Style"));
        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);

        List<String> availableBaseStyles = selectedCategory.getBaseStyles();
        for (int baseStyleIndex = 0; baseStyleIndex < availableBaseStyles.size(); baseStyleIndex++) {
            String numberedBaseStyleOption = (baseStyleIndex + 1) + ") " + availableBaseStyles.get(baseStyleIndex);
            addLine(strBuilder, TextFormatter.formatIndentedParagraph(numberedBaseStyleOption, USER_MENU_INDENT_COUNT));
        }

        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);
        System.out.println(strBuilder);
    }

    public static void entreeSizeMenu(EntreeCategory selectedCategory, String selectedBaseStyle) {
        if (selectedCategory == null) {
            throw new IllegalArgumentException("Selected entree category cannot be null.");
        }

        if (selectedBaseStyle == null || selectedBaseStyle.isBlank()) {
            throw new IllegalArgumentException("Selected base style cannot be null or blank.");
        }

        StringBuilder strBuilder = new StringBuilder();
        String baseStyleBannerTitle = selectedBaseStyle.toUpperCase(Locale.ROOT);

        addLine(strBuilder, formatCenteredMediumBanner(baseStyleBannerTitle));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Choose a Size (1-3 or Jawa / Smuggler / Smug / Hutt)"));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        Size[] availableSizes = Size.values();
        for (int sizeIndex = 0; sizeIndex < availableSizes.length; sizeIndex++) {
            Size currentSize = availableSizes[sizeIndex];
            String numberedSizeLabel = (sizeIndex + 1) + ") " + currentSize.getDisplayName();
            String formattedSizePrice = String.format("%.1f Cr", selectedCategory.getBaseStylePrice(currentSize));

            addLine(strBuilder, TextFormatter.formatCenteredSplitRow(numberedSizeLabel, formattedSizePrice));
        }

        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);
        System.out.println(strBuilder);
    }

    public static void entreePantryMenu(
            PantryCategory pantryCategory,
            Size selectedSize,
            Map<PantryItem, Integer> currentSelections
    ) {
        if (pantryCategory == null) {
            throw new IllegalArgumentException("Pantry category cannot be null.");
        }

        if (selectedSize == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        StringBuilder strBuilder = new StringBuilder();
        String sectionBannerTitle = pantryCategory.getDisplayName().toUpperCase(Locale.ROOT);
        String pricingSubtitle;

        if (pantryCategory.isPaid()) {
            pricingSubtitle = String.format(
                    "%s: %.1f Cr | Extra Portion: +%.1f Cr",
                    selectedSize.getDisplayName(),
                    pantryCategory.getFirstPortionPrice(selectedSize),
                    pantryCategory.getExtraPortionPrice(selectedSize)
            );
        } else {
            pricingSubtitle = "Included with all entrees (0.0 Cr)";
        }

        addLine(strBuilder, formatCenteredMediumBanner(sectionBannerTitle));
        addLine(strBuilder, TextFormatter.formatCenteredLine(pricingSubtitle));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        List<PantryItem> sectionItems = PantryItem.getByCategory(pantryCategory);
        for (int itemIndex = 0; itemIndex < sectionItems.size(); itemIndex++) {
            PantryItem currentItem = sectionItems.get(itemIndex);
            StringBuilder optionText = new StringBuilder();
            optionText.append(itemIndex + 1).append(") ").append(currentItem.getMenuLabel());

            if (currentSelections != null && currentSelections.containsKey(currentItem)) {
                optionText.append(" [x").append(currentSelections.get(currentItem)).append("]");
            }

            addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                    optionText.toString(),
                    MEDIUM_MENU_INDENT_COUNT,
                    MEDIUM_MENU_CONTENT_WIDTH
            ));
        }

        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "0) Done / Continue",
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH
        ));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    public static void entreePrepPromptHeader() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, formatCenteredUserMenuBanner("KITCHEN PREP"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Podracer-Thruster Seared (0.0 Cr)"));
        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    public static void entreeConfirmation(Entree completedEntree) {
        if (completedEntree == null) {
            throw new IllegalArgumentException("Completed entree cannot be null.");
        }

        StringBuilder strBuilder = new StringBuilder();
        int detailHangingIndent = 12;

        addLine(strBuilder, formatCenteredMediumBanner("ENTREE ADDED TO ORDER"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Category:   " + completedEntree.getCategory().getDisplayName(),
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Base Style: " + completedEntree.getBaseStyle(),
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Size:       " + completedEntree.getSize().getDisplayName(),
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));

        if (completedEntree.getPantrySelections().isEmpty()) {
            addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                    "Pantry:     None",
                    MEDIUM_MENU_INDENT_COUNT,
                    MEDIUM_MENU_CONTENT_WIDTH,
                    detailHangingIndent
            ));
        } else {
            appendPantryConfirmationLine(strBuilder, "Proteins:   ", completedEntree, PantryCategory.ROASTER_PROTEINS, detailHangingIndent);
            appendPantryConfirmationLine(strBuilder, "Imports:    ", completedEntree, PantryCategory.RARE_IMPORTS, detailHangingIndent);
            appendPantryConfirmationLine(strBuilder, "Fixings:    ", completedEntree, PantryCategory.FIXINGS, detailHangingIndent);
            appendPantryConfirmationLine(strBuilder, "Sauces:     ", completedEntree, PantryCategory.SAUCES, detailHangingIndent);
            appendPantryConfirmationLine(strBuilder, "On Side:    ", completedEntree, PantryCategory.ACCOMPANIMENTS, detailHangingIndent);
        }

        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Prep:       " + completedEntree.getPrepLabel() + " (0.0 Cr)",
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        String formattedSubtotal = String.format("%.1f Cr", completedEntree.getPrice());
        addLine(strBuilder, TextFormatter.formatCenteredSplitRow("Entree Subtotal", formattedSubtotal));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    private static void appendPantryConfirmationLine(
            StringBuilder strBuilder,
            String label,
            Entree completedEntree,
            PantryCategory pantryCategory,
            int hangingIndent
    ) {
        String categorySummary = completedEntree.getFormattedPantrySummary(pantryCategory);
        if (!categorySummary.equals("None")) {
            addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                    label + categorySummary,
                    MEDIUM_MENU_INDENT_COUNT,
                    MEDIUM_MENU_CONTENT_WIDTH,
                    hangingIndent
            ));
        }
    }

    // =========================================================================
    // Cantina Pour (Drink) Screens
    // =========================================================================
    public static void cantinaPourHeader() {
        displaySectionBanner("CANTINA POURS (DRINKS)", "\"Cold Pours from Across the Outer Rim.\"");
    }

    public static void cantinaPourSizeMenu() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, formatCenteredMediumBanner("CANTINA POUR SIZE"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Choose a Size (1-3 or Jawa / Smuggler / Smug / Hutt)"));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        Size[] availableSizes = Size.values();
        for (int sizeIndex = 0; sizeIndex < availableSizes.length; sizeIndex++) {
            Size currentSize = availableSizes[sizeIndex];
            String numberedSizeLabel = (sizeIndex + 1) + ") " + currentSize.getDisplayName();
            String formattedSizePrice = String.format("%.1f Cr", CantinaPour.getPriceForSize(currentSize));

            addLine(strBuilder, TextFormatter.formatCenteredSplitRow(numberedSizeLabel, formattedSizePrice));
        }

        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);
        System.out.println(strBuilder);
    }

    public static void cantinaPourFlavorMenu(Size selectedSize) {
        if (selectedSize == null) {
            throw new IllegalArgumentException("Drink size cannot be null.");
        }

        StringBuilder strBuilder = new StringBuilder();
        String sizeBannerTitle = selectedSize.getDisplayName().toUpperCase(Locale.ROOT);

        addLine(strBuilder, formatCenteredMediumBanner(sizeBannerTitle));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Choose a Cantina Pour Flavor"));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        CantinaPourFlavor[] availableFlavors = CantinaPourFlavor.values();
        for (int flavorIndex = 0; flavorIndex < availableFlavors.length; flavorIndex++) {
            String numberedFlavorOption = (flavorIndex + 1) + ") " + availableFlavors[flavorIndex].getMenuLabel();
            addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                    numberedFlavorOption,
                    MEDIUM_MENU_INDENT_COUNT,
                    MEDIUM_MENU_CONTENT_WIDTH
            ));
        }

        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);
        System.out.println(strBuilder);
    }

    public static void cantinaPourConfirmation(CantinaPour completedDrink) {
        if (completedDrink == null) {
            throw new IllegalArgumentException("Completed drink cannot be null.");
        }

        StringBuilder strBuilder = new StringBuilder();
        int detailHangingIndent = 8;

        addLine(strBuilder, formatCenteredMediumBanner("DRINK ADDED TO ORDER"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Flavor: " + completedDrink.getFlavor().getMenuLabel(),
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Size:   " + completedDrink.getSize().getDisplayName(),
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        String formattedSubtotal = String.format("%.1f Cr", completedDrink.getPrice());
        addLine(strBuilder, TextFormatter.formatCenteredSplitRow("Drink Subtotal", formattedSubtotal));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    // =========================================================================
    // Street Snack (Main Side) Screens
    // =========================================================================
    public static void streetSnackHeader() {
        displaySectionBanner("STREET SNACKS (MAIN SIDES)", "\"Crisp, Spiced Bites Straight from the Bazaar.\"");
    }

    public static void streetSnackMenu() {
        StringBuilder strBuilder = new StringBuilder();
        String formattedFlatPrice = String.format("%.1f Cr", StreetSnack.FLAT_PRICE);

        addLine(strBuilder, formatCenteredMediumBanner("STREET SNACKS"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("All Street Snacks - " + formattedFlatPrice + " Flat"));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        StreetSnackType[] availableSnacks = StreetSnackType.values();
        for (int snackIndex = 0; snackIndex < availableSnacks.length; snackIndex++) {
            StreetSnackType currentSnack = availableSnacks[snackIndex];
            String numberedSnackLabel = (snackIndex + 1) + ") " + currentSnack.getMenuLabel();

            addLine(strBuilder, TextFormatter.formatCenteredSplitRow(numberedSnackLabel, formattedFlatPrice));
        }

        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);
        System.out.println(strBuilder);
    }

    public static void streetSnackConfirmation(StreetSnack completedSnack) {
        if (completedSnack == null) {
            throw new IllegalArgumentException("Completed street snack cannot be null.");
        }

        StringBuilder strBuilder = new StringBuilder();
        int detailHangingIndent = 7;

        addLine(strBuilder, formatCenteredMediumBanner("SNACK ADDED TO ORDER"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph(
                "Snack: " + completedSnack.getSnackType().getMenuLabel(),
                MEDIUM_MENU_INDENT_COUNT,
                MEDIUM_MENU_CONTENT_WIDTH,
                detailHangingIndent
        ));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        String formattedSubtotal = String.format("%.1f Cr", completedSnack.getPrice());
        addLine(strBuilder, TextFormatter.formatCenteredSplitRow("Snack Subtotal", formattedSubtotal));
        addLine(strBuilder, MEDIUM_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    // =========================================================================
    // Checkout Screens
    // =========================================================================
    public static void checkoutScreen(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        displaySectionBanner("CHECKOUT SUMMARY", "\"Review Your Order Before Finalizing.\"");

        StringBuilder strBuilder = new StringBuilder();
        addLine(strBuilder, formatCenteredMediumBanner("ORDER SUMMARY"));
        strBuilder.append(ReceiptFormatter.buildItemizedBreakdown(order));

        System.out.println(strBuilder);
    }

    public static void checkoutMenu() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, formatCenteredUserMenuBanner("CHECKOUT OPTIONS"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("1) Confirm Order", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("0) Cancel Order", USER_MENU_INDENT_COUNT));
        addLine(strBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);

        System.out.println(strBuilder);
    }

    // =========================================================================
    // User Messages & Alerts
    // =========================================================================
    public static void displayError(String errorMessage) {
        displayLabeledMessage("Error", errorMessage);
    }

    public static void displayError(Exception exception) {
        if (exception == null) {
            displayError("An unexpected error occurred.");
            return;
        }

        String exceptionMessage = exception.getMessage();

        if (exceptionMessage == null || exceptionMessage.isBlank()) {
            displayError("An unexpected error occurred.");
        } else {
            displayError(exceptionMessage);
        }
    }

    public static void displayLabeledMessage(String label, String message) {
        String formattedLabelMessage = TextFormatter.formatCompactLabeledBlock(label, message);
        printCompactDividerBlock(formattedLabelMessage);
    }

    public static void displayMessage(String message) {
        String formattedMessage = TextFormatter.formatCompactBlock(message);
        printCompactDividerBlock(formattedMessage);
    }

    public static void displayCenteredMessage(String message) {
        String formattedMessage = TextFormatter.formatCompactCenteredBlock(message);
        printCompactDividerBlock(formattedMessage);
    }


    // =========================================================================
    // Menu Board Sections
    // =========================================================================
    private static String buildEntreesSection() {
        StringBuilder strBuilder = new StringBuilder();

        // Tier 1 Major Section Banner
        addLine(strBuilder, TextFormatter.formatBannerHeader("ENTREE CATEGORIES & BASE STYLES"));
        addLine(strBuilder, "");

        // 4-Column Entree Price Table
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableHeader("Entree Category", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("1. Street Wraps & Handhelds (Mos Eisley Street Classics)", 8.5, 14.0, 19.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("2. Roaster Platters & Grills (Docking Bay Sit-Down Plates)", 12.5, 19.0, 26.0));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("3. Galactic Bowls & Hearth Stews (Offworld Comfort Classics)", 11.5, 18.0, 24.5));

        // Attached Footnote Box (12 Entree Base Styles)
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("1. Street Wraps & Handhelds Bases (Choose 1): Batuuan Pita Wrap, Polystarch Portion Flatbread, Crispy Kajaka Shell, Corellian Spiced Bun"));
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText(""));
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("2. Roaster Platters & Grills Bases (Choose 1): Roasted Topato & Chokeroot Mash, Batuuan Herbed Grain, Charred Hearth Flatbread, Seared Hubba Gourd Bed"));
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText(""));
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("3. Galactic Bowls & Hearth Stews Bases (Choose 1): Surabat Spiced Noodle Broth, Felucian Herb Grain Bowl, Dagobah Rootleaf Broth, Naboo Golden Lichen Rice"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        return strBuilder.toString();
    }

    private static String buildPantrySection() {
        StringBuilder strBuilder = new StringBuilder();

        // Tier 1 Major Section Banner
        addLine(strBuilder, TextFormatter.formatBannerHeader("SHARED KITCHEN PANTRY & CUSTOMIZATIONS"));
        addLine(strBuilder, "");

        // 1. Roaster Proteins (7 items) — Tier 2 Box Header + Separate Centered Pricing Lines
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("ROASTER PROTEINS (MEATS)"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Jawa(S): 2.5 Cr | Smuggler/\"Smug\"(M): 4.5 Cr | Hutt(L): 6.5 Cr"));
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Extra Protein: +1.5 Cr / +2.5 Cr / +3.5 Cr per additional portion"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Ronto (Tatooine Local)", "- Braised Bantha (Tatooine Local)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Seared Dewback Flank (Tatooine Local)", "- Fried Endorian Tip-Yip (Endor)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Smoked Kaadu Ribs (Naboo)", "- Smoked Nerf (Galactic Classic)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Nuna (Naboo)", ""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 2. Rare Galactic Imports & Cheeses (6 items) — Tier 2 Box Header + Split Pricing Lines
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("RARE GALACTIC IMPORTS & CHEESES"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Jawa(S): 2.0 Cr | Smuggler/\"Smug\"(M): 3.5 Cr | Hutt(L): 5.0 Cr"));
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Extra Import/Cheese: +0.8 Cr / +1.6 Cr / +2.4 Cr per additional portion"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Bantha Milk Aged Cheese (Tatooine Local)", "- Falumpaset Cheese (Naboo)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Huttese Spiced Cheese (Nal Hutta)", "- Chandrilan Smoked Cheese (Core Worlds)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Meiloorun Slices (Rare Outer Rim Fruit)", "- Crispy Puffer-Pig Bits (Smuggled Delicacy)"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 3. Desert & Garden Fixings (9 items) — Tier 2 Box Header
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("DESERT & GARDEN FIXINGS"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Included with all entrees"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Sliced Black Melon (Tatooine Local)", "- B'omarr-Style Pickles (Tatooine Local)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Hubba Gourd (Tatooine Local)", "- Tangy Chokeroot Slaw"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Topatoes", "- Balka Greens"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Ferroan Spinach", "- Balo Mushrooms"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Pickled Rootleaf (Dagobah)", ""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 4. Galactic Sauces & Glazes (6 items) — Tier 2 Box Header
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("GALACTIC SAUCES & GLAZES"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Included with all entrees"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Peppercorn Muja Sauce (Ronto Classic)", "- Rakririan Burnout Sauce (Extra Spicy)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Meiloorun Sweet Glaze (Rare Import)", "- White Suvoli Cream"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Rancor BBQ Sauce", "- Melahnese Curry Sauce"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 5. Included Accompaniments (3 items) — Tier 2 Box Header
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("INCLUDED ACCOMPANIMENTS"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("Included with all entrees"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Gurreck Gravy Cup", "- Crait Red-Salt Pickled Slaw"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Hearth Flatbread Crisps", ""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 6. Special Option (MVP) — Framed Note Box
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("SPECIAL OPTION (MVP)"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatBoxedWrappedText("- Podracer-Thruster Seared? (Y/N) - Included"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        return strBuilder.toString();
    }

    private static String buildDrinksAndSnacksSection() {
        StringBuilder strBuilder = new StringBuilder();

        // Tier 1 Major Section Banner
        addLine(strBuilder, TextFormatter.formatBannerHeader("OTHER PRODUCTS"));
        addLine(strBuilder, "");

        // Cantina Pours (7 drinks) — Tier 2 Box Header attached above 4-Column Price Table
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("CANTINA POURS (DRINKS)"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableHeader("Drink", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Blue Milk (Tatooine Local)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Green Milk (Ahch-To)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Tatooine Sunset (Melon Tea Lemonade)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Spotchka (Glowing Blue Brew)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Jawa Juice / Ardees (Coruscant Diner Classic)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Meiloorun Nectar (Rare Import)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Sour Sarlacc", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // Street Snacks (5 main sides — 4.5 Cr across all sizes) — Tier 2 Box Header
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatBoxedCenteredLine("STREET SNACKS (MAIN SIDES)"));
        addLine(strBuilder, TextFormatter.formatBoxedDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableHeader("Snack", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Roasted Gorgs (Tatooine Street Classic)", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Outpost Mix (Sweet & Spicy Kettle Pop)", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Batuu Bits (Crispy Snack Mix)", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Galma Garlic Puffed Cheese Chips", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("Nuna Jerky", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        return strBuilder.toString();
    }

    // =========================================================================
    // Internal Helpers
    // =========================================================================
    private static String formatCenteredUserMenuBanner(String userMenuTitle) {
        return TextFormatter.formatCenteredLine(TextFormatter.formatBannerHeader(userMenuTitle, '-', TextFormatter.COMPACT_MENU_WIDTH));
    }

    private static String formatCenteredMediumBanner(String bannerTitle) {
        return TextFormatter.formatCenteredLine(TextFormatter.formatBannerHeader(bannerTitle, '-', TextFormatter.MEDIUM_BLOCK_WIDTH));
    }

    private static void printCompactDividerBlock(String formattedBody) {
        StringBuilder stringBuilder = new StringBuilder();

        addLine(stringBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);
        addLine(stringBuilder, formattedBody);
        addLine(stringBuilder, COMPACT_BLOCK_CENTERED_DIVIDER);

        System.out.println(stringBuilder);
    }

    private static void addLine(StringBuilder strBuilder, String line) {
        strBuilder.append(line).append("\n");
    }
}