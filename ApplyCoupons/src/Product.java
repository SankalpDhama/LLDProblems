public class Product implements IProduct {
    ProductType type;
    String name;
    protected double price;

    Product(ProductType type, String name, double price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
