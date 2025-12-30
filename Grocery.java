class Grocery extends Product {

    Grocery(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculatePrice() {
        return price - price * 0.05; 
    }
}
