package com.rontoration.ui;

public class Screen {
    public static void startupDisplay() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader("MOS EISLEY RONTO & RATION"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("\"Forged Under Twin Suns. Flavors of the Galaxy, Cooked Fresh.\""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider('='));

        System.out.println(strBuilder);
    }

    public static void homeScreenMenu() {
        StringBuilder strBuilder = new StringBuilder();
        int indentSpace = 10;

        addLine(strBuilder, TextFormatter.formatBannerHeader("HOME SCREEN", '-'));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("1) View Full Menu", indentSpace));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("2) New Order Screen", indentSpace));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("3) How To Order Guide", indentSpace));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("0) Exit Terminal", indentSpace));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        System.out.println(strBuilder);
    }

    public static void fullMenu() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, buildEntreesSection());
        addLine(strBuilder, buildPantrySection());
        addLine(strBuilder, buildDrinksAndSnacksSection());


        System.out.println(strBuilder);
    }


    public static void newOrderMenu() {
        System.out.println("WIP");
    }

    public static void howToOrderDisplay() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader("HOW TO ORDER"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("1. Entree Categories: Choose from 1) Street Wraps & Handhelds, 2) Roaster Platters & Grills, or 3) Galactic Bowls & Hearth Stews, pick 1 of 4 base styles, and customize with proteins, rare imports/cheeses, fixings, sauces, and accompaniments.", 2));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("2. Size Slang: Jawa = Small (S), Smuggler or \"Smug\" = Medium (M), and Hutt = Large (L).", 2));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("3. Menu Navigation: From the Home Screen, select 1) View Full Menu anytime to view the menu board again, 2) New Order Screen to start an order, or 0) Exit Terminal to quit.", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider('='));

        System.out.println(strBuilder);
    }


    private static String buildEntreesSection() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader("ENTREE CATEGORIES & BASE STYLES"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableHeader("Entree Category", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("1. Street Wraps & Handhelds (Mos Eisley Street Classics)", 8.5, 14.0, 19.5));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("2. Roaster Platters & Grills (Docking Bay Sit-Down Plates)", 12.5, 19.0, 26.0));
        addLine(strBuilder, TextFormatter.formatPriceTableDivider());
        addLine(strBuilder, TextFormatter.formatPriceTableRow("3. Galactic Bowls & Hearth Stews (Offworld Comfort Classics)", 11.5, 18.0, 24.5));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        addLine(strBuilder, TextFormatter.formatIndentedParagraph("1. Street Wraps & Handhelds Bases (Choose 1): Batuuan Pita Wrap, Polystarch Portion Flatbread, Crispy Kajaka Shell, Corellian Spiced Bun", 2));
        addLine(strBuilder, "");
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("2. Roaster Platters & Grills Bases (Choose 1): Roasted Topato & Chokeroot Mash, Batuuan Herbed Grain, Charred Hearth Flatbread, Seared Hubba Gourd Bed", 2));
        addLine(strBuilder, "");
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("3. Galactic Bowls & Hearth Stews Bases (Choose 1): Surabat Spiced Noodle Broth, Felucian Herb Grain Bowl, Dagobah Rootleaf Broth, Naboo Golden Lichen Rice", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        return strBuilder.toString();
    }

    private static String buildPantrySection() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader("SHARED KITCHEN PANTRY & CUSTOMIZATIONS"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        // 1. Roaster Proteins (7 items) + Extra Protein rule
        addLine(strBuilder, TextFormatter.formatBannerHeader("ROASTER PROTEINS (MEATS)"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Jawa(S): 2.5 Cr | Smuggler/\"Smug\"(M): 4.5 Cr | Hutt(L): 6.5 Cr"));
        addLine(strBuilder, TextFormatter.formatCenteredLine("Extra Protein: +1.5 Cr / +2.5 Cr / +3.5 Cr per additional portion"));

        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Ronto (Tatooine Local)", "- Braised Bantha (Tatooine Local)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Seared Dewback Flank (Tatooine Local)", "- Fried Endorian Tip-Yip (Endor)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Smoked Kaadu Ribs (Naboo)", "- Smoked Nerf (Galactic Classic)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Nuna (Naboo)", ""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 2. Rare Galactic Imports & Cheeses (6 items) + Extra Import / Cheese rule
        addLine(strBuilder, TextFormatter.formatBannerHeader("RARE GALACTIC IMPORTS & CHEESES"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("Jawa(S): 2.0 Cr | Smuggler/\"Smug\"(M): 3.5 Cr | Hutt(L): 5.0 Cr | Extra Import/Cheese: +0.8 Cr / +1.6 Cr / +2.4 Cr per additional portion", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Bantha Milk Aged Cheese (Tatooine Local)", "- Falumpaset Cheese (Naboo)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Huttese Spiced Cheese (Nal Hutta)", "- Chandrilan Smoked Cheese (Core Worlds)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Roasted Meiloorun Slices (Rare Outer Rim Fruit)", "- Crispy Puffer-Pig Bits (Smuggled Delicacy)"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 3. Desert & Garden Fixings (9 items)
        addLine(strBuilder, TextFormatter.formatBannerHeader("DESERT & GARDEN FIXINGS"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("Included with all entrees", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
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

        // 4. Galactic Sauces & Glazes (6 items)
        addLine(strBuilder, TextFormatter.formatBannerHeader("GALACTIC SAUCES & GLAZES"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("Included with all entrees", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Peppercorn Muja Sauce (Ronto Classic)", "- Rakririan Burnout Sauce (Extra Spicy)"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Meiloorun Sweet Glaze (Rare Import)", "- White Suvoli Cream"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Rancor BBQ Sauce", "- Melahnese Curry Sauce"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 5. Included Accompaniments (3 items)
        addLine(strBuilder, TextFormatter.formatBannerHeader("INCLUDED ACCOMPANIMENTS"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("Included with all entrees", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Gurreck Gravy Cup", "- Crait Red-Salt Pickled Slaw"));
        addLine(strBuilder, TextFormatter.formatTwoColumnDivider());
        addLine(strBuilder, TextFormatter.formatTwoColumnRow("- Hearth Flatbread Crisps", ""));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
        addLine(strBuilder, "");

        // 6. Special Option (MVP)
        addLine(strBuilder, TextFormatter.formatBannerHeader("SPECIAL OPTION (MVP)"));
        addLine(strBuilder, TextFormatter.formatIndentedParagraph("- Podracer-Thruster Seared? (Y/N) - Included", 2));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        return strBuilder.toString();
    }

    private static String buildDrinksAndSnacksSection() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.formatBannerHeader("OTHER PRODUCTS"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());

        // Cantina Pours (7 drinks)
        addLine(strBuilder, TextFormatter.formatBannerHeader("CANTINA POURS (DRINKS)"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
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

        // Street Snacks (5 main sides — 4.5 Cr across all sizes)
        addLine(strBuilder, TextFormatter.formatBannerHeader("STREET SNACKS (MAIN SIDES)"));
        addLine(strBuilder, TextFormatter.formatHorizontalDivider());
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


    private static void addLine(StringBuilder strBuilder, String line) {
        strBuilder.append(line).append("\n");
    }
}