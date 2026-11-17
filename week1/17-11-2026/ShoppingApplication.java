// 17 Nov 2026 - Smart Shopping bill using lambdas

interface Welcome {
    void show();
}

interface TotalBill {
    double total(double price, int quantity);
}

interface Gst {
    double tax(double amount);
}

interface Discount {
    double off(double amount);
}

interface FinalAmount {
    double pay(double amount);
}

public class ShoppingApplication {

    public static void main(String[] args) {
        Welcome welcome = () -> System.out.println("Welcome to Smart Shopping!");
        TotalBill totalBill = (price, qty) -> price * qty;
        Gst gst = amount -> amount * 0.18;
        Discount discount = amount -> amount >= 2000 ? amount * 0.10 : 0;
        FinalAmount finalAmount = amount -> amount + gst.tax(amount) - discount.off(amount);

        double price = 1250;
        int quantity = 3;

        welcome.show();
        double total = totalBill.total(price, quantity);

        System.out.println("------ BILL ------");
        System.out.printf("Price      : Rs. %.2f%n", price);
        System.out.printf("Quantity   : %d%n", quantity);
        System.out.printf("Total      : Rs. %.2f%n", total);
        System.out.printf("GST (18%%)  : Rs. %.2f%n", gst.tax(total));
        System.out.printf("Discount   : Rs. %.2f%n", discount.off(total));
        System.out.printf("Payable    : Rs. %.2f%n", finalAmount.pay(total));
    }
}
