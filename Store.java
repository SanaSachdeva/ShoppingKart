class Store {
    private Product[] products;
    private int productCount;

    Store(int size) {
        products = new Product[size];
        productCount = 0;
    }

    public void addProduct(Product p) {
        if (productCount < products.length) {
            products[productCount++] = p;
        }
    }

    public void displayProducts() {
        System.out.println("--- Available Products ---");
        for (int i = 0; i < productCount; i++) {
            products[i].displayInfo();
        }
    }

    public Product getProductById(int id) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;
    }
}
