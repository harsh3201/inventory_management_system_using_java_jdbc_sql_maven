package inventory.main;

import inventory.dao.*;
import inventory.model.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        UserDAO userDAO = new UserDAO();

        System.out.println("=== Welcome to Inventory Management System ===");
        System.out.print("Enter Username: "); // username Admin = admin and staff = harsh
        String username = sc.nextLine();
        System.out.print("Enter Password: "); // password = admin123 & harsh123
        String password = sc.nextLine();

        User loggedInUser = userDAO.login(username, password);

        if (loggedInUser == null) {
            System.out.println(" Invalid username or password. Exiting...");
            return;
        }

        System.out.println(" Login successful! Welcome, " + loggedInUser.getUsername() + " (" + loggedInUser.getRole() + ")");

        int choice;
        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. View My Products");
            System.out.println("4. Update Quantity");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Category (Electronics, Clothing, Groceries, Furniture, Stationery): ");
                    String category = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    dao.addProduct(new Product(name, category, qty, price, loggedInUser.getId()));
                    break;

                case 2:
                    List<Product> allList = dao.getAllProducts();
                    System.out.println("\n--- All Products ---");
                    if (allList.isEmpty()) System.out.println("No products found.");
                    else
                        for (Product p : allList)
                            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory() + " | Qty: " + p.getQuantity() + " | ₹" + p.getPrice());
                    break;

                case 3:
                    List<Product> myList = dao.getProductsByUser(loggedInUser.getId());
                    System.out.println("\n--- My Products ---");
                    if (myList.isEmpty()) System.out.println("You haven’t added any products yet.");
                    else
                        for (Product p : myList)
                            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory() + " | Qty: " + p.getQuantity() + " | ₹" + p.getPrice());
                    break;


                case 4:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    dao.updateProductQuantity(id, newQty);
                    break;

                case 5:
                    System.out.print("Enter Product ID to delete: ");
                    int delId = sc.nextInt();
                    dao.deleteProduct(delId);
                    break;

                case 6:
                    System.out.println(" Exiting... Thank you, " + loggedInUser.getUsername() + "!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
