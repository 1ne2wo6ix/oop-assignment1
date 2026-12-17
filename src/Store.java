public class Store {
    private final Product[] products;
    private int size;

    public Store(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        products = new Product[capacity];
        size = 0;
    }

    public boolean add(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (isFull()) {
            return false;
        }
        products[size] = product;
        size++;
        return true;
    }

    public int getSize() {
        return size;
    }

    public boolean isFull() {
        return size == products.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("The store is empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(products[i]);
        }
    }
}