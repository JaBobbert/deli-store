package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Sauce extends Topping{
    public Sauce(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
