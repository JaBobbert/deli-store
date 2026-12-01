package com.pluralsight.product;

import java.math.BigDecimal;

public class Drink extends Product{
    private String flavor;
    private String size;

    public Drink(String flavor, String size) {
        this.flavor = flavor;
        this.size = size;
    }

    @Override
    public String getName() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        if (size.equalsIgnoreCase("small")) {
            return BigDecimal.valueOf(2.00);
        }
        else if(size.equalsIgnoreCase("medium")) {
            return BigDecimal.valueOf(2.50);
        }
        else if (size.equalsIgnoreCase("large")) {
            return BigDecimal.valueOf(3.00);
        }
        else{
            return BigDecimal.ZERO;
        }
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return  flavor + " " + size + " $" + getPrice();
    }
}
