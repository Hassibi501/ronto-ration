package com.rontoration.ui;

import java.util.ArrayList;
import java.util.List;

public class TextFormatter {
    // Shared Layout Rules
    public static final int MAX_LINE_WIDTH = 85;
    public static final int COMPACT_MENU_WIDTH = 45;
    public static final int COMPACT_MENU_LEFT_MARGIN = (MAX_LINE_WIDTH - COMPACT_MENU_WIDTH) / 2;
    public static final int MEDIUM_BLOCK_WIDTH = 65;
    private static final int CELL_SIDE_PADDING = 1;
    private static final String CELL_PADDING_SPACE = " ".repeat(CELL_SIDE_PADDING);
    private static final String TABLE_COLUMN_SEPARATOR = CELL_PADDING_SPACE + "|" + CELL_PADDING_SPACE;


    // 4-Column Price Table Layout
    private static final int PRICE_TABLE_COL_COUNT = 4;
    private static final int PRICE_TABLE_PIPE_COUNT = 5;
    private static final int SMALL_PRICE_COL_WIDTH = 7;
    private static final int MEDIUM_PRICE_COL_WIDTH = 9;
    private static final int LARGE_PRICE_COL_WIDTH = 7;
    private static final int PRICE_TABLE_TOTAL_PADDING = PRICE_TABLE_COL_COUNT * (CELL_SIDE_PADDING * 2);
    private static final int PRICE_TABLE_ALL_PRICES_WIDTH = SMALL_PRICE_COL_WIDTH + MEDIUM_PRICE_COL_WIDTH + LARGE_PRICE_COL_WIDTH;
    private static final int PRICE_TABLE_LABEL_WIDTH = MAX_LINE_WIDTH - PRICE_TABLE_ALL_PRICES_WIDTH - PRICE_TABLE_TOTAL_PADDING - PRICE_TABLE_PIPE_COUNT;
    private static final String PRICE_TABLE_ROW_FORMAT = "|" + CELL_PADDING_SPACE
            + String.join(TABLE_COLUMN_SEPARATOR,
            "%-" + PRICE_TABLE_LABEL_WIDTH + "s",
            "%" + SMALL_PRICE_COL_WIDTH + "s",
            "%" + MEDIUM_PRICE_COL_WIDTH + "s",
            "%" + LARGE_PRICE_COL_WIDTH + "s")
            + CELL_PADDING_SPACE + "|";


    // 2-Column Table Layout
    private static final int TWO_COL_TABLE_COL_COUNT = 2;
    private static final int TWO_COL_TABLE_PIPE_COUNT = 3;
    private static final int TWO_COL_TABLE_TOTAL_PADDING = TWO_COL_TABLE_COL_COUNT * (CELL_SIDE_PADDING * 2);
    private static final int TWO_COL_TABLE_CELL_WIDTH = (MAX_LINE_WIDTH - TWO_COL_TABLE_PIPE_COUNT - TWO_COL_TABLE_TOTAL_PADDING) / TWO_COL_TABLE_COL_COUNT;
    private static final String TWO_COL_TABLE_ROW_FORMAT =
            "|" +
                    CELL_PADDING_SPACE + "%-" + TWO_COL_TABLE_CELL_WIDTH + "s" + CELL_PADDING_SPACE + "|" +
                    CELL_PADDING_SPACE + "%-" + TWO_COL_TABLE_CELL_WIDTH + "s" + CELL_PADDING_SPACE + "|";


    // 1-Column Framed Box Layout
    private static final int SINGLE_COL_BOX_PIPE_COUNT = 2;
    private static final int SINGLE_COL_BOX_TOTAL_PADDING = CELL_SIDE_PADDING * 2;
    private static final int SINGLE_COL_BOX_CONTENT_WIDTH = MAX_LINE_WIDTH - SINGLE_COL_BOX_PIPE_COUNT - SINGLE_COL_BOX_TOTAL_PADDING;
    private static final String SINGLE_COL_BOX_ROW_FORMAT = "|" + CELL_PADDING_SPACE + "%-" + SINGLE_COL_BOX_CONTENT_WIDTH + "s" + CELL_PADDING_SPACE + "|";

    // Borderless Split Row Layout
    private static final int SPLIT_ROW_RIGHT_COL_WIDTH = 10;
    private static final int SPLIT_ROW_COLUMN_GAP_WIDTH = 2;

    // General Lines, Headers, & Wrapping
    public static String formatHorizontalDivider() {
        return formatHorizontalDivider('-');
    }

    public static String formatHorizontalDivider(char symbol) {
        return formatHorizontalDivider(symbol, MAX_LINE_WIDTH);
    }

    public static String formatHorizontalDivider(char symbol, int targetWidth) {
        return String.valueOf(symbol).repeat(targetWidth);
    }

    public static String formatBannerHeader(String title) {
        return formatBannerHeader(title, '=');
    }

    public static String formatBannerHeader(String title, char symbol) {
        return formatBannerHeader(title, symbol, MAX_LINE_WIDTH);
    }

    public static String formatBannerHeader(String title, char symbol, int targetWidth) {
        // + 4 is to include space for "= " and " ="
        if (title.length() + 4 > targetWidth) {
            return String.join("\n", splitIntoWrappedLines(title, targetWidth));
        }

        // + 2 is for reserving an empty space before and after the title
        int totalPadding = targetWidth - (title.length() + 2);
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;

        return String.valueOf(symbol).repeat(leftPadding) + " " + title + " " + String.valueOf(symbol).repeat(rightPadding);
    }

    public static String formatCenteredLine(String text) {
        if (text.length() >= MAX_LINE_WIDTH) {
            return formatIndentedParagraph(text, 0);
        }

        return centerTextWithinWidth(text, MAX_LINE_WIDTH);
    }

    public static String formatIndentedParagraph(String text, int indentSpaces) {
        int maxCharsPerLine = MAX_LINE_WIDTH - indentSpaces;
        return formatIndentedParagraph(text, indentSpaces, maxCharsPerLine);
    }

    public static String formatIndentedParagraph(String text, int indentSpaces, int maxCharsPerLine) {
        int autoHangingIndentWidth = findHangingIndentWidth(text.trim());
        return formatIndentedParagraph(text, indentSpaces, maxCharsPerLine, autoHangingIndentWidth);

    }

    public static String formatIndentedParagraph(String text, int indentSpaces, int maxCharsPerLine, int hangingIndentWidth) {
        List<String> wrappedLines = splitIntoWrappedLines(text, maxCharsPerLine, hangingIndentWidth);

        StringBuilder paragraphBuilder = new StringBuilder();
        String indentPrefix = " ".repeat(indentSpaces);

        for (int lineIndex = 0; lineIndex < wrappedLines.size(); lineIndex++) {
            paragraphBuilder.append(indentPrefix).append(wrappedLines.get(lineIndex));

            if (lineIndex < wrappedLines.size() - 1) {
                paragraphBuilder.append("\n");
            }
        }

        return paragraphBuilder.toString();
    }

    public static String formatCompactBlock(String text) {
        return formatIndentedParagraph(text, COMPACT_MENU_LEFT_MARGIN, COMPACT_MENU_WIDTH);
    }

    public static String formatCompactLabeledBlock(String label, String message) {
        if (label == null || label.isBlank()) {
            return formatCompactBlock(message);
        }

        String labelPrefix = label.trim() + ": ";
        String labeledText = labelPrefix + message.trim();

        int hangingIndentWidth = labelPrefix.length();

        return formatIndentedParagraph(labeledText, COMPACT_MENU_LEFT_MARGIN, COMPACT_MENU_WIDTH, hangingIndentWidth);
    }

    public static String formatCompactCenteredBlock(String text) {
        List<String> wrappedLines = splitIntoWrappedLines(text, COMPACT_MENU_WIDTH, 0);

        if (wrappedLines.isEmpty()) {
            return "";
        }

        StringBuilder blockBuilder = new StringBuilder();

        for (int lineIndex = 0; lineIndex < wrappedLines.size(); lineIndex++) {
            String currentLine = wrappedLines.get(lineIndex);

            String centeredLine = centerTextWithinWidth(currentLine, MAX_LINE_WIDTH).stripTrailing();
            blockBuilder.append(centeredLine);

            if (lineIndex < wrappedLines.size() - 1) {
                blockBuilder.append("\n");
            }
        }

        return blockBuilder.toString();
    }

    public static List<String> splitIntoWrappedLines(String text, int maxCharsPerLine) {
        int autoHangingIndentWidth = findHangingIndentWidth(text.trim());

        return splitIntoWrappedLines(text, maxCharsPerLine, autoHangingIndentWidth);
    }

    public static List<String> splitIntoWrappedLines(String text, int maxCharsPerLine, int hangingIndentWidth) {
        List<String> wrappedLines = new ArrayList<>();
        String reducedRemainingTextToWrap = text.trim();

        if (hangingIndentWidth < 0 || hangingIndentWidth >= maxCharsPerLine) {
            hangingIndentWidth = 0;
        }

        String hangingIndent = " ".repeat(hangingIndentWidth);

        while (!reducedRemainingTextToWrap.isEmpty()) {
            boolean isContinuationLine = !wrappedLines.isEmpty();

            String linePrefix;
            if (isContinuationLine) {
                linePrefix = hangingIndent;
            } else {
                linePrefix = "";
            }

            int availableWidth;
            if (isContinuationLine) {
                availableWidth = maxCharsPerLine - hangingIndentWidth;
            } else {
                availableWidth = maxCharsPerLine;
            }

            if (reducedRemainingTextToWrap.length() <= availableWidth) {
                wrappedLines.add(linePrefix + reducedRemainingTextToWrap);
                break;
            }

            int cutIndex = reducedRemainingTextToWrap.lastIndexOf(" ", availableWidth);


            if (cutIndex <= 0) {
                cutIndex = availableWidth;
            }

            String currentLine = reducedRemainingTextToWrap.substring(0, cutIndex).trim();

            wrappedLines.add(linePrefix + currentLine);

            reducedRemainingTextToWrap = reducedRemainingTextToWrap.substring(cutIndex).trim();
        }

        return wrappedLines;
    }

    // 4-Column Price Table
    public static String formatPriceTableHeader(String labelTitle, String smallHeader, String mediumHeader, String largeHeader) {
        return buildPriceTableRow(labelTitle, smallHeader, mediumHeader, largeHeader, true);
    }

    public static String formatPriceTableDivider() {
        String labelCellDashes = "-".repeat(PRICE_TABLE_LABEL_WIDTH + (CELL_SIDE_PADDING * 2));

        String smallPriceDashes = "-".repeat(SMALL_PRICE_COL_WIDTH + (CELL_SIDE_PADDING * 2));
        String mediumPriceDashes = "-".repeat(MEDIUM_PRICE_COL_WIDTH + (CELL_SIDE_PADDING * 2));
        String largePriceDashes = "-".repeat(LARGE_PRICE_COL_WIDTH + (CELL_SIDE_PADDING * 2));

        return "|" + labelCellDashes + "+" + smallPriceDashes + "+" + mediumPriceDashes + "+" + largePriceDashes + "|";
    }

    public static String formatPriceTableRow(String label, double smallPrice, double mediumPrice, double largePrice) {
        String formattedSmallPrice = String.format("%.1f Cr", smallPrice);
        String formattedMediumPrice = String.format("%.1f Cr", mediumPrice);
        String formattedLargePrice = String.format("%.1f Cr", largePrice);

        return buildPriceTableRow(label, formattedSmallPrice, formattedMediumPrice, formattedLargePrice, false);
    }

    private static String buildPriceTableRow(String textInLabelCol, String textInSmallCol, String textInMediumCol, String textInLargeCol, boolean shouldCenterLabel) {
        List<String> labelColLines = splitIntoWrappedLines(textInLabelCol, PRICE_TABLE_LABEL_WIDTH);
        List<String> smallColLines = splitIntoWrappedLines(textInSmallCol, SMALL_PRICE_COL_WIDTH);
        List<String> mediumColLines = splitIntoWrappedLines(textInMediumCol, MEDIUM_PRICE_COL_WIDTH);
        List<String> largeColLines = splitIntoWrappedLines(textInLargeCol, LARGE_PRICE_COL_WIDTH);

        int maxLinesInFirstTwoCols = Math.max(labelColLines.size(), smallColLines.size());
        int maxLinesInLastTwoCols = Math.max(mediumColLines.size(), largeColLines.size());
        int tallestColumnLineCount = Math.max(maxLinesInFirstTwoCols, maxLinesInLastTwoCols);

        StringBuilder rowBuilder = new StringBuilder();
        for (int lineIndex = 0; lineIndex < tallestColumnLineCount; lineIndex++) {
            String labelCellText = getLineAtIndexOrEmpty(labelColLines, lineIndex);
            String smallCellText = getLineAtIndexOrEmpty(smallColLines, lineIndex);
            String mediumCellText = getLineAtIndexOrEmpty(mediumColLines, lineIndex);
            String largeCellText = getLineAtIndexOrEmpty(largeColLines, lineIndex);

            if (shouldCenterLabel) {
                labelCellText = centerTextWithinWidth(labelCellText, PRICE_TABLE_LABEL_WIDTH);
            }

            smallCellText = centerTextWithinWidth(smallCellText, SMALL_PRICE_COL_WIDTH);
            mediumCellText = centerTextWithinWidth(mediumCellText, MEDIUM_PRICE_COL_WIDTH);
            largeCellText = centerTextWithinWidth(largeCellText, LARGE_PRICE_COL_WIDTH);

            String completedTableLine = String.format(PRICE_TABLE_ROW_FORMAT, labelCellText, smallCellText, mediumCellText, largeCellText);

            rowBuilder.append(completedTableLine);

            if (lineIndex < tallestColumnLineCount - 1) {
                rowBuilder.append("\n");
            }
        }

        return rowBuilder.toString();
    }

    // 2-Column Table
    public static String formatTwoColumnDivider() {
        String cellDashes = "-".repeat(TWO_COL_TABLE_CELL_WIDTH + (CELL_SIDE_PADDING * 2));

        return "|" + cellDashes + "+" + cellDashes + "|";
    }

    public static String formatTwoColumnRow(String leftItem, String rightItem) {
        List<String> leftColLines = splitIntoWrappedLines(leftItem, TWO_COL_TABLE_CELL_WIDTH);
        List<String> rightColLines = splitIntoWrappedLines(rightItem, TWO_COL_TABLE_CELL_WIDTH);

        int tallestColumnLineCount = Math.max(leftColLines.size(), rightColLines.size());

        StringBuilder rowBuilder = new StringBuilder();
        for (int lineIndex = 0; lineIndex < tallestColumnLineCount; lineIndex++) {
            String leftCellText = getLineAtIndexOrEmpty(leftColLines, lineIndex);
            String rightCellText = getLineAtIndexOrEmpty(rightColLines, lineIndex);

            String completedTableLine = String.format(TWO_COL_TABLE_ROW_FORMAT, leftCellText, rightCellText);

            rowBuilder.append(completedTableLine);

            if (lineIndex < tallestColumnLineCount - 1) {
                rowBuilder.append("\n");
            }
        }

        return rowBuilder.toString();
    }

    //1-Column Box
    public static String formatBoxedDivider() {
        return "|" + "-".repeat(MAX_LINE_WIDTH - SINGLE_COL_BOX_PIPE_COUNT) + "|";
    }

    public static String formatBoxedCenteredLine(String text) {
        return buildBoxedText(text, true);
    }

    public static String formatBoxedWrappedText(String text) {
        return buildBoxedText(text, false);
    }

    private static String buildBoxedText(String text, boolean shouldCenter) {
        List<String> boxLines = splitIntoWrappedLines(text, SINGLE_COL_BOX_CONTENT_WIDTH);

        if (boxLines.isEmpty()) {
            return String.format(SINGLE_COL_BOX_ROW_FORMAT, "");
        }

        StringBuilder boxBuilder = new StringBuilder();
        for (int lineIndex = 0; lineIndex < boxLines.size(); lineIndex++) {
            String lineText = boxLines.get(lineIndex);

            if (shouldCenter) {
                lineText = centerTextWithinWidth(lineText, SINGLE_COL_BOX_CONTENT_WIDTH);
            }

            String completedBoxLine = String.format(SINGLE_COL_BOX_ROW_FORMAT, lineText);
            boxBuilder.append(completedBoxLine);

            if (lineIndex < boxLines.size() - 1) {
                boxBuilder.append("\n");
            }
        }

        return boxBuilder.toString();
    }

    // Borderless Split Rows
    public static String formatCenteredSplitRow(String leftText, String rightText) {
        return formatCenteredSplitRow(leftText, rightText, MEDIUM_BLOCK_WIDTH);
    }

    public static String formatCenteredSplitRow(String leftText, String rightText, int targetWidth) {
        int leftMarginWidth = Math.max(0, (MAX_LINE_WIDTH - targetWidth) / 2);

        String leftMarginSpaces = " ".repeat(leftMarginWidth);

        int leftColWidth = targetWidth - SPLIT_ROW_RIGHT_COL_WIDTH - SPLIT_ROW_COLUMN_GAP_WIDTH;

        if (leftColWidth <= 0) {
            throw new IllegalArgumentException("targetWidth is too narrow for split row layout.");
        }

        String columnGapSpaces = " ".repeat(SPLIT_ROW_COLUMN_GAP_WIDTH);

        String splitRowFormat = leftMarginSpaces + "%-" + leftColWidth + "s" + columnGapSpaces + "%" + SPLIT_ROW_RIGHT_COL_WIDTH + "s";

        List<String> wrappedLeftLines = splitIntoWrappedLines(leftText, leftColWidth);

        if (wrappedLeftLines.isEmpty()) {
            return String.format(splitRowFormat, "", rightText).stripTrailing();
        }

        StringBuilder rowBuilder = createFormatCenteredSplitRowBuilder(rightText, wrappedLeftLines, splitRowFormat);

        return rowBuilder.toString();
    }


    // Internal Helpers
    private static StringBuilder createFormatCenteredSplitRowBuilder(String rightText, List<String> wrappedLeftLines, String splitRowFormat) {
        StringBuilder rowBuilder = new StringBuilder();
        for (int lineIndex = 0; lineIndex < wrappedLeftLines.size(); lineIndex++) {
            String currentLeftLine = wrappedLeftLines.get(lineIndex);
            String currentRightLine = (lineIndex == 0) ? rightText : "";

            String completedLine = String.format(splitRowFormat, currentLeftLine, currentRightLine).stripTrailing();
            rowBuilder.append(completedLine);

            if (lineIndex < wrappedLeftLines.size() - 1) {
                rowBuilder.append("\n");
            }
        }

        return rowBuilder;
    }

    private static String centerTextWithinWidth(String text, int targetWidth) {
        if (text.length() >= targetWidth) {
            return text;
        }

        int totalSpaces = targetWidth - text.length();
        int leftSpaces = totalSpaces / 2;
        int rightSpaces = totalSpaces - leftSpaces;

        return " ".repeat(leftSpaces) + text + " ".repeat(rightSpaces);
    }

    private static int findHangingIndentWidth(String trimmedText) {
        // Bullet prefix ("- ") is always 2 characters
        if (trimmedText.startsWith("- ")) {
            return 2;
        }

        // Numbered prefix (e.g., "1. ", "12. "): require at least one digit before ". "
        int dotSpaceIndex = trimmedText.indexOf(". ");
        if (dotSpaceIndex > 0 && trimmedText.substring(0, dotSpaceIndex).matches("\\d+")) {
            return dotSpaceIndex + 2; // digits before dot + 2 chars for ". "
        }

        // Plain text or non-list input needs no hanging indent
        return 0;
    }

    private static String getLineAtIndexOrEmpty(List<String> lines, int lineIndex) {
        if (lineIndex < lines.size()) {
            return lines.get(lineIndex);
        }

        return "";
    }

}
