package com.pluralsight.user;


import com.pluralsight.product.Product;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ReceiptWriter {

    private static final String DATE_PATTERN = "yyyyMMdd";
    private static final String TIME_PATTERN = "HHmmss";
    private static final String DATETIME_PATTERN = DATE_PATTERN + "_" + TIME_PATTERN;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(DATETIME_PATTERN);

    private static final String FILE_NAME = "BOB'S Deli_" + LocalDateTime.now().format(FORMATTER);
    private Scanner scan = new Scanner(System.in);

    public void receiptCreator(Order order){
        System.out.print("Enter your name for the order. ");
        String name = scan.nextLine();
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("receipts/" + FILE_NAME + "_" + name +".txt"));

            writer.write(LocalDateTime.now().format(FORMATTER));
            writer.newLine();
            writer.write("Receipt");
            writer.newLine();

            for (Product product : order.getProducts()) {
                writer.write(product.toString() + "\t");
                writer.write("$" + product.getPrice());
                writer.newLine();
            }

            writer.close();
        }
        catch (IOException e) {
            System.err.println("Error something went wrong. " + e.getMessage());
        }
    }
}
