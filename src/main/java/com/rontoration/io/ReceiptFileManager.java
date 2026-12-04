package com.rontoration.io;

import com.rontoration.models.Order;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {
    private static final Path DEFAULT_RECEIPTS_DIR = Path.of("receipts");
    private static final DateTimeFormatter FILENAME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public static Path saveReceipt(Order order) throws IOException {
        return saveReceipt(order, DEFAULT_RECEIPTS_DIR, LocalDateTime.now());
    }

    public static Path saveReceipt(Order order, Path receiptsDir, LocalDateTime orderTimestamp) throws IOException {
        if (order == null || order.isEmpty()) {
            throw new IllegalArgumentException("Cannot save receipt for an empty order.");
        }

        if (receiptsDir == null) {
            throw new IllegalArgumentException("Receipts directory cannot be null.");
        }

        if (orderTimestamp == null) {
            throw new IllegalArgumentException("Order timestamp cannot be null.");
        }

        Files.createDirectories(receiptsDir);

        String fileName = orderTimestamp.format(FILENAME_FORMAT) + ".txt";
        Path receiptPath = receiptsDir.resolve(fileName);
        String receiptContent = ReceiptFormatter.buildReceiptDocument(order, orderTimestamp);

        Files.writeString(receiptPath, receiptContent, StandardCharsets.UTF_8);
        return receiptPath;
    }
}
