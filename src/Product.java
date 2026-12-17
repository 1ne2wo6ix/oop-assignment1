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

    public void sell(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (!active) {
            throw new IllegalArgumentException("Product is discontinued");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException("Not enough items in stock");
        }
        quantity -= amount;
    }

    public void restock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (!active) {
            throw new IllegalArgumentException("Product is discontinued");
        }
        if (amount > Integer.MAX_VALUE - quantity) {
            throw new IllegalArgumentException("Quantity would be too large");
        }
        quantity += amount;
    }

    public void applyDiscount(double percent) {
        if (!(percent >= 0 && percent < 100)) {
            throw new IllegalArgumentException("Discount must be from 0 to less than 100");
        }
        setPrice(price * (100 - percent) / 100);
    }

    public void discontinue() {
        active = false;
    }

    public boolean isAvailable() {
        return active && quantity > 0;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price
                + ", quantity=" + quantity + ", active=" + active + "}";
    }
}