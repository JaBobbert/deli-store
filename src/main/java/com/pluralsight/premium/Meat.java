package com.pluralsight.premium;

import java.math.BigDecimal;

public class Meat extends PremiumTopping{

    public Meat(String size, String name, boolean extra) {
        super(size, name, extra);
    }

    @Override
    public BigDecimal getPrice() {
        if (isExtra()){
            if(getSize().equalsIgnoreCase("small")){
                return BigDecimal.valueOf(1.50);
            }
            else if(getSize().equalsIgnoreCase("medium")){
                return BigDecimal.valueOf(3);
            }
            else if (getSize().equalsIgnoreCase("large")){
                return BigDecimal.valueOf(4.5);
            }
            return BigDecimal.ZERO;

        }
        else{
            {
                if(getSize().equalsIgnoreCase("small")){
                    return BigDecimal.valueOf(1);
                }
                else if(getSize().equalsIgnoreCase("medium")){
                    return BigDecimal.valueOf(2);
                }
                else if (getSize().equalsIgnoreCase("large")){
                    return BigDecimal.valueOf(3);
                }
                return BigDecimal.ZERO;
             }
        }
    }

    @Override
    public String toString() {
        if (isExtra()) {
            return "Extra " + getName();
        }
        return getName();
    }
}
