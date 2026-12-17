public class ProductTest {
    public static void main(String[] args) {
        System.out.println("--- Normal cases ---");
        Product p = new Product("Phone", 1000, 10);
        p.sell(3);
        check("sell reduces quantity", p.getQuantity() == 7);
        p.restock(5);
        check("restock increases quantity", p.getQuantity() == 12);
        p.applyDiscount(20);
        check("20% discount changes 1000 to 800", p.getPrice() == 800);

        Store store = new Store(2);
        Product a = new Product("A", 100, 1);
        Product b = new Product("B", 300, 1);
        store.add(a);
        store.add(b);
        check("findById returns the right product", store.findById(b.getId()) == b);
        check("average price of 100 and 300 is 200", store.averagePrice() == 200);
        check("removeById removes the product",
                store.removeById(a.getId()) && store.findById(a.getId()) == null);

        System.out.println("--- Boundary cases ---");
        Product zero = new Product("Zero", 50);
        check("quantity 0 is accepted and not available",
                zero.getQuantity() == 0 && !zero.isAvailable());
        Product last = new Product("Last", 50, 4);
        last.sell(4);
        check("selling the whole stock leaves 0", last.getQuantity() == 0);
        Store full = new Store(1);
        full.add(new Product("One", 10, 1));
        check("full store does not accept a product",
                full.isFull() && !full.add(new Product("Two", 10, 1)));
        Store empty = new Store(3);
        check("empty store has average price 0", empty.isEmpty() && empty.averagePrice() == 0);
        Product same = new Product("Same", 500, 1);
        same.applyDiscount(0);
        check("0% discount keeps the price", same.getPrice() == 500);

        System.out.println("--- Invalid cases ---");
        try {
            new Product("   ", 100, 1);
            check("empty name is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty name is rejected", true);
        }
        try {
            new Product("Bad", -1, 1);
            check("price -1 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("price -1 is rejected", true);
        }
        try {
            new Product("Few", 100, 2).sell(3);
            check("selling more than in stock is rejected", false);
        } catch (IllegalArgumentException e) {
            check("selling more than in stock is rejected", true);
        }
        try {
            new Product("Sale", 100, 2).applyDiscount(150);
            check("150% discount is rejected", false);
        } catch (IllegalArgumentException e) {
            check("150% discount is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}