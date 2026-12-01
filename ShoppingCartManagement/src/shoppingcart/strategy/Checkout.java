package shoppingcart.strategy;

import shoppingcart.decorator.Order;
public class Checkout {
    private Order order;
    private DiscountStrategy strategy;
    public Checkout(Order order) {
        this.order = java.util.Objects.requireNonNull(order);
        this.strategy = new NoDiscount();
    }
    public void setStrategy(DiscountStrategy strategy) { this.strategy = java.util.Objects.requireNonNull(strategy); }
    public long calculateFinalPrice() { return Math.max(0, strategy.applyDiscount(order.getTotalPrice())); }
}
