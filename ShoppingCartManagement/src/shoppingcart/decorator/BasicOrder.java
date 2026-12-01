package shoppingcart.decorator;

import shoppingcart.iterator.ShoppingCart;
public class BasicOrder implements Order {
    private ShoppingCart cart;
    public BasicOrder(ShoppingCart cart) { this.cart = java.util.Objects.requireNonNull(cart); }
    @Override public long getTotalPrice() { return cart.getTotalPrice(); }
}
