package com.pluralsight.user;


import com.pluralsight.product.Product;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ReceiptWriter {

    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final String TIME_PATTERN = "HH-mm-ss";
    private static final String DATETIME_PATTERN = DATE_PATTERN + "_" + TIME_PATTERN;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(DATETIME_PATTERN);

    private static final String FILE_NAME = "BOB'S Deli " + LocalDateTime.now().format(FORMATTER);
    private Scanner scan = new Scanner(System.in);

    public void receiptCreator(Order order){
        System.out.print("Enter your name.");
        String name = scan.nextLine();
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME + "_" +".txt"));

            writer.write(LocalDateTime.now().format(FORMATTER));
            writer.newLine();
            writer.write("Receipt");
            writer.newLine();

            for (Product product : order.getProducts()) {
                writer.write(product.toString());
                writer.newLine();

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
