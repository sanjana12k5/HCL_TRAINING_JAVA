import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// 18 Nov 2026 - Stream terminal operations

public class TerminalOperations {

    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(67, 89, 45, 92, 78, 55, 81);

        System.out.println("count: " + marks.stream().count());
        System.out.println("min: " + marks.stream().min(Integer::compare).get());
        System.out.println("max: " + marks.stream().max(Integer::compare).get());
        System.out.println("sum: " + marks.stream().mapToInt(Integer::intValue).sum());
        System.out.println("average: " + marks.stream().mapToInt(Integer::intValue).average().orElse(0));

        System.out.println("anyMatch > 90: " + marks.stream().anyMatch(m -> m > 90));
        System.out.println("allMatch >= 40: " + marks.stream().allMatch(m -> m >= 40));
        System.out.println("noneMatch == 100: " + marks.stream().noneMatch(m -> m == 100));

        Optional<Integer> firstAbove80 = marks.stream().filter(m -> m > 80).findFirst();
        System.out.println("findFirst > 80: " + firstAbove80.orElse(-1));

        int total = marks.stream().reduce(0, Integer::sum);
        System.out.println("reduce total: " + total);

        String joined = marks.stream().map(String::valueOf).collect(Collectors.joining(", ", "[", "]"));
        System.out.println("joining: " + joined);

        System.out.print("forEach: ");
        marks.stream().sorted().forEach(m -> System.out.print(m + " "));
        System.out.println();
    }
}
