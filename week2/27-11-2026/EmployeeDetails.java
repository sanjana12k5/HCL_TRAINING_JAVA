import java.util.concurrent.CompletableFuture;

// 27 Nov 2026 - CompletableFuture chaining: thenCompose, thenCombine, allOf

public class EmployeeDetails {

    static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static CompletableFuture<String> fetchEmployee(int id) {
        return CompletableFuture.supplyAsync(() -> {
            pause(400);
            return "Employee-" + id;
        });
    }

    static CompletableFuture<String> fetchDepartment(String employee) {
        return CompletableFuture.supplyAsync(() -> {
            pause(300);
            return employee + " works in IT";
        });
    }

    static CompletableFuture<Double> fetchBaseSalary(int id) {
        return CompletableFuture.supplyAsync(() -> {
            pause(500);
            return 60000.0;
        });
    }

    static CompletableFuture<Double> fetchBonus(int id) {
        return CompletableFuture.supplyAsync(() -> {
            pause(200);
            return 7500.0;
        });
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        // thenCompose: second call depends on the first
        String dept = fetchEmployee(7).thenCompose(EmployeeDetails::fetchDepartment).join();
        System.out.println(dept);

        // thenCombine: two independent calls, merged
        double total = fetchBaseSalary(7).thenCombine(fetchBonus(7), Double::sum).join();
        System.out.println("Total pay: " + total);

        // allOf: wait for several futures
        CompletableFuture<String> a = fetchEmployee(1);
        CompletableFuture<String> b = fetchEmployee(2);
        CompletableFuture<String> c = fetchEmployee(3);
        CompletableFuture.allOf(a, b, c).join();
        System.out.println("All fetched: " + a.join() + ", " + b.join() + ", " + c.join());

        // anyOf: first one to finish
        Object first = CompletableFuture.anyOf(fetchBonus(1), fetchBaseSalary(1)).join();
        System.out.println("First finished: " + first);

        System.out.println("Elapsed: " + (System.currentTimeMillis() - start) + " ms");
    }
}
