package com.Receipt;

public class PriceID {
    private double price;

    public PriceID(double price) {
        this.price = price;
    }

    public double getUnitPrice() {
        return price;
    }

    public double getSubTotal(int quantity) {
        return price * quantity;
    }
}