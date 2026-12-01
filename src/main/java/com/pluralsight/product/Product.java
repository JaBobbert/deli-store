package com.pluralsight.product;

import java.math.BigDecimal;

public abstract class Product implements Priceable{
    public abstract String getName();

    @Override
    public abstract BigDecimal getPrice();

}
