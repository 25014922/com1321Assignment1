/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;


import java.util.ArrayList;
import product.Product;
import service.Products;
import static service.Utils.getUserInput;

/**
 *
 * @author idani
 */
public class Mavenproject2 {
     public static final String GENERAL_MESSAGE = "Enter (1) to launch menu or any other key to exit";
    public static Products products = new Products();
    private static final ArrayList<Product> storage = new ArrayList<>();

    public static void main(String[] args) {
        
          displayWelcomeMessage();
        products.displayMenu(getUserInput(GENERAL_MESSAGE), storage);
    }
    private static void displayWelcomeMessage() {
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");
    }
}

