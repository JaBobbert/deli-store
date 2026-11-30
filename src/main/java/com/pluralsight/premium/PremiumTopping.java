package com.pluralsight.premium;

import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private boolean Xtra;

    public PremiumTopping(String size, String name, boolean xtra) {
        super(size, name);
        Xtra = xtra;
    }

    public boolean isXtra() {
        return Xtra;
    }

    public void setXtra(boolean xtra) {
        Xtra = xtra;
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
