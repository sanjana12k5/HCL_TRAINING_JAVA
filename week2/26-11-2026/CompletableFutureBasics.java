import java.util.concurrent.CompletableFuture;

// 26 Nov 2026 - CompletableFuture basics

public class CompletableFutureBasics {

    static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        // runAsync: no result
        CompletableFuture<Void> log = CompletableFuture.runAsync(() ->
                System.out.println("Logging on " + Thread.currentThread().getName()));
        log.join();

        // supplyAsync: returns a result
        CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> {
            pause(500);
            return 1200;
        });

        // thenApply: transform the result
        CompletableFuture<Double> withGst = price.thenApply(p -> p * 1.18);

        // thenAccept: consume the result
        CompletableFuture<Void> printed = withGst.thenAccept(p ->
                System.out.printf("Price with GST: %.2f%n", p));
        printed.join();

        // thenRun: run after completion, no access to the result
        CompletableFuture.supplyAsync(() -> "done")
                .thenRun(() -> System.out.println("Pipeline finished"))
                .join();

        // exceptionally: handle errors
        int result = CompletableFuture.supplyAsync(() -> 10 / 0)
                .exceptionally(ex -> {
                    System.out.println("Error handled: " + ex.getCause());
                    return -1;
                })
                .join();
        System.out.println("Result after error: " + result);
    }
}
