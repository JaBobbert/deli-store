package com.pluralsight.premium;

import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private String size;
    private boolean extra;

    public PremiumTopping(String size, String name, boolean extra) {
        super(name);
        this.size = size;
        this.extra = extra;
    }

    public String getSize(){
        return size;
    }
    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        extra = extra;
    }

    @Override
    public  BigDecimal getPrice(){
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        if (isExtra()){
            return "Extra " + getName() + " $" + getPrice();
        }
        else {
            return getName() + " $" + getPrice();
        }
    }
}
