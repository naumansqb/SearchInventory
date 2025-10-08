package com.pluralsight;
import java.io.*;
import java.util.*;

public class SearchInventory {
    public static void main(String[] args) {

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("inventory.csv"));
            ArrayList<Product> inventory = getInventory(bufferedReader);

            for (Product product : inventory) {
                System.out.println(product);
            }
            bufferedReader.close();
        } catch (Exception e) {
            System.out.println("File not found");
        }
    }

    public static ArrayList<Product> getInventory(BufferedReader bufferedReader) throws IOException {
        ArrayList<Product> inventory = new ArrayList<>();
        String line;

        while ((line = bufferedReader.readLine()) != null) {
            String[] tokens = line.split("\\|");
            int id= Integer.parseInt(tokens[0]);
            String name= tokens[1];
            double price= Double.parseDouble(tokens[2]);
            inventory.add(new Product(name,id,price));
        }
        inventory.sort(Comparator.comparing(Product::getName));
        return inventory;
    }
}
