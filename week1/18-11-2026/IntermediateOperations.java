import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// 18 Nov 2026 - Stream intermediate operations

public class IntermediateOperations {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(8, 3, 15, 3, 42, 7, 8, 21, 16, 10);
        List<String> names = Arrays.asList("ravi", "anitha", "kiran", "meena", "arjun", "kiran");

        System.out.println("filter (even): "
                + numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList()));

        System.out.println("map (x10): "
                + numbers.stream().map(n -> n * 10).collect(Collectors.toList()));

        System.out.println("sorted: "
                + numbers.stream().sorted().collect(Collectors.toList()));

        System.out.println("distinct: "
                + numbers.stream().distinct().collect(Collectors.toList()));

        System.out.println("limit(3): "
                + numbers.stream().limit(3).collect(Collectors.toList()));

        System.out.println("skip(7): "
                + numbers.stream().skip(7).collect(Collectors.toList()));

        System.out.println("names upper + distinct + sorted: "
                + names.stream()
                        .map(String::toUpperCase)
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList()));

        System.out.println("peek (debug each step):");
        List<Integer> result = numbers.stream()
                .filter(n -> n > 10)
                .peek(n -> System.out.println("  passed filter: " + n))
                .map(n -> n * 2)
                .collect(Collectors.toList());
        System.out.println("result: " + result);
    }
}
