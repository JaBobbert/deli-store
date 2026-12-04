package com.pluralsight.user;

import com.pluralsight.premium.Cheese;
import com.pluralsight.premium.Meat;
import com.pluralsight.product.Product;
import com.pluralsight.product.Sandwich;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Sauce;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order extends Product {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product){
        products.add(product);
    }

    public void removeProduct(Product product){
        products.remove(product);
    }

    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.ZERO;

        for (Product product : products) {
            total = total.add(product.getPrice());
        }
        return total;
    }

    public ArrayList<Product> getProducts(){
        return products;
    }

    public boolean isEmpty(){
        return products.isEmpty();
    }

    @Override
    public String getName() {
        return "Order";
    }

    @Override
    public BigDecimal getPrice() {
        return getTotal();
    }

    public Sandwich BLT(){
        Sandwich sandwich = new Sandwich("Medium", "White", true);
        Meat meat = new Meat("Medium", "Bacon", false);
        Cheese cheese = new Cheese("Medium", "Cheddar", false);
        RegularTopping topping1 = new RegularTopping("Lettuce");
        RegularTopping topping2 = new RegularTopping("Tomatoes");
        Sauce sauce = new Sauce("Ranch");

        sandwich.addTopping(meat);
        sandwich.addTopping(cheese);
        sandwich.addTopping(topping1);
        sandwich.addTopping(topping2);
        sandwich.addTopping(sauce);

        products.add(sandwich);
        return sandwich;
    }

    public Sandwich PhillyCheeseSteak(){
        Sandwich sandwich = new Sandwich("Medium", "White", true);
        Meat meat = new Meat("Medium", "Steak", false);
        Cheese cheese = new Cheese("Medium", "American", false);
        RegularTopping topping1 = new RegularTopping("Peppers");
        Sauce sauce = new Sauce("Mayo");

        sandwich.addTopping(meat);
        sandwich.addTopping(cheese);
        sandwich.addTopping(topping1);
        sandwich.addTopping(sauce);

        products.add(sandwich);
        return sandwich;
    }
}
