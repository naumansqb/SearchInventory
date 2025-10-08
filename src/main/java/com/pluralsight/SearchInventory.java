package com.pluralsight;
import java.io.*;
import java.util.*;

public class SearchInventory {
    public static void main(String[] args) {
        boolean isRunning = true;
        ArrayList<Product> inventory = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("inventory.csv"));
            inventory = getInventory(bufferedReader);
            bufferedReader.close();
        } catch (Exception e) {
            System.out.println("File not found");
        }

        Scanner scan = new Scanner(System.in);

        while (isRunning) {
            System.out.println("What do you want to do?");
            System.out.println("1 - List all products");
            System.out.println("2 - Lookup a product by its id");
            System.out.println("3 - Find all products within a price range");
            System.out.println("4 - Add a new product");
            System.out.println("5 - Quit the application");
            System.out.print("Enter command: ");

            int userInput = scan.nextInt();
            scan.nextLine();
            switch (userInput) {
                case 1:
                    System.out.println("\nAll Products:");
                    for (Product product : inventory) {
                        System.out.println(product);
                    }
                    break;

                case 2:
                    System.out.print("Enter product ID: ");
                    int id = scan.nextInt();
                    scan.nextLine();
                    boolean found=false;
                    for(int i=0;i<inventory.size();i++){
                        if(inventory.get(i).getId()==id){
                            System.out.println(inventory.get(i));
                            found=true;
                            break;
                        }
                    }
                    if(!found){
                        System.out.println("No item with that ID");
                    }
                    break;
                case 3:
                    try{
                        System.out.println("Enter max price: ");
                        double max=scan.nextDouble();
                        System.out.println("Enter min price: ");
                        double min= scan.nextDouble();
                        scan.nextLine();
                        for(Product product: inventory){
                            if(product.getPrice() >=min && product.getPrice()<=max){
                                System.out.println(product);
                            }
                        }
                    }catch(Exception ex){
                        System.out.println("Invalid Input");
                    }
                    break;
                case 4:
                    try{
                        System.out.print("Enter new product name: ");
                        String newName = scan.nextLine();
                        System.out.print("Enter product ID: ");
                        int newId = scan.nextInt();
                        System.out.print("Enter price: ");
                        double newPrice = scan.nextDouble();

                        inventory.add(new Product(newName, newId, newPrice));
                        System.out.println("Product added.");
                    }catch(Exception e){
                        System.out.println("Could not add product due to invalid input");
                    }
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scan.close();
    }

    public static ArrayList<Product> getInventory(BufferedReader bufferedReader) throws IOException {
        ArrayList<Product> inventory = new ArrayList<>();
        String line;

        while ((line = bufferedReader.readLine()) != null) {
            String[] tokens = line.split("\\|");
            int id = Integer.parseInt(tokens[0]);
            String name = tokens[1];
            double price = Double.parseDouble(tokens[2]);
            inventory.add(new Product(name, id, price));
        }
        inventory.sort(Comparator.comparing(Product::getName));
        return inventory;
    }
}
