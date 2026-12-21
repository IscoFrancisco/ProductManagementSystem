public class Product {
    // Private static variable for automatic ID generation
    private static int idGenerator = 1;

    // Private attributes
    private int id;
    private String name;
    private String category;
    private double price;

    // No-argument constructor
    public Product() {
        this.id = idGenerator++;
    }

    // Parameterized constructor
    public Product(String name, String category, double price) {
        this.id = idGenerator++;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Getters for all four attributes
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // Setters for name, category, and price (no setter for id)
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Overridden toString() method
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Category: " + category + ", Price: " + price;
    }
}