package main;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SMSApplication {
    public static void main(String[] args) {
        // Display welcome message
        System.out.println("Welcome to the Stock Management System");
        
        // Display current date and time
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current Date and Time: " + dtf.format(now));
        
        // Display group members in alphabetical order
        List<String> members = new ArrayList<>();
        members.add("Tajendra");
        members.add("Chen Yip");
        members.add("Chen Hei");
        members.add("Jia Wei");
        Collections.sort(members);
        System.out.println("Group Members:");
        for (String member : members) {
            System.out.println("- |" + member + "|");
        }
        
        // Get user input and create UserInfo instance
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nPlease enter your full name: ");
        String userName = scanner.nextLine();
        
        // Create UserInfo object
        UserInfo userInfo = new UserInfo();
        userInfo.setFullName(userName);
        String userId = userInfo.getUserID();
        
        // Stock management instance
        StockManagement stockManagement = new StockManagement();
        
        // Product addition loop
        boolean addingProducts = true;
        while (addingProducts) {
            System.out.print("\nWould you like to add products? (1=Yes, 0=No): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            if (choice == 1) {
                // Display product menu
                System.out.println("\nProduct Menu:");
                System.out.println("1. Refrigerator");
                System.out.println("2. TV");
                System.out.print("Select product type: ");
                int productType = scanner.nextInt();
                scanner.nextLine(); // consume newline
                
                // Get product details
                System.out.print("Enter product ID: ");
                String productId = scanner.nextLine();
                
                System.out.print("Enter product name: ");
                String productName = scanner.nextLine();
                
                System.out.print("Enter current stock: ");
                int stock = scanner.nextInt();
                
                System.out.print("Enter price: ");
                double price = scanner.nextDouble();
                
                // Create product instance
                Product product;
                if (productType == 1) {
                    System.out.print("Enter capacity (liters): ");
                    double capacity = scanner.nextDouble();
                    product = new Refrigerator(productId, productName, stock, price, capacity);
                } else {
                    System.out.print("Enter screen size (inches): ");
                    int screenSize = scanner.nextInt();
                    product = new TV(productId, productName, stock, price, screenSize);
                }
                
                // Add product to management system
                stockManagement.addProduct(product);
            } else if (choice == 0) {
                addingProducts = false;
            } else {
                System.out.println("Invalid input. Please enter 1 or 0.");
            }
        }
        
        // Main menu loop
        boolean running = true;
        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("1. View Products");
            System.out.println("2. Add Stock");
            System.out.println("3. Deduct Stock");
            System.out.println("4. Discontinue Product");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");
            
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (option) {
                case 1:
                    stockManagement.viewProducts();
                    break;
                case 2:
                    System.out.print("Enter product ID: ");
                    String addId = scanner.nextLine();
                    System.out.print("Enter quantity to add: ");
                    int addQty = scanner.nextInt();
                    stockManagement.addStock(addId, addQty);
                    break;
                case 3:
                    System.out.print("Enter product ID: ");
                    String deductId = scanner.nextLine();
                    System.out.print("Enter quantity to deduct: ");
                    int deductQty = scanner.nextInt();
                    stockManagement.deductStock(deductId, deductQty);
                    break;
                case 4:
                    System.out.print("Enter product ID to discontinue: ");
                    String discontinueId = scanner.nextLine();
                    stockManagement.discontinueProduct(discontinueId);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
        // Exit message
        System.out.println("\nThank you for using our Stock Management System");
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
        
        scanner.close();
    }
}