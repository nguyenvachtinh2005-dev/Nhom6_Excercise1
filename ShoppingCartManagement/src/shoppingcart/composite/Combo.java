package shoppingcart.composite;

import java.util.*;
public class Combo implements CartItem {
    private String name;
    private List<CartItem> items = new ArrayList<>();
    public Combo(String name) { this.name = Objects.requireNonNull(name); }
    public void addItem(CartItem item) {
        Objects.requireNonNull(item);
        // Reject cycles and reuse of the same node within this tree.
        Set<CartItem> existing = Collections.newSetFromMap(new IdentityHashMap<>());
        java.util.Deque<CartItem> pending = new ArrayDeque<>();
        pending.push(this);
        while (!pending.isEmpty()) {
            CartItem node = pending.pop();
            if (existing.add(node) && node instanceof Combo) {
                pending.addAll(((Combo) node).items);
            }
        }
        pending.push(item);
        while (!pending.isEmpty()) {
            CartItem node = pending.pop();
            if (!existing.add(node)) throw new IllegalArgumentException("Repeated or cyclic CartItem");
            if (node instanceof Combo) pending.addAll(((Combo) node).items);
        }
        items.add(item);
    }
    public void removeItem(CartItem item) { items.remove(item); }
    @Override public String getName() { return name; }
    @Override public long getPrice() {
        long total = 0;
        for (CartItem item : items) total = Math.addExact(total, item.getPrice());
        return total;
    }
}
