package main;

import java.util.Scanner;

public class StockManagement {

    public static int getMaxProducts(Scanner scanner) {
        int max;
        do {
            System.out.print("Enter the number of products to store (must be > 0): ");
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            max = scanner.nextInt();
        } while (max <= 0);
        return max;
    }

    public static int displayMenu(Scanner scanner) {
        int choice;
        do {
            System.out.println("\n======== Stock Management Menu ========");
            System.out.println("1. View Products");
            System.out.println("2. Add Stock");
            System.out.println("3. Deduct Stock");
            System.out.println("4. Discontinue Product");
            System.out.println("0. Exit");
            System.out.print("Please enter a menu option: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
        } while (choice < 0 || choice > 4);
        return choice;
    }

    public static void displayProducts(Product[] products) {
        System.out.println("\n=========== Product List ===========");
        boolean anyProduct = false;
        for (int i = 0; i < products.length; i++) {
            Product p = products[i];
            if (p != null) {
                System.out.println("\n[Product Index: " + i + "]");
                System.out.println(p.toString());
                anyProduct = true;
            }
        }
        if (!anyProduct) {
            System.out.println("No products in stock.");
        }
    }

    public static void addStock(Product[] products, Scanner scanner) {
        displayProducts(products);
        System.out.print("Enter the product index to add stock: ");
        int index = scanner.nextInt();

        if (isValidIndex(products, index)) {
            System.out.print("Enter quantity to add: ");
            int qty = scanner.nextInt();
            if (qty > 0) {
                products[index].addStock(qty);
                System.out.println("Stock updated successfully.");
            } else {
                System.out.println("Invalid quantity.");
            }
        } else {
            System.out.println("Invalid product index.");
        }
    }

    public static void deductStock(Product[] products, Scanner scanner) {
        displayProducts(products);
        System.out.print("Enter the product index to deduct stock: ");
        int index = scanner.nextInt();

        if (isValidIndex(products, index)) {
            System.out.print("Enter quantity to deduct: ");
            int qty = scanner.nextInt();
            if (qty >= 0 && qty <= products[index].getQuantity()) {
                products[index].deductStock(qty);
                System.out.println("Stock deducted successfully.");
            } else {
                System.out.println("Invalid quantity.");
            }
        } else {
            System.out.println("Invalid product index.");
        }
    }

    public static void discontinueProduct(Product[] products, Scanner scanner) {
        displayProducts(products);
        System.out.print("Enter the product index to discontinue: ");
        int index = scanner.nextInt();

        if (isValidIndex(products, index)) {
            products[index].setActive(false);
            System.out.println("Product has been discontinued.");
        } else {
            System.out.println("Invalid product index.");
        }
    }

    private static boolean isValidIndex(Product[] products, int index) {
        return index >= 0 && index < products.length && products[index] != null;
    }

	public void addProduct(Product product) {
		// TODO Auto-generated method stub
		
	}

	public void viewProducts() {
		// TODO Auto-generated method stub
		
	}

	public void addStock(String addId, int addQty) {
		// TODO Auto-generated method stub
		
	}

	public void deductStock(String deductId, int deductQty) {
		// TODO Auto-generated method stub
		
	}

	public void discontinueProduct(String discontinueId) {
		// TODO Auto-generated method stub
		
	}
}