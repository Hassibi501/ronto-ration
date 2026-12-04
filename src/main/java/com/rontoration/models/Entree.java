package com.rontoration.models;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

public class Entree implements OrderItem {
    private final EntreeCategory category;
    private final String baseStyle;
    private final Size size;
    private final Map<PantryItem, Integer> pantrySelections;
    private final boolean isPodracerThrusterSeared;

    public Entree(EntreeCategory category, String baseStyle, Size size, boolean isPodracerThrusterSeared) {
        this(category, baseStyle, size, Collections.emptyMap(), isPodracerThrusterSeared);
    }

    public Entree(
            EntreeCategory category,
            String baseStyle,
            Size size,
            Map<PantryItem, Integer> pantrySelections,
            boolean isPodracerThrusterSeared
    ) {
        if (category == null) {
            throw new IllegalArgumentException("Entree category cannot be null.");
        }

        if (baseStyle == null || baseStyle.isBlank()) {
            throw new IllegalArgumentException("Base style cannot be null or blank.");
        }

        if (!category.getBaseStyles().contains(baseStyle)) {
            throw new IllegalArgumentException("Base style is not valid for this entree category.");
        }

        if (size == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        Map<PantryItem, Integer> validatedSelections = new LinkedHashMap<>();
        if (pantrySelections != null) {
            for (Map.Entry<PantryItem, Integer> entry : pantrySelections.entrySet()) {
                PantryItem item = entry.getKey();
                Integer count = entry.getValue();

                if (item == null) {
                    throw new IllegalArgumentException("Pantry item cannot be null.");
                }

                if (count == null || count < 1) {
                    throw new IllegalArgumentException("Pantry item portion count must be at least 1.");
                }

                validatedSelections.merge(item, count, Integer::sum);
            }
        }

        this.category = category;
        this.baseStyle = baseStyle;
        this.size = size;
        this.pantrySelections = Collections.unmodifiableMap(validatedSelections);
        this.isPodracerThrusterSeared = isPodracerThrusterSeared;
    }

    public EntreeCategory getCategory() {
        return category;
    }

    public String getBaseStyle() {
        return baseStyle;
    }

    public Size getSize() {
        return size;
    }

    public Map<PantryItem, Integer> getPantrySelections() {
        return pantrySelections;
    }

    public boolean isPodracerThrusterSeared() {
        return isPodracerThrusterSeared;
    }

    public String getPrepLabel() {
        return this.isPodracerThrusterSeared ? "Podracer-Thruster Seared" : "Standard Prep";
    }

    public String getFormattedPantrySummary() {
        if (pantrySelections.isEmpty()) {
            return "None";
        }

        StringJoiner summaryJoiner = new StringJoiner(", ");
        for (Map.Entry<PantryItem, Integer> entry : pantrySelections.entrySet()) {
            summaryJoiner.add(formatPantrySelection(entry.getKey(), entry.getValue()));
        }

        return summaryJoiner.toString();
    }

    public String getFormattedPantrySummary(PantryCategory pantryCategory) {
        if (pantryCategory == null) {
            throw new IllegalArgumentException("Pantry category cannot be null.");
        }

        StringJoiner summaryJoiner = new StringJoiner(", ");
        for (Map.Entry<PantryItem, Integer> entry : pantrySelections.entrySet()) {
            if (entry.getKey().getCategory() == pantryCategory) {
                summaryJoiner.add(formatPantrySelection(entry.getKey(), entry.getValue()));
            }
        }

        return summaryJoiner.length() == 0 ? "None" : summaryJoiner.toString();
    }

    private String formatPantrySelection(PantryItem item, int portionCount) {
        if (portionCount > 1) {
            return item.getName() + " (x" + portionCount + ")";
        }
        return item.getName();
    }

    @Override
    public double getPrice() {
        BigDecimal total = BigDecimal.valueOf(category.getBaseStylePrice(this.size));

        for (Map.Entry<PantryItem, Integer> entry : pantrySelections.entrySet()) {
            PantryItem item = entry.getKey();
            int portionCount = entry.getValue();
            PantryCategory pantryCategory = item.getCategory();

            if (!pantryCategory.isPaid()) {
                continue;
            }

            BigDecimal firstPortionRate = BigDecimal.valueOf(pantryCategory.getFirstPortionPrice(this.size));
            BigDecimal extraPortionRate = BigDecimal.valueOf(pantryCategory.getExtraPortionPrice(this.size));
            BigDecimal extraPortions = BigDecimal.valueOf(portionCount - 1);

            total = total.add(firstPortionRate).add(extraPortionRate.multiply(extraPortions));
        }

        return total.doubleValue();
    }

    @Override
    public String getDescription() {
        String baseDescription = size.getDisplayName() + " " + category.getDisplayName() + " - " + baseStyle;

        if (pantrySelections.isEmpty()) {
            return baseDescription + " (" + getPrepLabel() + ")";
        }

        return baseDescription + " w/ " + getFormattedPantrySummary() + " (" + getPrepLabel() + ")";
    }
}
