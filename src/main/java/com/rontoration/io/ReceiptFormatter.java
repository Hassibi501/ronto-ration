package com.rontoration.io;

import com.rontoration.models.CantinaPour;
import com.rontoration.models.Entree;
import com.rontoration.models.Order;
import com.rontoration.models.OrderItem;
import com.rontoration.models.PantryCategory;
import com.rontoration.models.StreetSnack;
import com.rontoration.ui.TextFormatter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReceiptFormatter {
    private static final int MEDIUM_BLOCK_LEFT_MARGIN =
            (TextFormatter.MAX_LINE_WIDTH - TextFormatter.MEDIUM_BLOCK_WIDTH) / 2;
    private static final int DETAIL_INDENT = MEDIUM_BLOCK_LEFT_MARGIN + 4;
    private static final int DETAIL_CONTENT_WIDTH = TextFormatter.MEDIUM_BLOCK_WIDTH - 4;
    private static final int DETAIL_HANGING_INDENT = 12;
    private static final String MEDIUM_DIVIDER = TextFormatter.formatCenteredLine(
            TextFormatter.formatHorizontalDivider('-', TextFormatter.MEDIUM_BLOCK_WIDTH)
    ).stripTrailing();
    private static final DateTimeFormatter RECEIPT_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String buildItemizedBreakdown(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        StringBuilder builder = new StringBuilder();
        List<OrderItem> items = order.getItems();

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            int itemNumber = i + 1;

            if (item instanceof Entree entree) {
                appendEntreeLines(builder, itemNumber, entree);
            } else if (item instanceof CantinaPour drink) {
                appendCantinaPourLines(builder, itemNumber, drink);
            } else if (item instanceof StreetSnack snack) {
                appendStreetSnackLines(builder, itemNumber, snack);
            } else {
                String label = itemNumber + ". " + item.getDescription();
                String price = formatCredits(item.getPrice());
                appendLine(builder, TextFormatter.formatCenteredSplitRow(label, price));
            }

            if (i < items.size() - 1) {
                appendLine(builder, "");
            }
        }

        appendLine(builder, MEDIUM_DIVIDER);
        appendLine(builder, TextFormatter.formatCenteredSplitRow("Grand Total", formatCredits(order.getTotal())));
        appendLine(builder, MEDIUM_DIVIDER);

        return builder.toString();
    }

    public static String buildReceiptDocument(Order order, LocalDateTime orderTimestamp) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        if (orderTimestamp == null) {
            throw new IllegalArgumentException("Order timestamp cannot be null.");
        }

        StringBuilder builder = new StringBuilder();

        appendLine(builder, TextFormatter.formatBannerHeader("MOS EISLEY RONTO & RATION"));
        appendLine(builder, TextFormatter.formatCenteredLine(
                "\"Forged Under Twin Suns. Flavors of the Galaxy, Cooked Fresh.\""
        ).stripTrailing());
        appendLine(builder, TextFormatter.formatHorizontalDivider('='));
        appendLine(builder, "");
        appendLine(builder, TextFormatter.formatCenteredLine(
                "Order Date: " + orderTimestamp.format(RECEIPT_DATE_FORMAT)
        ).stripTrailing());
        appendLine(builder, "");
        appendLine(builder, TextFormatter.formatCenteredLine(
                TextFormatter.formatBannerHeader("ORDER RECEIPT", '-', TextFormatter.MEDIUM_BLOCK_WIDTH)
        ).stripTrailing());
        builder.append(buildItemizedBreakdown(order));
        appendLine(builder, "");
        appendLine(builder, TextFormatter.formatCenteredLine(
                "Thank you for dining at Mos Eisley Ronto & Ration!"
        ).stripTrailing());

        return builder.toString();
    }

    private static void appendEntreeLines(StringBuilder builder, int itemNumber, Entree entree) {
        String headerLabel = itemNumber + ". " + entree.getSize().getDisplayName()
                + " " + entree.getCategory().getDisplayName();
        appendLine(builder, TextFormatter.formatCenteredSplitRow(headerLabel, formatCredits(entree.getPrice())));

        appendDetailLine(builder, "Base Style: " + entree.getBaseStyle());

        if (entree.getPantrySelections().isEmpty()) {
            appendDetailLine(builder, "Pantry:     None");
        } else {
            appendPantryCategoryLine(builder, "Proteins:   ", entree, PantryCategory.ROASTER_PROTEINS);
            appendPantryCategoryLine(builder, "Imports:    ", entree, PantryCategory.RARE_IMPORTS);
            appendPantryCategoryLine(builder, "Fixings:    ", entree, PantryCategory.FIXINGS);
            appendPantryCategoryLine(builder, "Sauces:     ", entree, PantryCategory.SAUCES);
            appendPantryCategoryLine(builder, "On Side:    ", entree, PantryCategory.ACCOMPANIMENTS);
        }

        appendDetailLine(builder, "Prep:       " + entree.getPrepLabel() + " (0.0 Cr)");
    }

    private static void appendPantryCategoryLine(
            StringBuilder builder,
            String label,
            Entree entree,
            PantryCategory category
    ) {
        String summary = entree.getFormattedPantrySummary(category);
        if (!summary.equals("None")) {
            appendDetailLine(builder, label + summary);
        }
    }

    private static void appendCantinaPourLines(StringBuilder builder, int itemNumber, CantinaPour drink) {
        String headerLabel = itemNumber + ". Cantina Pour - " + drink.getFlavor().getMenuLabel();
        appendLine(builder, TextFormatter.formatCenteredSplitRow(headerLabel, formatCredits(drink.getPrice())));
        appendDetailLine(builder, "Size:       " + drink.getSize().getDisplayName());
    }

    private static void appendStreetSnackLines(StringBuilder builder, int itemNumber, StreetSnack snack) {
        String headerLabel = itemNumber + ". Street Snack - " + snack.getSnackType().getMenuLabel();
        appendLine(builder, TextFormatter.formatCenteredSplitRow(headerLabel, formatCredits(snack.getPrice())));
    }

    private static void appendDetailLine(StringBuilder builder, String text) {
        appendLine(builder, TextFormatter.formatIndentedParagraph(
                text,
                DETAIL_INDENT,
                DETAIL_CONTENT_WIDTH,
                DETAIL_HANGING_INDENT
        ));
    }

    private static String formatCredits(double amount) {
        return String.format("%.1f Cr", amount);
    }

    private static void appendLine(StringBuilder builder, String line) {
        builder.append(line).append("\n");
    }
}
