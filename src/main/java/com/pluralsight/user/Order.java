package com.pluralsight.user;

import com.pluralsight.product.Product;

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
        return getName();
    }

    @Override
    public BigDecimal getPrice() {
        return getPrice();
    }
}
