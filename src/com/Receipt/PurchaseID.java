package com.Receipt;

public class PurchaseID {
    BuyerID buyer;
    ItemsID item;
    PriceID price;

    public PurchaseID(BuyerID buyer, ItemsID item, PriceID price) {
        this.buyer = buyer;
        this.item = item;
        this.price = price;
    }

    public ItemsID getItem() {

        return item;
    }

    public PriceID getPrice() {
        return price;
    }

    public double getSubTotal() {

        return price.getSubTotal(item.getQuantity());
    }
}