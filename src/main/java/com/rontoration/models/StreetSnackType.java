package com.rontoration.models;

public enum StreetSnackType {
    ROASTED_GORGS("Roasted Gorgs", "Tatooine Street Classic"),
    OUTPOST_MIX("Outpost Mix", "Sweet & Spicy Kettle Pop"),
    BATUU_BITS("Batuu Bits", "Crispy Snack Mix"),
    GALMA_GARLIC_CHIPS("Galma Garlic Puffed Cheese Chips", ""),
    NUNA_JERKY("Nuna Jerky", "");

    private final String name;
    private final String originNote;

    StreetSnackType(String name, String originNote) {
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

    public static StreetSnackType fromMenuChoice(int menuChoice) {
        StreetSnackType[] snacks = values();
        if (menuChoice < 1 || menuChoice > snacks.length) {
            throw new IllegalArgumentException("Invalid street snack option: " + menuChoice);
        }
        return snacks[menuChoice - 1];
    }
}
