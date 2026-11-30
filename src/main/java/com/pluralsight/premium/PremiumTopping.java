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
        if(getSize().equalsIgnoreCase("small")){
            BigDecimal.valueOf(.75);
        }
        else if(getSize().equalsIgnoreCase("medium")){
            BigDecimal.valueOf(1.50);
        }
        else if (getSize().equalsIgnoreCase("large")){
            BigDecimal.valueOf(2.25);
        }
        return BigDecimal.ZERO;
    }

}
