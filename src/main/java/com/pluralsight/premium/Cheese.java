package com.pluralsight.premium;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping{

    public Cheese(String size, String name, boolean xtra) {
        super(size, name, xtra);
    }

    @Override
    public BigDecimal getPrice() {
            if (isExtra()){
                if(getSize().equalsIgnoreCase("small")){
                    BigDecimal.valueOf(1.05);
                }
                else if(getSize().equalsIgnoreCase("medium")){
                    BigDecimal.valueOf(2.10);
                }
                else if (getSize().equalsIgnoreCase("large")){
                    BigDecimal.valueOf(3.15);
                }
                return BigDecimal.ZERO;

            }
            else{
                    if(getSize().equalsIgnoreCase("small")){
                        BigDecimal.valueOf(0.75);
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

    @Override
    public String toString() {
        return super.toString();
    }
}
