package shoppingcart;

import shoppingcart.composite.*;
import shoppingcart.iterator.*;
import shoppingcart.decorator.*;
import shoppingcart.strategy.*;
import java.text.NumberFormat;
import java.util.Locale;
public class Main {
    public static void main(String[] args) {
        Product book = new Product("Sách Design Patterns", 300000);
        Product pen = new Product("Bút ký", 50000);
        Combo combo = new Combo("Combo Sinh Viên");
        combo.addItem(new Product("Tai nghe", 400000));
        combo.addItem(new Product("Chuột", 200000));
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(book);
        cart.addItem(pen);
        cart.addItem(combo);
        NumberFormat format = NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN"));
        System.out.println("=== GIỎ HÀNG ===");
        CartIterator iterator = cart.createIterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            System.out.println(item.getName() + ": " + format.format(item.getPrice()) + " VNĐ");
        }
        System.out.println("Tổng tiền gốc: " + format.format(cart.getTotalPrice()) + " VNĐ");
        Order order = new BasicOrder(cart);
        order = new GiftWrapDecorator(order);
        order = new ExpressDeliveryDecorator(order);
        System.out.println("Gói quà: +20.000 VNĐ");
        System.out.println("Giao hỏa tốc: +30.000 VNĐ");
        System.out.println("Tổng tiền sau dịch vụ: " + format.format(order.getTotalPrice()) + " VNĐ");
        Checkout checkout = new Checkout(order);
        checkout.setStrategy(new PercentageDiscount(10));
        System.out.println("Thanh toán (giảm 10%): " + format.format(checkout.calculateFinalPrice()) + " VNĐ");
        checkout.setStrategy(new FixedDiscount(150000, 500000));
        System.out.println("Thanh toán (giảm 150.000): " + format.format(checkout.calculateFinalPrice()) + " VNĐ");
    }
}
