package com.Receipt;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Welcome to Options Mart Limited");

            System.out.print("Enter name of buyer: ");
            String name = sc.nextLine();

            System.out.print("Enter phone number: ");
            int phone = sc.nextInt();
            sc.nextLine(); // FIX

            System.out.print("Enter item name: ");
            String itemName = sc.nextLine();

            System.out.print("Enter item price: ");
            double priceValue = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            BuyerID buyer = new BuyerID(name, phone);
            ItemsID item = new ItemsID(itemName, quantity);
            PriceID price = new PriceID(priceValue);

            PurchaseID purchase = new PurchaseID(buyer, item, price);
            MallID mall = new MallID();
            DateID date = new DateID();

            Receipt.printReceipt(mall, purchase, date);

            System.out.println("Receipt generated successfully.");

        } catch (Exception e) {
            System.out.println("Wrong Input");
        }
    }
}