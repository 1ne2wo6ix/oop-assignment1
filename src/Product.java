public class Product {
    private static int nextId = 1;
    private final int id;
    private String name;
    private double price;
    private int quantity;
    private boolean active;

    public Product(String name, double price, int quantity) {
        validateName(name);
        validatePrice(price);
        if (quantity < 0){
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.active = true;
    }

    public Product(String name, double price) {
        this(name, price, 0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isActive() {
        return active;
    }

    private static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }

    private static void validatePrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be a positive number");
        }
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public void setPrice(double price) {
        validatePrice(price);
        this.price = price;
    }
}