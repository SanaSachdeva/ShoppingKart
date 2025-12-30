import java.util.Scanner;

public class ShoppingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Store store = new Store(10);
        Cart cart = new Cart(10);

        // Add some products to store
        store.addProduct(new Electronics(1, "Laptop", 800));
        store.addProduct(new Electronics(2, "Smartphone", 500));
        store.addProduct(new Grocery(3, "Milk", 2));
        store.addProduct(new Grocery(4, "Bread", 1.5));
        store.addProduct(new Clothing(5, "T-Shirt", 20));
        store.addProduct(new Clothing(6, "Jeans", 40));

        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Online Shopping Cart ---");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = 0;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear buffer
                continue;
            }

            switch (choice) {
                case 1:
                    store.displayProducts();
                    break;
                case 2:
                    System.out.print("Enter product ID to add: ");
                    int addId = sc.nextInt();
                    Product addProduct = store.getProductById(addId);
                    if (addProduct != null) {
                        cart.addProduct(addProduct);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter product ID to remove: ");
                    int removeId = sc.nextInt();
                    cart.removeProduct(removeId);
                    break;
                case 4:
                    cart.viewCart();
                    break;
                case 5:
                    double total = cart.checkout();
                    System.out.println("Total Amount: $" + total);
                    break;
                case 6:
                    exit = true;
                    System.out.println("Thank you for shopping!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
