package com.Receipt;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;


public class Receipt {
    static void printReceipt(MallID mall ,  PurchaseID purchase , DateID date){
                double subTotal = purchase.getSubTotal();
                double getFund = subTotal * 0.025;
                double nhil = subTotal * 0.025;
                double vat = subTotal * 0.15;
                double total = subTotal + getFund + nhil + vat;
                try {
                    FileWriter wrtfile = new FileWriter("Receipt.txt");

                    wrtfile.write("          " + mall.mallName + "\n");
                    wrtfile.write("              " + mall.location + "\n");
                    wrtfile.write("         TIN: " + mall.tin + "\n");
                    wrtfile.write("              " + mall.location + "\n");
                    wrtfile.write("        " + mall.address + "\n");
                    wrtfile.write("           " + mall.officeLoca + "\n");
                    wrtfile.write("         " + mall.StationType + "\n");
                    wrtfile.write("           " + mall.loca+ "\n");
                    wrtfile.write("           " +"PHONE: " + mall.Phone + "\n");
                    wrtfile.write("          " + mall.web+ "\n");
                    wrtfile.write("-------------------------------------------------\n");
                    wrtfile.write("             TAX INVOICE\n");

                    wrtfile.write("         "+"Date:" +
                            date.getOrderDay() + "-" +
                                    date.getOrderMonth() + "-" +
                                    date.getOrderYear() + "\n"
                    );
                    wrtfile.write("         " + "SALES ID: " + mall.id + "\n");
                    wrtfile.write("         " + "EMPLOYEE: " + mall.employeeName + "\n");

                    wrtfile.write("------------------------------------------------\n");


                    wrtfile.write("Item Name " + "    Price  "   + " Quantity " + "  Total \n");



                    wrtfile.write(  purchase.getItem().getItemName() + "           " +  "₵"+purchase.getPrice().getUnitPrice()  +"    " +   purchase.getItem().getQuantity() + "       " + "₵"+purchase.getSubTotal() + "\n" );



                    wrtfile.write("--------------------------------------------------\n");
                    wrtfile.write(String.format("SUB TOTAL(Excl TAXES & lEVIES):      GHS %.2f\n", subTotal));
                    wrtfile.write(String.format("2.500%% GETFUND:                      GHS %.2f\n", getFund));
                    wrtfile.write(String.format("2.500%% NHIL:                         GHS %.2f\n", nhil));
                    wrtfile.write(String.format("15%% VAT:                             GHS %.2f\n", vat));
                    wrtfile.write(String.format("TOTAL:                               GHS %.2f\n", total));
                    wrtfile.write("Number OF Item Sold: " + "                " +  purchase.getItem().getQuantity() + " \n");
                    wrtfile.write("--------------------------------------------------\n");
                    wrtfile.write("   NB: GOODS SOLD ARE NOT RETURNABLE\n");
                    wrtfile.write("      THANK YOU FOR YOUR CUSTOM\n");

                    wrtfile.close();

                } catch (IOException e) {
                    System.out.println("Error writing receipt to file");
                }
            }
        }