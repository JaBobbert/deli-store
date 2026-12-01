package com.pluralsight.product;

import com.pluralsight.premium.PremiumTopping;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich extends Product{
    private String breadType;
    private String size;
    private boolean isToasted;
    private ArrayList<Topping> toppings;
    private ArrayList<PremiumTopping> premiumToppings = new ArrayList<>();

    public Sandwich(String breadType, String size, boolean isToasted) {
        this.breadType = breadType;
        this.size = size;
        this.isToasted = isToasted;
        this.toppings = new ArrayList<>();
    }

    public String getBreadType() {
        return breadType;
    }

    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean isToasted() {
        return isToasted;
    }

    public void setToasted(boolean toasted) {
        isToasted = toasted;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);

    }

    public BigDecimal getPrice(){
        BigDecimal total = super.getPrice();

        for (PremiumTopping premiumTopping : premiumToppings){
            total = total.add(premiumTopping.getPrice());
        }

        return total;
    }

    @Override
    public String toString() {
        if (isToasted){
            return breadType + "is " + size + "\" and is toasted";
        }
        else{
            return breadType + "is " + size + "\" and is not toasted";
        }
    }
}
