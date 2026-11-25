import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// 25 Nov 2026 - Runnable vs Callable, ExecutorService and Future

public class StudentMarks {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int[][] marks = {
                {78, 85, 92},
                {55, 61, 70},
                {90, 95, 88}
        };
        String[] students = {"Ravi", "Sneha", "Arjun"};

        ExecutorService pool = Executors.newFixedThreadPool(3);

        // Runnable: performs an action, returns nothing
        Runnable header = () -> System.out.println("Result processing on " + Thread.currentThread().getName());
        pool.submit(header).get();

        // Callable: returns a value, can throw checked exceptions
        List<Future<String>> results = new ArrayList<>();
        for (int i = 0; i < students.length; i++) {
            final int idx = i;
            Callable<String> job = () -> {
                int total = 0;
                for (int m : marks[idx]) {
                    total += m;
                }
                double pct = total / 3.0;
                Thread.sleep(300);
                return String.format("%s: total=%d, percentage=%.2f%% (%s)",
                        students[idx], total, pct, Thread.currentThread().getName());
            };
            results.add(pool.submit(job));
        }

        for (Future<String> f : results) {
            System.out.println(f.get()); // get() blocks until the result is ready
        }

        pool.shutdown();
        System.out.println("Pool shut down: " + pool.isShutdown());
    }
}
