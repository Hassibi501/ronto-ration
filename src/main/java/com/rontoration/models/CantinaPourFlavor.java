package com.rontoration.models;

public enum CantinaPourFlavor {
    BLUE_MILK("Blue Milk", "Tatooine Local"),
    GREEN_MILK("Green Milk", "Ahch-To"),
    TATOOINE_SUNSET("Tatooine Sunset", "Melon Tea Lemonade"),
    SPOTCHKA("Spotchka", "Glowing Blue Brew"),
    JAWA_JUICE("Jawa Juice / Ardees", "Coruscant Diner Classic"),
    MEILOORUN_NECTAR("Meiloorun Nectar", "Rare Import"),
    SOUR_SARLACC("Sour Sarlacc", "");

    private final String name;
    private final String originNote;

    CantinaPourFlavor(String name, String originNote) {
        this.name = name;
        this.originNote = originNote;
    }

    public String getName() {
        return name;
    }

    public String getMenuLabel() {
        if (originNote.isEmpty()) {
            return name;
        }
        return name + " (" + originNote + ")";
    }

    public static CantinaPourFlavor fromMenuChoice(int menuChoice) {
        CantinaPourFlavor[] flavors = values();
        if (menuChoice < 1 || menuChoice > flavors.length) {
            throw new IllegalArgumentException("Invalid cantina pour option: " + menuChoice);
        }
        return flavors[menuChoice - 1];
    }
}
