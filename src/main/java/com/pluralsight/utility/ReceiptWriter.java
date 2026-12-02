package com.pluralsight.utility;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String receiptFileNameFormatted = now.format(formatter) + ".txt";
        File folder = new File("receipts");
        folder.mkdirs();
        try (BufferedWriter receiptWriter = new BufferedWriter(new FileWriter(folder + "/" + receiptFileNameFormatted))) {
            receiptWriter.write(order.toString());
        } catch (IOException ioException) {
            System.out.println("Error writing receipt file " + ioException.getMessage() + ".");
        }

    }

}
