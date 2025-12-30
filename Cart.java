class Cart {
    private Product[] items;
    private int itemCount;

    Cart(int size) {
        items = new Product[size];
        itemCount = 0;
    }

    public void addProduct(Product p) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == p.getId()) {
                items[i].increaseQuantity();
                System.out.println(p.getName() + " quantity increased in cart.");
                return;
            }
        }

        if (itemCount < items.length) {
            items[itemCount++] = p;
            System.out.println(p.getName() + " added to cart.");
        } else {
            System.out.println("Cart is full!");
        }
    }

    public void removeProduct(int id) {
        boolean found = false;
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                found = true;
                items[i].decreaseQuantity();
                System.out.println(items[i].getName() + " quantity decreased.");
                if (items[i].getQuantity() == 0) {
                    for (int j = i; j < itemCount - 1; j++) {
                        items[j] = items[j + 1];
                    }
                    itemCount--;
                }
                break;
            }
        }
        if (!found)
            System.out.println("Product not found in cart.");
    }

    public void viewCart() {
        if (itemCount == 0) {
            System.out.println("Cart is empty!");
            return;
        }
        System.out.println("--- Cart Items ---");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getName() + " | Quantity: " + items[i].getQuantity() + " | Price: $" + items[i].calculatePrice());
        }
    }

    public double checkout() {
        double total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].calculatePrice() * items[i].getQuantity();
        }
        return total;
    }
}
