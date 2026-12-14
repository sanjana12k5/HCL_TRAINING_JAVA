import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

// 14 Dec 2026 - Mutable vs immutable collections

public class MutableImmutable {

    static void tryAdd(String label, List<String> list) {
        try {
            list.add("NewItem");
            System.out.println(label + ": add worked -> " + list);
        } catch (UnsupportedOperationException e) {
            System.out.println(label + ": cannot modify (UnsupportedOperationException)");
        }
    }

    public static void main(String[] args) {
        // Mutable
        List<String> mutable = new ArrayList<>(List.of("Java", "Spring"));
        tryAdd("ArrayList", mutable);

        // Immutable factory methods (Java 9+)
        List<String> immutable = List.of("Java", "Spring");
        tryAdd("List.of", immutable);

        // Unmodifiable view: read-only wrapper, but changes to the original show through
        List<String> original = new ArrayList<>(List.of("A", "B"));
        List<String> view = Collections.unmodifiableList(original);
        tryAdd("unmodifiableList", view);
        original.add("C");
        System.out.println("View after changing original: " + view);

        // True copy (Java 10+): not affected by later changes
        List<String> copy = List.copyOf(original);
        original.add("D");
        System.out.println("Original: " + original + " | copyOf: " + copy);

        // Arrays.asList: fixed size, but set() works
        List<String> fixed = java.util.Arrays.asList("X", "Y");
        fixed.set(0, "Z");
        System.out.println("Arrays.asList after set: " + fixed);
        tryAdd("Arrays.asList", fixed);

        Map<String, Integer> scores = Map.of("Ravi", 90, "Sneha", 85);
        try {
            scores.put("Arjun", 80);
        } catch (UnsupportedOperationException e) {
            System.out.println("Map.of: cannot modify");
        }

        // Immutable class: final class, final fields, no setters
        final class Point {
            private final int x;
            private final int y;
            Point(int x, int y) { this.x = x; this.y = y; }
            Point moveX(int dx) { return new Point(x + dx, y); }
            public String toString() { return "(" + x + "," + y + ")"; }
        }
        Point p = new Point(1, 2);
        Point moved = p.moveX(5);
        System.out.println("Original point " + p + ", new point " + moved);
    }
}
