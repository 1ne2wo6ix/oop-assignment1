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
        if (isFull() || findById(product.getId()) != null)  {
            return false;
        }
        products[size] = product;
        size++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (products[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    products[j] = products[j + 1];
                }
                size--;
                products[size] = null;
                return true;
            }
        }
        return false;
    }

    public Product findById(int id) {
        for (int i = 0; i < size; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;
    }

    public double averagePrice() {
        if (isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += products[i].getPrice();
        }
        return sum / size;
    }

    public Product[] getAvailableProducts() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (products[i].isAvailable()) {
                count++;
            }
        }
        Product[] result = new Product[count];
        int index = 0;
        for (int i = 0; i < size; i++) {
            if (products[i].isAvailable()) {
                result[index] = products[i];
                index++;
            }
        }
        return result;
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