package com.Receipt;

public class ItemsID {
    private String itemName;
    private int quantity;

    public ItemsID(String itemName, int quantity) {
        this.itemName = itemName;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getItemName() {
        return itemName;
    }
}