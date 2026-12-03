package com.rontoration.ui;

import java.util.ArrayList;
import java.util.List;

public class TextFormatter {
    public static final int MAX_WIDTH = 85;
    private static final int COL_COUNT = 4;
    private static final int LARGER_PRICE_COL_WIDTH = 9;
    private static final int SMALLER_PRICE_COL_WIDTH = 7;
    private static final int CELL_PADDING = 1;
    private static final int TOTAL_CELL_PADDING = COL_COUNT * (CELL_PADDING * 2);
    private static final int TOTAL_PRICE_WIDTH = (SMALLER_PRICE_COL_WIDTH * 2) + LARGER_PRICE_COL_WIDTH;
    private static final int PIPE_AMOUNT = 5;
    private static final int LABEL_WIDTH = MAX_WIDTH - TOTAL_PRICE_WIDTH - TOTAL_CELL_PADDING - PIPE_AMOUNT;
    private static final int TWO_COL_COUNT = 2;
    private static final int TWO_COL_PIPE_AMOUNT = 3;
    private static final int TWO_COL_TOTAL_PADDING = TWO_COL_COUNT * (CELL_PADDING * 2);
    private static final int TWO_COL_WIDTH = (MAX_WIDTH - TWO_COL_PIPE_AMOUNT - TWO_COL_TOTAL_PADDING) / TWO_COL_COUNT;
    private static final String PAD = " ".repeat(CELL_PADDING);

    private static final String PRICE_ROW_PATTERN =
            "|" +
                    PAD + "%-" + LABEL_WIDTH + "s" + PAD + "|" +
                    PAD + "%" + SMALLER_PRICE_COL_WIDTH + "s" + PAD + "|" +
                    PAD + "%" + LARGER_PRICE_COL_WIDTH + "s" + PAD + "|" +
                    PAD + "%" + SMALLER_PRICE_COL_WIDTH + "s" + PAD + "|";

    private static final String TWO_COL_ROW_PATTERN =
            "|" +
                    PAD + "%-" + TWO_COL_WIDTH + "s" + PAD + "|" +
                    PAD + "%-" + TWO_COL_WIDTH + "s" + PAD + "|";


    public static String divider() {
        return "-".repeat(MAX_WIDTH);
    }

    public static String divider(char symbol) {
        return String.valueOf(symbol).repeat(MAX_WIDTH);
    }


    public static String tableDivider() {
        String labelCellDashes = "-".repeat(LABEL_WIDTH + (CELL_PADDING * 2));
        String smallLargerPriceCellDashes = "-".repeat(SMALLER_PRICE_COL_WIDTH + (CELL_PADDING * 2));
        String mediumPriceCellDashes = "-".repeat(LARGER_PRICE_COL_WIDTH + (CELL_PADDING * 2));

        return "|" + labelCellDashes + "+" + smallLargerPriceCellDashes + "+" + mediumPriceCellDashes + "+" + smallLargerPriceCellDashes + "|";
    }

    public static String twoColumnDivider() {
        String dashes = "-".repeat(TWO_COL_WIDTH + (CELL_PADDING * 2));

        return "|" + dashes + "+" + dashes + "|";
    }


    public static String header(String title) {
        // + 4 is to include space for "= " and " ="
        if (title.length() + 4 > MAX_WIDTH) {
            return wrapWithIndent(title, 0);
        }

        // + 2 is for reserving an empty space before and after the title
        int totalPadding = MAX_WIDTH - (title.length() + 2);
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;


        return "=".repeat(leftPadding) + " " + title + " " + "=".repeat(rightPadding);
    }

    public static String header(String title, char symbol) {
        if (title.length() + 4 > MAX_WIDTH) {
            return wrapWithIndent(title, 0);
        }

        int totalPadding = MAX_WIDTH - (title.length() + 2);
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;


        return String.valueOf(symbol).repeat(leftPadding) + " " + title + " " + String.valueOf(symbol).repeat(rightPadding);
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
        int maxCharsPerLine = MAX_WIDTH - indentSpaces;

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
        List<String> wrappedCol0 = customWrapText(col0, LABEL_WIDTH);
        List<String> wrappedCol1 = customWrapText(col1, SMALLER_PRICE_COL_WIDTH);
        List<String> wrappedCol2 = customWrapText(col2, LARGER_PRICE_COL_WIDTH);
        List<String> wrappedCol3 = customWrapText(col3, SMALLER_PRICE_COL_WIDTH);

        int semiBiggest1 = Math.max(wrappedCol0.size(), wrappedCol1.size());
        int semiBiggest2 = Math.max(wrappedCol2.size(), wrappedCol3.size());
        int biggestCol = Math.max(semiBiggest1, semiBiggest2);

        StringBuilder joinedSplitTextParts = new StringBuilder();
        String splitTextFromCol0, splitTextFromCol1, splitTextFromCol2, splitTextFromCol3;
        String combinedFormattedTextRow;

        for (int i = 0; i < biggestCol; i++) {
            splitTextFromCol0 = addMultiLineLabelsOrEmptyLine(wrappedCol0, i);
            splitTextFromCol1 = addMultiLineLabelsOrEmptyLine(wrappedCol1, i);
            splitTextFromCol2 = addMultiLineLabelsOrEmptyLine(wrappedCol2, i);
            splitTextFromCol3 = addMultiLineLabelsOrEmptyLine(wrappedCol3, i);

            if (centerLabel) {
                splitTextFromCol0 = centerTextHelper(splitTextFromCol0, LABEL_WIDTH);
            }

            splitTextFromCol1 = centerTextHelper(splitTextFromCol1, SMALLER_PRICE_COL_WIDTH);
            splitTextFromCol2 = centerTextHelper(splitTextFromCol2, LARGER_PRICE_COL_WIDTH);
            splitTextFromCol3 = centerTextHelper(splitTextFromCol3, SMALLER_PRICE_COL_WIDTH);

            combinedFormattedTextRow = String.format(PRICE_ROW_PATTERN, splitTextFromCol0, splitTextFromCol1, splitTextFromCol2, splitTextFromCol3);

            joinedSplitTextParts.append(combinedFormattedTextRow);

            if (i < biggestCol - 1) {
                joinedSplitTextParts.append("\n");
            }
        }

        return joinedSplitTextParts.toString();
    }

    public static String twoColumnRow(String leftItem, String rightItem) {
        List<String> leftCol = customWrapText(leftItem, TWO_COL_WIDTH);
        List<String> rightCol = customWrapText(rightItem, TWO_COL_WIDTH);

        int biggestCol = Math.max(leftCol.size(), rightCol.size());

        StringBuilder joinedSplitTextParts = new StringBuilder();

        String splitTextFromLeftCol;
        String splitTextFromRightCol;

        String combinedFormattedTextRow;
        for (int i = 0; i < biggestCol; i++) {
            splitTextFromLeftCol = addMultiLineLabelsOrEmptyLine(leftCol, i);
            splitTextFromRightCol = addMultiLineLabelsOrEmptyLine(rightCol, i);

            combinedFormattedTextRow = String.format(TWO_COL_ROW_PATTERN, splitTextFromLeftCol, splitTextFromRightCol);

            joinedSplitTextParts.append(combinedFormattedTextRow);

            if (i < biggestCol - 1) {
                joinedSplitTextParts.append("\n");
            }
        }

        return joinedSplitTextParts.toString();
    }


    private static String addMultiLineLabelsOrEmptyLine(List<String> list, int index) {
        String text = "";
        for (int i = index; i < list.size(); i++) {
            if (index < list.size()) {
                return list.get(index);
            }
        }

        return text;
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

    public static String centerLine(String text) {
        if (text.length() >= MAX_WIDTH) {
            return wrapWithIndent(text, 0);
        }

        return centerTextHelper(text, MAX_WIDTH);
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

}
