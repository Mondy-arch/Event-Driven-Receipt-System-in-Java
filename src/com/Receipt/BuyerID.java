package com.Receipt;

public class BuyerID {
    String name;
    int phone;
    public  BuyerID(String name , int phone){
        this.name = name;
        this.phone = phone;
    }

    public void
    displayInfo(){
        System.out.println("Buyer name: " + name);
        System.out.println("Phone Number: " + phone);
//        ,.
    }

}
