package com.pluralsight.user;

import com.pluralsight.product.Product;

import java.util.Scanner;

public class UserInterface {

    public void displayHomeScreen(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to BOB's(Bread or Bread) my special deli store. ");
        System.out.println("0. Exit." +
                "\n1. Create a Sandwich." +
                "\n2. Add Drink." +
                "\n3. Add Chips." +
                "\n4. CheckOut.");
        String choice = scan.nextLine();

      //Methods for each choice selected
    }

    public void displayOrder(Order order){
        System.out.println("Your Order");

        for (Product product : order.getProducts()){
            System.out.println(product.getName());
            System.out.println(product.getPrice());
        }

        System.out.println("Total: " + order.getTotal());
    }

}
