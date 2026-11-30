package com.pluralsight.product;

import java.math.BigDecimal;

public class Chips extends Product{
    private String name;

    public Chips(String name) {
        this.name = name;
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
