package shoppingcart.decorator;

public class ExpressDeliveryDecorator extends OrderDecorator {
    public ExpressDeliveryDecorator(Order order) { super(order); }
    @Override public long getTotalPrice() { return Math.addExact(super.getTotalPrice(), 30000L); }
}
