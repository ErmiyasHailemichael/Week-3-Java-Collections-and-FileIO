package com.pluralsight.Week3.Exercises.WorkBook;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class OnlineStore {
    static  Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        ArrayList<Product> listOfProducts = loadProducts();
        menu();
        displayAllProducts(listOfProducts);
    }
    //load method
    public static ArrayList<Product> loadProducts(){
        ArrayList<Product> products = new ArrayList<Product>();
        try{
            BufferedReader br = new BufferedReader(new FileReader("data/products.csv"));
//            System.out.println(br.readLine());

            String headerLine = br.readLine();

            String line;
            while ((line = br.readLine()) != null) {
                if(line.trim().isEmpty()){
                    continue;
                }

                String[] parts = line.split("\\|");

                // checking if they have four fields
                if(parts.length !=4){
                    System.out.println("Invalid line format" + line);
                    continue;
                }
                String sku = parts[0].trim();
                String productName = parts[1].trim();
                double price = Double.parseDouble(parts[2].trim());
                String department = parts[3].trim();

                Product product = new Product(sku, productName, price, department);
                products.add(product);

            }
            br.close();
            System.out.println("\nLoaded products: " + products.size() + " products");

        } catch (IOException e) {
            System.out.println("Error reading file" + e.getMessage());
        }
        return products;
    }
    public static void displayAllProducts(ArrayList<Product> products){

        System.out.println("\n=== All products ===");
        for (Product product : products) {
            System.out.println(product);
        }
    }
    public static void menu(){
        boolean isMenuRunning = true;
        while(isMenuRunning){
            System.out.println("\n *** WELCOME TO THIS ONLINE STORE *** ");
            System.out.println("1. Display product");
            System.out.println("2. Display Cart");
            System.out.println("3. Exit");
            System.out.println("Please choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            int cart = 0;
            switch(choice){
                case 1:
                    displayAllProducts(loadProducts());
                    break;
                case 2:
                    System.out.println("\n=== Your Cart === ");
                    // check if the cart is empty
                    if(cart == 0){
                        System.out.println("Cart is empty");
                    }

            }
        }
    }

}
