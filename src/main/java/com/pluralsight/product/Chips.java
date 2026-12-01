package com.pluralsight.product;

import java.math.BigDecimal;

public class Chips extends Product{
    private String name;

    public Chips(String name) {
        this.name = name;
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.valueOf(1.50);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return  name + " $" + getPrice();
    }
}
