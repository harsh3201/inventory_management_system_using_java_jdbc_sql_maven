package inventory;

import inventory.dao.ProductDAO;
import inventory.dao.UserDAO;
import inventory.model.Product;
import inventory.model.User;

import java.util.List;

public class InventoryTest {
    public static void main(String[] args) {
        ProductDAO productDAO = new ProductDAO();
        UserDAO userDAO = new UserDAO();

        System.out.println("=== TESTING INVENTORY SYSTEM ===");

        // Step 1: Test Login
        System.out.println("\n--- Testing Login ---");
        User loggedInUser = userDAO.login("admin", "admin123");  // Use existing DB user

        if (loggedInUser == null) {
            System.out.println(" Login failed. Please check credentials.");
            return;
        } else {
            System.out.println(" Logged in as: " + loggedInUser.getUsername() + " (" + loggedInUser.getRole() + ")");
        }

        // Step 2: Add a Product for the Logged-in User
        System.out.println("\n--- Testing Add Product ---");
        Product product = new Product("Smartphone", "Electronics", 15, 25000.0, loggedInUser.getId());
        productDAO.addProduct(product);

        // Step 3: Retrieve All Products
        System.out.println("\n--- Product List (All) ---");
        List<Product> allProducts = productDAO.getAllProducts();
        for (Product p : allProducts) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory() +
                    " | Qty: " + p.getQuantity() + " | ₹" + p.getPrice());
        }

        // Step 4: Retrieve Only This User’s Products
        System.out.println("\n--- My Products (" + loggedInUser.getUsername() + ") ---");
        List<Product> myProducts = productDAO.getProductsByUser(loggedInUser.getId());
        for (Product p : myProducts) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory() +
                    " | Qty: " + p.getQuantity() + " | ₹" + p.getPrice());
        }

        // Step 5: Update Quantity
        if (!myProducts.isEmpty()) {
            int firstId = myProducts.get(0).getId();
            System.out.println("\n--- Updating Quantity for Product ID " + firstId + " ---");
            productDAO.updateProductQuantity(firstId, 20);
        }

        // Step 6: Delete Product
        if (!myProducts.isEmpty()) {
            int lastId = myProducts.get(myProducts.size() - 1).getId();
            System.out.println("\n--- Deleting Product ID " + lastId + " ---");
            productDAO.deleteProduct(lastId);
        }

        System.out.println("\n✅ All tests executed successfully!");
    }
}
