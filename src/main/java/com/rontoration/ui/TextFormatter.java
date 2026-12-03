package com.rontoration.ui;

import java.util.ArrayList;
import java.util.List;

public class TextFormatter {
    /*
        4-Column Price Table (85 chars total):
        | <label: 49> | <small: 7> | <medium: 9> | <large: 7> |
        5 pipes + 8 side-padding spaces + 23 price chars + 49 label chars = 85

        2-Column Table (85 chars total):
        | <left cell: 39> | <right cell: 39> |
        3 pipes + 4 side-padding spaces + 39 + 39 = 85
     */

    // Shared Layout Rules
    public static final int MAX_LINE_WIDTH = 85;
    private static final int CELL_SIDE_PADDING = 1;
    private static final String CELL_PADDING_SPACE = " ".repeat(CELL_SIDE_PADDING);


    // 4-Column Price Table Layout
    private static final int PRICE_TABLE_COL_COUNT = 4;
    private static final int PRICE_TABLE_PIPE_COUNT = 5;
    private static final int SMALL_PRICE_COL_WIDTH = 7;
    private static final int MEDIUM_PRICE_COL_WIDTH = 9;
    private static final int LARGE_PRICE_COL_WIDTH = 7;
    private static final int PRICE_TABLE_TOTAL_PADDING = PRICE_TABLE_COL_COUNT * (CELL_SIDE_PADDING * 2);
    private static final int PRICE_TABLE_ALL_PRICES_WIDTH = SMALL_PRICE_COL_WIDTH + MEDIUM_PRICE_COL_WIDTH + LARGE_PRICE_COL_WIDTH;
    private static final int PRICE_TABLE_LABEL_WIDTH = MAX_LINE_WIDTH - PRICE_TABLE_ALL_PRICES_WIDTH - PRICE_TABLE_TOTAL_PADDING - PRICE_TABLE_PIPE_COUNT;
    private static final String PRICE_TABLE_ROW_FORMAT =
            "|" +
                    CELL_PADDING_SPACE + "%-" + PRICE_TABLE_LABEL_WIDTH + "s" + CELL_PADDING_SPACE + "|" +
                    CELL_PADDING_SPACE + "%" + SMALL_PRICE_COL_WIDTH + "s" + CELL_PADDING_SPACE + "|" +
                    CELL_PADDING_SPACE + "%" + MEDIUM_PRICE_COL_WIDTH + "s" + CELL_PADDING_SPACE + "|" +
                    CELL_PADDING_SPACE + "%" + LARGE_PRICE_COL_WIDTH + "s" + CELL_PADDING_SPACE + "|";

    // 2-Column Price Table Layout
    private static final int TWO_COL_TABLE_COUNT = 2;
    private static final int TWO_COL_TABLE_PIPE_COUNT = 3;
    private static final int TWO_COL_Table_TOTAL_PADDING = TWO_COL_TABLE_COUNT * (CELL_SIDE_PADDING * 2);
    private static final int TWO_COL_TABLE_CELL_WIDTH = (MAX_LINE_WIDTH - TWO_COL_TABLE_PIPE_COUNT - TWO_COL_Table_TOTAL_PADDING) / TWO_COL_TABLE_COUNT;
    private static final String TWO_COL_TABLE_ROW_FORMAT =
            "|" +
                    CELL_PADDING_SPACE + "%-" + TWO_COL_TABLE_CELL_WIDTH + "s" + CELL_PADDING_SPACE + "|" +
                    CELL_PADDING_SPACE + "%-" + TWO_COL_TABLE_CELL_WIDTH + "s" + CELL_PADDING_SPACE + "|";


    public static String divider() {
        return "-".repeat(MAX_LINE_WIDTH);
    }

    public static String divider(char symbol) {
        return String.valueOf(symbol).repeat(MAX_LINE_WIDTH);
    }


    public static String tableDivider() {
        String labelCellDashes = "-".repeat(PRICE_TABLE_LABEL_WIDTH + (CELL_SIDE_PADDING * 2));

        String smallPriceDashes = "-".repeat(SMALL_PRICE_COL_WIDTH + (CELL_SIDE_PADDING * 2));
        String mediumPriceDashes = "-".repeat(MEDIUM_PRICE_COL_WIDTH + (CELL_SIDE_PADDING * 2));
        String largePriceDashes = "-".repeat(LARGE_PRICE_COL_WIDTH + (CELL_SIDE_PADDING * 2));


        return "|" + labelCellDashes + "+" + smallPriceDashes + "+" + mediumPriceDashes + "+" + largePriceDashes + "|";
    }

    public static String twoColumnDivider() {
        String dashes = "-".repeat(TWO_COL_TABLE_CELL_WIDTH + (CELL_SIDE_PADDING * 2));

        return "|" + dashes + "+" + dashes + "|";
    }


    public static String header(String title) {
        // + 4 is to include space for "= " and " ="
        if (title.length() + 4 > MAX_LINE_WIDTH) {
            return wrapWithIndent(title, 0);
        }

        // + 2 is for reserving an empty space before and after the title
        int totalPadding = MAX_LINE_WIDTH - (title.length() + 2);
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;


        return "=".repeat(leftPadding) + " " + title + " " + "=".repeat(rightPadding);
    }

    public static String header(String title, char symbol) {
        if (title.length() + 4 > MAX_LINE_WIDTH) {
            return wrapWithIndent(title, 0);
        }

        int totalPadding = MAX_LINE_WIDTH - (title.length() + 2);
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;


        return String.valueOf(symbol).repeat(leftPadding) + " " + title + " " + String.valueOf(symbol).repeat(rightPadding);
    }


    public static String centerLine(String text) {
        if (text.length() >= MAX_LINE_WIDTH) {
            return wrapWithIndent(text, 0);
        }

        return centerTextHelper(text, MAX_LINE_WIDTH);
    }


    private static String centerTextHelper(String text, int colWidth) {
        if (text.length() >= colWidth) {
            return text;
        }

        int totalSpaces = colWidth - text.length();
        int leftSpaces = totalSpaces / 2;
        int rightSpaces = totalSpaces - leftSpaces;

        return " ".repeat(leftSpaces) + text + " ".repeat(rightSpaces);
    }

    public static String priceHeader(String labelTitle, String col1, String col2, String col3) {
        return formatWrappedRow(labelTitle, col1, col2, col3, true);
    }

    public static String priceRow(String label, double small, double medium, double large) {
        String strSmall = String.format("%.1f Cr", small);
        String strMedium = String.format("%.1f Cr", medium);
        String strLarge = String.format("%.1f Cr", large);

        return formatWrappedRow(label, strSmall, strMedium, strLarge, false);
    }

    public static List<String> customWrapText(String text, int maxCharsPerLine) {
        List<String> result = new ArrayList<>();
        String originalText = text.trim();

        while (originalText.length() > maxCharsPerLine) {

            int cutIndex = originalText.lastIndexOf(" ", maxCharsPerLine);

            if (cutIndex <= 0) {
                cutIndex = maxCharsPerLine;
            }

            String singleSplitTextLinePart = originalText.substring(0, cutIndex).trim();
            result.add(singleSplitTextLinePart);
            originalText = originalText.substring(cutIndex).trim();
        }

        if (!originalText.isEmpty()) {
            result.add(originalText);
        }

        return result;
    }

    public static String wrapWithIndent(String text, int indentSpaces) {
        int maxCharsPerLine = MAX_LINE_WIDTH - indentSpaces;

        List<String> splitLineText = customWrapText(text, maxCharsPerLine);

        StringBuilder result = new StringBuilder();
        String indent = " ".repeat(indentSpaces);

        for (int i = 0; i < splitLineText.size(); i++) {
            result.append(indent).append(splitLineText.get(i));

            if (i < splitLineText.size() - 1) {
                result.append("\n");
            }
        }
        return result.toString();
    }

    private static String formatWrappedRow(String col0, String col1, String col2, String col3, boolean centerLabel) {
        List<String> wrappedCol0 = customWrapText(col0, PRICE_TABLE_LABEL_WIDTH);
        List<String> wrappedCol1 = customWrapText(col1, SMALL_PRICE_COL_WIDTH);
        List<String> wrappedCol2 = customWrapText(col2, MEDIUM_PRICE_COL_WIDTH);
        List<String> wrappedCol3 = customWrapText(col3, LARGE_PRICE_COL_WIDTH);

        int semiBiggest1 = Math.max(wrappedCol0.size(), wrappedCol1.size());
        int semiBiggest2 = Math.max(wrappedCol2.size(), wrappedCol3.size());
        int totalVisualLines = Math.max(semiBiggest1, semiBiggest2);

        StringBuilder joinedSplitTextParts = new StringBuilder();
        String splitTextFromCol0, splitTextFromCol1, splitTextFromCol2, splitTextFromCol3;
        String combinedFormattedTextRow;

        for (int i = 0; i < totalVisualLines; i++) {
            splitTextFromCol0 = getLineAtIndexOrEmpty(wrappedCol0, i);
            splitTextFromCol1 = getLineAtIndexOrEmpty(wrappedCol1, i);
            splitTextFromCol2 = getLineAtIndexOrEmpty(wrappedCol2, i);
            splitTextFromCol3 = getLineAtIndexOrEmpty(wrappedCol3, i);

            if (centerLabel) {
                splitTextFromCol0 = centerTextHelper(splitTextFromCol0, PRICE_TABLE_LABEL_WIDTH);
            }

            splitTextFromCol1 = centerTextHelper(splitTextFromCol1, SMALL_PRICE_COL_WIDTH);
            splitTextFromCol2 = centerTextHelper(splitTextFromCol2, MEDIUM_PRICE_COL_WIDTH);
            splitTextFromCol3 = centerTextHelper(splitTextFromCol3, LARGE_PRICE_COL_WIDTH);

            combinedFormattedTextRow = String.format(PRICE_TABLE_ROW_FORMAT, splitTextFromCol0, splitTextFromCol1, splitTextFromCol2, splitTextFromCol3);

            joinedSplitTextParts.append(combinedFormattedTextRow);

            if (i < totalVisualLines - 1) {
                joinedSplitTextParts.append("\n");
            }
        }

        return joinedSplitTextParts.toString();
    }

    public static String twoColumnRow(String leftItem, String rightItem) {
        List<String> leftCol = customWrapText(leftItem, TWO_COL_TABLE_CELL_WIDTH);
        List<String> rightCol = customWrapText(rightItem, TWO_COL_TABLE_CELL_WIDTH);

        int biggestCol = Math.max(leftCol.size(), rightCol.size());

        StringBuilder joinedSplitTextParts = new StringBuilder();

        String splitTextFromLeftCol;
        String splitTextFromRightCol;

        String combinedFormattedTextRow;
        for (int i = 0; i < biggestCol; i++) {
            splitTextFromLeftCol = getLineAtIndexOrEmpty(leftCol, i);
            splitTextFromRightCol = getLineAtIndexOrEmpty(rightCol, i);

            combinedFormattedTextRow = String.format(TWO_COL_TABLE_ROW_FORMAT, splitTextFromLeftCol, splitTextFromRightCol);

            joinedSplitTextParts.append(combinedFormattedTextRow);

            if (i < biggestCol - 1) {
                joinedSplitTextParts.append("\n");
            }
        }

        return joinedSplitTextParts.toString();
    }

    private static String getLineAtIndexOrEmpty(List<String> list, int index) {
        if (index < list.size()) {
            return list.get(index);
        }

        return "";
    }

}
