package shoppingcart.iterator;

import java.util.*;
import shoppingcart.composite.CartItem;
public class ShoppingCartIterator implements CartIterator {
    private List<CartItem> items;
    private int position = 0;
    public ShoppingCartIterator(List<CartItem> items) { this.items = new ArrayList<>(items); }
    @Override public boolean hasNext() { return position < items.size(); }
    @Override public CartItem next() {
        if (!hasNext()) throw new NoSuchElementException();
        return items.get(position++);
    }
}
