package inventory.model;

public class Product {
    private int id;
    private String name;
    private String category;
    private int quantity;
    private double price;
    private int userId;
// the product already in data base
    public Product(int id, String name, String category, int quantity, double price, int userId) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.userId = userId;
    }
//  we can addd new data in database
    public Product(String name, String category, int quantity, double price, int userId) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.userId = userId;
    }
//getter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public int getUserId() { return userId; }
}
