package shoppingcart.iterator;

import java.util.*;
import shoppingcart.composite.CartItem;
public class ShoppingCart implements CartAggregate {
    private List<CartItem> items = new ArrayList<>();
    public void addItem(CartItem item) { items.add(Objects.requireNonNull(item)); }
    public void removeItem(CartItem item) { items.remove(item); }
    public long getTotalPrice() {
        long total = 0;
        CartIterator iterator = createIterator();
        while (iterator.hasNext()) total = Math.addExact(total, iterator.next().getPrice());
        return total;
    }
    @Override public CartIterator createIterator() { return new ShoppingCartIterator(items); }
}
