package com.pluralsight.toppings;

import com.pluralsight.product.Sandwich;

import java.math.BigDecimal;

public abstract class Topping extends Sandwich {
    private String name;

    public Topping(String size, String name) {
        super(size);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
