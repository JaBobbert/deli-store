package com.pluralsight.premium;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping{

    public Cheese(String size, String name, boolean xtra) {
        super(size, name, xtra);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
