package com.pluralsight.product;

import com.pluralsight.premium.PremiumTopping;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich extends Product{
    private String breadType;
    private String size;
    private boolean isToasted;
    private BigDecimal basePrice;
    private ArrayList<Topping> toppings;

    public Sandwich(String size, String breadType, boolean isToasted) {
        this.breadType = breadType;
        this.size = size;
        this.isToasted = isToasted;
        this.toppings = new ArrayList<>();
        this.basePrice = basePrice;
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

    public void removeTopping(Topping topping){
        toppings.remove(topping);

    }
    

    @Override
    public BigDecimal getPrice(){
        if(size.equalsIgnoreCase("Small")){
            basePrice = new BigDecimal("5.50");
        }
        else if (size.equalsIgnoreCase("Medium")){
            basePrice = new BigDecimal("7.00");
        }
        else if (size.equalsIgnoreCase("Large")){
            basePrice = new BigDecimal("8.50");
        }

        BigDecimal total = basePrice;

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice());
        }
        return total;
    }

    @Override
    public String getName() {
        return "Sandwich";
    }

    @Override
    public String toString() {
        String description = size + " " + breadType + " sandwich";

        if (isToasted){
            description += " toasted";
        }

        for (Topping topping : toppings) {
            description += ", " + topping.toString();
        }
        return description;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }
}
