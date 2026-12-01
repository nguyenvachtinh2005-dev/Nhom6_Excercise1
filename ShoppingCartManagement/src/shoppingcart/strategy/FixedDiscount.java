package shoppingcart.strategy;

public class FixedDiscount implements DiscountStrategy {
    private long amount;
    private long minTotal;
    public FixedDiscount(long amount, long minTotal) {
        if (amount < 0 || minTotal < 0) throw new IllegalArgumentException("Invalid discount");
        this.amount = amount;
        this.minTotal = minTotal;
    }
    @Override public long applyDiscount(long total) {
        return total >= minTotal ? Math.max(0, total - amount) : total;
    }
}
