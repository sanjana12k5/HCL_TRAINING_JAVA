import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// 18 Nov 2026 - E-commerce order management using streams

class Order {
    int id;
    String customer;
    String category;
    double amount;
    String status;
    String city;

    Order(int id, String customer, String category, double amount, String status, String city) {
        this.id = id;
        this.customer = customer;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getCity() { return city; }

    @Override
    public String toString() {
        return "#" + id + " " + customer + " | " + category + " | Rs." + amount + " | " + status + " | " + city;
    }
}

public class ECommerceOrders {

    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(101, "Ravi", "Electronics", 45000, "DELIVERED", "Hyderabad"),
                new Order(102, "Sneha", "Fashion", 2500, "PENDING", "Vijayawada"),
                new Order(103, "Arjun", "Electronics", 18000, "SHIPPED", "Hyderabad"),
                new Order(104, "Meena", "Books", 900, "DELIVERED", "Guntur"),
                new Order(105, "Kiran", "Fashion", 4200, "CANCELLED", "Vijayawada"),
                new Order(106, "Divya", "Books", 1500, "PENDING", "Hyderabad"));

        System.out.println("Delivered orders:");
        orders.stream().filter(o -> o.getStatus().equals("DELIVERED")).forEach(System.out::println);

        System.out.println("\nOrders above Rs.3000, highest first:");
        orders.stream()
                .filter(o -> o.getAmount() > 3000)
                .sorted(Comparator.comparing(Order::getAmount).reversed())
                .forEach(System.out::println);

        Map<String, Long> byStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));
        System.out.println("\nCount by status: " + byStatus);

        Map<String, Double> revenueByCategory = orders.stream()
                .filter(o -> !o.getStatus().equals("CANCELLED"))
                .collect(Collectors.groupingBy(Order::getCategory, Collectors.summingDouble(Order::getAmount)));
        System.out.println("Revenue by category: " + revenueByCategory);

        Map<String, List<Integer>> idsByCity = orders.stream()
                .collect(Collectors.groupingBy(Order::getCity,
                        Collectors.mapping(o -> o.id, Collectors.toList())));
        System.out.println("Order IDs by city: " + idsByCity);
    }
}
