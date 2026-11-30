package com.pluralsight.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping {

    public RegularTopping(String size, String name) {
        super(size, name);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
