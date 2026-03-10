package com.gillesngassam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.gillesngassam.exceptions.ItemNotFoundException;

public class Main {

    public static void main(String[] args) throws ItemNotFoundException {
        String[] groceryItemsLabels = {
                "Nike Air Max 90 - Baskets homme blanc",
                "Samsung Galaxy S24 - Smartphone 256Go noir",
                "Apple AirPods Pro 2ème génération",
                "Levi's 501 Original - Jean homme bleu W32 L32",
                "Nike Air Max 90 - Baskets femme rose",
                "Sony WH-1000XM5 - Casque sans fil noir",
                "Samsung Galaxy S24 - Smartphone 128Go blanc",
                "Adidas Stan Smith - Baskets unisexe blanc vert",
                "Apple AirPods 3ème génération",
                "Levi's 512 Slim Taper - Jean homme gris W30 L30",
                "Sony WF-1000XM5 - Écouteurs sans fil noir",
                "Nike React Infinity Run - Chaussures running",
                "Samsung Galaxy Buds2 Pro - Écouteurs noir",
                "Adidas Ultraboost 23 - Baskets running blanc",
                "Apple AirPods Max - Casque over-ear gris sidéral"
        };

        List<String> groceryItemsList = new ArrayList<String>();
        groceryItemsList = Arrays.asList(groceryItemsLabels);

        float[] groceryItemsPrices = {
                129.99f,
                849.00f,
                279.00f,
                99.99f,
                129.99f,
                349.00f,
                799.00f,
                109.90f,
                189.00f,
                89.99f,
                299.00f,
                159.99f,
                199.00f,
                189.99f,
                549.00f
        };

        ArrayList<Integer> customerCart = new ArrayList<Integer>();

        Scanner scanner = new Scanner(System.in);
        String userInput = "";

        // Display all the store items for the customer to choose
        for (int i = 0; i < groceryItemsLabels.length; i++) {
            System.out.println(groceryItemsLabels[i] + "    " + groceryItemsPrices[i]);
        }

        System.out.println("\n\nBonjour et bienvenue dans notre magasin!");
        System.out.println("Entrer le nom de l'article qui vous intéresse : ");

        while (!userInput.equalsIgnoreCase("Finish")) {

            userInput = scanner.nextLine();
            int productIndex = groceryItemsList.indexOf(userInput);

            if (userInput.equalsIgnoreCase("Finish"))
                break;

            if (productIndex < 0) {
                throw new ItemNotFoundException("Le produit spécifié n'a pas été trouvé dans notre magasin");
            } else {
                customerCart.add(productIndex);
            }
        }

        int customerCartTotal = 0;

        for (int i = 0; i < customerCart.size(); i++) {
            customerCartTotal += groceryItemsPrices[customerCart.get(i)];
        }

        System.out.println("\nVotre panier : ");
        for (int i = 0; i < customerCart.size(); i++) {
            System.out.println("> " + groceryItemsLabels[customerCart.get(i)]);
        }
        System.out.println("\nLe total de vos courses est de : " + customerCartTotal + "Euros");
    }
}