package shoppingcart.composite;

public class Product implements CartItem {
    private String name;
    private long price;
    public Product(String name, long price) {
        if (price < 0) throw new IllegalArgumentException("Negative price");
        this.name = java.util.Objects.requireNonNull(name);
        this.price = price;
    }
    @Override public String getName() { return name; }
    @Override public long getPrice() { return price; }
}
