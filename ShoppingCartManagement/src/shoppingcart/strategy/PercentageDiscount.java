package shoppingcart.strategy;

public class PercentageDiscount implements DiscountStrategy {
    private int percent;
    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("Invalid percent");
        this.percent = percent;
    }
    @Override public long applyDiscount(long total) {
        // Round down the discount to a whole VND, without overflow.
        long discount = (total / 100) * percent + (total % 100) * percent / 100;
        return total - discount;
    }
}
