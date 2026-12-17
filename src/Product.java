public class Product {
    private static int nextId = 1;
    private final int id;
    private String name;
    private double price;
    private int quantity;
    private boolean active;

    public Product(String name, double price, int quantity) {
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
}