package com.pluralsight.premium;

import java.math.BigDecimal;

public class Meat extends PremiumTopping{

    public Meat(String size, String name, boolean xtra) {
        super(size, name, xtra);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
