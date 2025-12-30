abstract class Product {
    protected int id;
    protected String name;
    protected double price;
    protected int quantity;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = 1;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity() {
        quantity++;
    }

    public void decreaseQuantity() {
        if (quantity > 0)
            quantity--;
    }

    public abstract double calculatePrice();

    public void displayInfo() {
        System.out.println(id + " | " + name + " | Price: $" + price);
    }
}
