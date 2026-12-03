package com.rontoration.ui;

public class Screen {
    public static void startupDisplay() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.header("MOS EISLEY RONTO & RATION"));
        addLine(strBuilder, TextFormatter.centerLine("\"Forged Under Twin Suns. Flavors of the Galaxy, Cooked Fresh.\""));
        addLine(strBuilder, TextFormatter.divider('='));

        System.out.println(strBuilder);
    }

    public static void homeScreenMenu() {
        StringBuilder strBuilder = new StringBuilder();
        int indentSpace = 10;

        addLine(strBuilder, TextFormatter.header("HOME SCREEN", '-'));
        addLine(strBuilder, TextFormatter.wrapWithIndent("1) View Full Menu", indentSpace));
        addLine(strBuilder, TextFormatter.wrapWithIndent("2) New Order Screen", indentSpace));
        addLine(strBuilder, TextFormatter.wrapWithIndent("3) How To Order Guide", indentSpace));
        addLine(strBuilder, TextFormatter.wrapWithIndent("0) Exit Terminal", indentSpace));
        addLine(strBuilder, TextFormatter.divider());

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

        addLine(strBuilder, TextFormatter.header("HOW TO ORDER"));
        addLine(strBuilder, TextFormatter.wrapWithIndent("1. Entree Categories: Choose from 1) Street Wraps & Handhelds, 2) Roaster Platters & Grills, or 3) Galactic Bowls & Hearth Stews, pick 1 of 4 base styles, and customize with proteins, rare imports/cheeses, fixings, sauces, and accompaniments.", 2));
        addLine(strBuilder, TextFormatter.wrapWithIndent("2. Size Slang: Jawa = Small (S), Smuggler or \"Smug\" = Medium (M), and Hutt = Large (L).", 2));
        addLine(strBuilder, TextFormatter.wrapWithIndent("3. Menu Navigation: From the Home Screen, select 1) View Full Menu anytime to view the menu board again, 2) New Order Screen to start an order, or 0) Exit Terminal to quit.", 2));
        addLine(strBuilder, TextFormatter.divider('='));

        System.out.println(strBuilder);
    }


    private static String buildEntreesSection() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.header("ENTREE CATEGORIES & BASE STYLES"));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.priceHeader("Entree Category", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("1. Street Wraps & Handhelds (Mos Eisley Street Classics)", 8.5, 14.0, 19.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("2. Roaster Platters & Grills (Docking Bay Sit-Down Plates)", 12.5, 19.0, 26.0));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("3. Galactic Bowls & Hearth Stews (Offworld Comfort Classics)", 11.5, 18.0, 24.5));
        addLine(strBuilder, TextFormatter.divider());

        addLine(strBuilder, TextFormatter.wrapWithIndent("1. Street Wraps & Handhelds Bases (Choose 1): Batuuan Pita Wrap, Polystarch Portion Flatbread, Crispy Kajaka Shell, Corellian Spiced Bun", 2));
        addLine(strBuilder, "");
        addLine(strBuilder, TextFormatter.wrapWithIndent("2. Roaster Platters & Grills Bases (Choose 1): Roasted Topato & Chokeroot Mash, Batuuan Herbed Grain, Charred Hearth Flatbread, Seared Hubba Gourd Bed", 2));
        addLine(strBuilder, "");
        addLine(strBuilder, TextFormatter.wrapWithIndent("3. Galactic Bowls & Hearth Stews Bases (Choose 1): Surabat Spiced Noodle Broth, Felucian Herb Grain Bowl, Dagobah Rootleaf Broth, Naboo Golden Lichen Rice", 2));
        addLine(strBuilder, TextFormatter.divider());
        return strBuilder.toString();
    }

    private static String buildPantrySection() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.header("SHARED KITCHEN PANTRY & CUSTOMIZATIONS"));
        addLine(strBuilder, TextFormatter.divider());

        // 1. Roaster Proteins (7 items) + Extra Protein rule
        addLine(strBuilder, TextFormatter.header("ROASTER PROTEINS (MEATS)"));
        addLine(strBuilder, TextFormatter.centerLine("Jawa(S): 2.5 Cr | Smuggler/\"Smug\"(M): 4.5 Cr | Hutt(L): 6.5 Cr"));
        addLine(strBuilder, TextFormatter.centerLine("Extra Protein: +1.5 Cr / +2.5 Cr / +3.5 Cr per additional portion"));

        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Roasted Ronto (Tatooine Local)", "- Braised Bantha (Tatooine Local)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Seared Dewback Flank (Tatooine Local)", "- Fried Endorian Tip-Yip (Endor)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Smoked Kaadu Ribs (Naboo)", "- Smoked Nerf (Galactic Classic)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Roasted Nuna (Naboo)", ""));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, "");

        // 2. Rare Galactic Imports & Cheeses (6 items) + Extra Import / Cheese rule
        addLine(strBuilder, TextFormatter.header("RARE GALACTIC IMPORTS & CHEESES"));
        addLine(strBuilder, TextFormatter.wrapWithIndent("Jawa(S): 2.0 Cr | Smuggler/\"Smug\"(M): 3.5 Cr | Hutt(L): 5.0 Cr | Extra Import/Cheese: +0.8 Cr / +1.6 Cr / +2.4 Cr per additional portion", 2));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Bantha Milk Aged Cheese (Tatooine Local)", "- Falumpaset Cheese (Naboo)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Huttese Spiced Cheese (Nal Hutta)", "- Chandrilan Smoked Cheese (Core Worlds)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Roasted Meiloorun Slices (Rare Outer Rim Fruit)", "- Crispy Puffer-Pig Bits (Smuggled Delicacy)"));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, "");

        // 3. Desert & Garden Fixings (9 items)
        addLine(strBuilder, TextFormatter.header("DESERT & GARDEN FIXINGS"));
        addLine(strBuilder, TextFormatter.wrapWithIndent("Included with all entrees", 2));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Sliced Black Melon (Tatooine Local)", "- B'omarr-Style Pickles (Tatooine Local)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Roasted Hubba Gourd (Tatooine Local)", "- Tangy Chokeroot Slaw"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Roasted Topatoes", "- Balka Greens"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Ferroan Spinach", "- Balo Mushrooms"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Pickled Rootleaf (Dagobah)", ""));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, "");

        // 4. Galactic Sauces & Glazes (6 items)
        addLine(strBuilder, TextFormatter.header("GALACTIC SAUCES & GLAZES"));
        addLine(strBuilder, TextFormatter.wrapWithIndent("Included with all entrees", 2));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Peppercorn Muja Sauce (Ronto Classic)", "- Rakririan Burnout Sauce (Extra Spicy)"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Meiloorun Sweet Glaze (Rare Import)", "- White Suvoli Cream"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Rancor BBQ Sauce", "- Melahnese Curry Sauce"));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, "");

        // 5. Included Accompaniments (3 items)
        addLine(strBuilder, TextFormatter.header("INCLUDED ACCOMPANIMENTS"));
        addLine(strBuilder, TextFormatter.wrapWithIndent("Included with all entrees", 2));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Gurreck Gravy Cup", "- Crait Red-Salt Pickled Slaw"));
        addLine(strBuilder, TextFormatter.twoColumnDivider());
        addLine(strBuilder, TextFormatter.twoColumnRow("- Hearth Flatbread Crisps", ""));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, "");

        // 6. Special Option (MVP)
        addLine(strBuilder, TextFormatter.header("SPECIAL OPTION (MVP)"));
        addLine(strBuilder, TextFormatter.wrapWithIndent("- Podracer-Thruster Seared? (Y/N) - Included", 2));
        addLine(strBuilder, TextFormatter.divider());

        return strBuilder.toString();
    }

    private static String buildDrinksAndSnacksSection() {
        StringBuilder strBuilder = new StringBuilder();

        addLine(strBuilder, TextFormatter.header("OTHER PRODUCTS"));
        addLine(strBuilder, TextFormatter.divider());

        // Cantina Pours (7 drinks)
        addLine(strBuilder, TextFormatter.header("CANTINA POURS (DRINKS)"));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.priceHeader("Drink", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Blue Milk (Tatooine Local)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Green Milk (Ahch-To)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Tatooine Sunset (Melon Tea Lemonade)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Spotchka (Glowing Blue Brew)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Jawa Juice / Ardees (Coruscant Diner Classic)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Meiloorun Nectar (Rare Import)", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Sour Sarlacc", 3.5, 5.0, 6.5));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, "");

        // Street Snacks (5 main sides — 4.5 Cr across all sizes)
        addLine(strBuilder, TextFormatter.header("STREET SNACKS (MAIN SIDES)"));
        addLine(strBuilder, TextFormatter.divider());
        addLine(strBuilder, TextFormatter.priceHeader("Snack", "Jawa(S)", "Smuggler/ \"Smug\"(M)", "Hutt(L)"));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Roasted Gorgs (Tatooine Street Classic)", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Outpost Mix (Sweet & Spicy Kettle Pop)", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Batuu Bits (Crispy Snack Mix)", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Galma Garlic Puffed Cheese Chips", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.priceTableDiver());
        addLine(strBuilder, TextFormatter.priceRow("Nuna Jerky", 4.5, 4.5, 4.5));
        addLine(strBuilder, TextFormatter.divider());

        return strBuilder.toString();
    }


    private static void addLine(StringBuilder strBuilder, String line) {
        strBuilder.append(line).append("\n");
    }
}