package com.pluralsight.toppings;

import com.pluralsight.product.Priceable;
import com.pluralsight.product.Sandwich;

import java.math.BigDecimal;

public abstract class Topping implements Priceable {
    private String name;

    public Topping(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public abstract BigDecimal getPrice();

    @Override
    public String toString() {
        return name;
    }
}
