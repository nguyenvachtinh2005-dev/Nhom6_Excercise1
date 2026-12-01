package shoppingcart.decorator;

public class GiftWrapDecorator extends OrderDecorator {
    public GiftWrapDecorator(Order order) { super(order); }
    @Override public long getTotalPrice() { return Math.addExact(super.getTotalPrice(), 20000L); }
}
