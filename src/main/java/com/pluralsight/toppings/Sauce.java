package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Sauce extends Topping{
    public Sauce(String size, String name) {
        super(size, name);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }


}
