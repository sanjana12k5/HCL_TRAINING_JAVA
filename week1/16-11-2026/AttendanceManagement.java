import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// 16 Nov 2026 - Functional Interfaces and Lambdas
// Task: Print employees whose attendance is 75% or more.

@FunctionalInterface
interface AttendanceChecker {
    boolean isEligible(int percentage);
}

public class AttendanceManagement {

    public static void main(String[] args) {
        List<Integer> attendance = Arrays.asList(92, 48, 76, 30, 100, 74, 85);

        // 1. Using an anonymous class
        System.out.println("--- Anonymous class ---");
        AttendanceChecker anon = new AttendanceChecker() {
            @Override
            public boolean isEligible(int percentage) {
                return percentage >= 75;
            }
        };
        for (int a : attendance) {
            if (anon.isEligible(a)) {
                System.out.println(a + "%");
            }
        }

        // 2. Using a lambda with the custom interface
        System.out.println("--- Lambda ---");
        AttendanceChecker lambda = p -> p >= 75;
        attendance.forEach(a -> {
            if (lambda.isEligible(a)) {
                System.out.println(a + "%");
            }
        });

        // 3. Using built-in functional interfaces
        System.out.println("--- Built-in interfaces ---");
        Predicate<Integer> eligible = a -> a >= 75;
        Function<Integer, String> grade = a -> a >= 90 ? "Excellent" : a >= 75 ? "Good" : "Low";
        Consumer<Integer> printer = a -> System.out.println(a + "% -> " + grade.apply(a));
        Supplier<String> header = () -> "Eligible employees:";

        System.out.println(header.get());
        attendance.stream().filter(eligible).forEach(printer);

        long notEligible = attendance.stream().filter(eligible.negate()).count();
        System.out.println("Not eligible count: " + notEligible);
    }
}
