package com.rontoration.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public enum PantryItem {
    ROASTED_RONTO("Roasted Ronto", "Tatooine Local", PantryCategory.ROASTER_PROTEINS),
    BRAISED_BANTHA("Braised Bantha", "Tatooine Local", PantryCategory.ROASTER_PROTEINS),
    SEARED_DEWBACK_FLANK("Seared Dewback Flank", "Tatooine Local", PantryCategory.ROASTER_PROTEINS),
    FRIED_ENDORIAN_TIP_YIP("Fried Endorian Tip-Yip", "Endor", PantryCategory.ROASTER_PROTEINS),
    SMOKED_KAADU_RIBS("Smoked Kaadu Ribs", "Naboo", PantryCategory.ROASTER_PROTEINS),
    SMOKED_NERF("Smoked Nerf", "Galactic Classic", PantryCategory.ROASTER_PROTEINS),
    ROASTED_NUNA("Roasted Nuna", "Naboo", PantryCategory.ROASTER_PROTEINS),

    BANTHA_MILK_AGED_CHEESE("Bantha Milk Aged Cheese", "Tatooine Local", PantryCategory.RARE_IMPORTS),
    FALUMPASET_CHEESE("Falumpaset Cheese", "Naboo", PantryCategory.RARE_IMPORTS),
    HUTTESE_SPICED_CHEESE("Huttese Spiced Cheese", "Nal Hutta", PantryCategory.RARE_IMPORTS),
    CHANDRILAN_SMOKED_CHEESE("Chandrilan Smoked Cheese", "Core Worlds", PantryCategory.RARE_IMPORTS),
    ROASTED_MEILOORUN_SLICES("Roasted Meiloorun Slices", "Rare Outer Rim Fruit", PantryCategory.RARE_IMPORTS),
    CRISPY_PUFFER_PIG_BITS("Crispy Puffer-Pig Bits", "Smuggled Delicacy", PantryCategory.RARE_IMPORTS),

    SLICED_BLACK_MELON("Sliced Black Melon", "Tatooine Local", PantryCategory.FIXINGS),
    BOMARR_STYLE_PICKLES("B'omarr-Style Pickles", "Tatooine Local", PantryCategory.FIXINGS),
    ROASTED_HUBBA_GOURD("Roasted Hubba Gourd", "Tatooine Local", PantryCategory.FIXINGS),
    TANGY_CHOKEROOT_SLAW("Tangy Chokeroot Slaw", "", PantryCategory.FIXINGS),
    ROASTED_TOPATOES("Roasted Topatoes", "", PantryCategory.FIXINGS),
    BALKA_GREENS("Balka Greens", "", PantryCategory.FIXINGS),
    FERROAN_SPINACH("Ferroan Spinach", "", PantryCategory.FIXINGS),
    BALO_MUSHROOMS("Balo Mushrooms", "", PantryCategory.FIXINGS),
    PICKLED_ROOTLEAF("Pickled Rootleaf", "Dagobah", PantryCategory.FIXINGS),

    PEPPERCORN_MUJA_SAUCE("Peppercorn Muja Sauce", "Ronto Classic", PantryCategory.SAUCES),
    RAKRIRIAN_BURNOUT_SAUCE("Rakririan Burnout Sauce", "Extra Spicy", PantryCategory.SAUCES),
    MEILOORUN_SWEET_GLAZE("Meiloorun Sweet Glaze", "Rare Import", PantryCategory.SAUCES),
    WHITE_SUVOLI_CREAM("White Suvoli Cream", "", PantryCategory.SAUCES),
    RANCOR_BBQ_SAUCE("Rancor BBQ Sauce", "", PantryCategory.SAUCES),
    MELAHNESE_CURRY_SAUCE("Melahnese Curry Sauce", "", PantryCategory.SAUCES),

    GURRECK_GRAVY_CUP("Gurreck Gravy Cup", "", PantryCategory.ACCOMPANIMENTS),
    CRAIT_RED_SALT_PICKLED_SLAW("Crait Red-Salt Pickled Slaw", "", PantryCategory.ACCOMPANIMENTS),
    HEARTH_FLATBREAD_CRISPS("Hearth Flatbread Crisps", "", PantryCategory.ACCOMPANIMENTS);

    private final String name;
    private final String originNote;
    private final PantryCategory category;

    PantryItem(String name, String originNote, PantryCategory category) {
        this.name = name;
        this.originNote = originNote;
        this.category = category;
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

    public PantryCategory getCategory() {
        return category;
    }

    public static List<PantryItem> getByCategory(PantryCategory category) {
        if (category == null) {
            throw new IllegalArgumentException("Pantry category cannot be null.");
        }

        List<PantryItem> matchingItems = new ArrayList<>();
        for (PantryItem item : values()) {
            if (item.category == category) {
                matchingItems.add(item);
            }
        }

        return Collections.unmodifiableList(matchingItems);
    }
}
