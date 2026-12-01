package shoppingcart.decorator;

public abstract class OrderDecorator implements Order {
    protected Order order;
    public OrderDecorator(Order order) { this.order = java.util.Objects.requireNonNull(order); }
    @Override public long getTotalPrice() { return order.getTotalPrice(); }
}
