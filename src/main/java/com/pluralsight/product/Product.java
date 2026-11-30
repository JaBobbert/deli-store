package com.pluralsight.product;

import java.math.BigDecimal;

public abstract class Product implements Priceable{
    private String name;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }

}
