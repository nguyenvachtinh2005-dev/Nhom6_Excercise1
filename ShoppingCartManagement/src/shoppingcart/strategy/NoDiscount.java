package shoppingcart.strategy;

public class NoDiscount implements DiscountStrategy {
    @Override public long applyDiscount(long total) { return total; }
}
