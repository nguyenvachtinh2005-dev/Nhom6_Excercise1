package shoppingcart.decorator;

public class InsuranceDecorator extends OrderDecorator {
    public InsuranceDecorator(Order order) { super(order); }
    @Override public long getTotalPrice() { return Math.addExact(super.getTotalPrice(), 50000L); }
}
