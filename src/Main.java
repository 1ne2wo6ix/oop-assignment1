public class Main {
    public static void main(String[] args) {
        Store store = new Store(4);
        System.out.println("=== Empty store ===");
        store.printAll();
        System.out.println("Is empty: " + store.isEmpty());
        System.out.println("Average price: " + store.averagePrice());

        System.out.println("\n=== Adding products ===");
        Product laptop = new Product("Laptop", 400000, 5);
        Product phone = new Product("Phone", 250000, 10);
        Product mouse = new Product("Mouse", 10000, 3);
        Product cable = new Product("Cable", 2000);
        store.add(laptop);
        store.add(phone);
        store.add(mouse);
        store.add(cable);
        store.printAll();
        System.out.println("Size: " + store.getSize());

        System.out.println("\n=== Full store ===");
        System.out.println("Is full: " + store.isFull());
        System.out.println("Tablet added: " + store.add(new Product("Tablet", 180000, 2)));

        System.out.println("\n=== Getters and setters ===");
        System.out.println("ID: " + phone.getId() + ", name: " + phone.getName()
                + ", price: " + phone.getPrice() + ", quantity: " + phone.getQuantity());
        phone.setName("Smartphone");
        phone.setPrice(240000);
        System.out.println("After setters: " + phone);

        System.out.println("\n=== Behaviour methods ===");
        laptop.sell(2);
        System.out.println("After sell(2): " + laptop);
        cable.restock(20);
        System.out.println("After restock(20): " + cable);
        phone.applyDiscount(10);
        System.out.println("After applyDiscount(10): " + phone);
        System.out.println("Mouse available: " + mouse.isAvailable());
        mouse.discontinue();
        System.out.println("After discontinue(): " + mouse);
        System.out.println("Mouse active: " + mouse.isActive()
                + ", available: " + mouse.isAvailable());

        System.out.println("\n=== Statistics and filter ===");
        System.out.println("Average price: " + store.averagePrice());
        System.out.println("Available products:");
        for (Product p : store.getAvailableProducts()) {
            System.out.println(p);
        }

        System.out.println("\n=== Search by ID ===");
        System.out.println("Find " + laptop.getId() + ": " + store.findById(laptop.getId()));
        System.out.println("Find 999: " + store.findById(999));

        System.out.println("\n=== Remove by ID ===");
        System.out.println("Remove " + mouse.getId() + ": " + store.removeById(mouse.getId()));
        System.out.println("Remove 999: " + store.removeById(999));
        store.printAll();

        System.out.println("\n=== Validation ===");
        try {
            new Product("Broken", -100, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            laptop.sell(1000);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("The program is still running.");
    }
}