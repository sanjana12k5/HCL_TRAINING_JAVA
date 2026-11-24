import java.util.Arrays;
import java.util.List;

// 24 Nov 2026 - Shopping application with @FunctionalInterface

@FunctionalInterface
interface WelcomeMessage {
    void display(String customer);
}

@FunctionalInterface
interface LineTotal {
    double compute(double price, int quantity);
}

@FunctionalInterface
interface TaxCalculator {
    double tax(double amount);
}

@FunctionalInterface
interface DiscountRule {
    double discount(double amount);
}

class CartItem {
    String name;
    double price;
    int quantity;

    CartItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

public class ShoppingApp {

    public static void main(String[] args) {
        WelcomeMessage welcome = c -> System.out.println("Hi " + c + ", welcome to the Shopping Application");
        LineTotal lineTotal = (p, q) -> p * q;
        TaxCalculator gst = a -> a * 0.18;
        DiscountRule discount = a -> a > 5000 ? a * 0.15 : a > 2000 ? a * 0.05 : 0;

        List<CartItem> cart = Arrays.asList(
                new CartItem("Headphones", 1999, 1),
                new CartItem("Notebook", 60, 10),
                new CartItem("Backpack", 1450, 2));

        welcome.display("Sai");
        double subtotal = 0;
        for (CartItem item : cart) {
            double line = lineTotal.compute(item.price, item.quantity);
            System.out.printf("%-12s %2d x %8.2f = %9.2f%n", item.name, item.quantity, item.price, line);
            subtotal += line;
        }

        double tax = gst.tax(subtotal);
        double off = discount.discount(subtotal);
        System.out.printf("Subtotal: %.2f%nGST: %.2f%nDiscount: %.2f%nTotal: %.2f%n",
                subtotal, tax, off, subtotal + tax - off);
    }
}
