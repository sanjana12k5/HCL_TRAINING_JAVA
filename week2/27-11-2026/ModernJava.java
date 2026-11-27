import java.util.List;

// 27 Nov 2026 - Modern Java syntax: var, text blocks, records, switch expressions,
// pattern matching for instanceof, sealed interfaces (Java 17+)

record Student(String name, int marks) {
    Student {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("marks must be 0-100");
        }
    }

    String grade() {
        return switch (marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            default -> "D";
        };
    }
}

sealed interface Shape permits Circle, Rectangle {}

record Circle(double radius) implements Shape {}

record Rectangle(double width, double height) implements Shape {}

public class ModernJava {

    static double area(Shape s) {
        if (s instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        } else if (s instanceof Rectangle r) {
            return r.width() * r.height();
        }
        throw new IllegalStateException();
    }

    public static void main(String[] args) {
        // var: local type inference
        var name = "Trainee";
        var count = 3;
        var students = List.of(new Student("Ravi", 92), new Student("Sneha", 78), new Student("Arjun", 85));
        System.out.println(name + " has " + count + " students");

        // records: auto constructor, getters, equals, hashCode, toString
        for (var s : students) {
            System.out.println(s + " -> grade " + s.grade());
        }

        // switch expression with yield
        var day = "SAT";
        var type = switch (day) {
            case "SAT", "SUN" -> "Weekend";
            default -> {
                String t = "Weekday";
                yield t;
            }
        };
        System.out.println(day + " is a " + type);

        // text block
        String json = """
                {
                  "name": "Ravi",
                  "course": "Java Full Stack"
                }
                """;
        System.out.println(json);

        // sealed types + pattern matching
        List<Shape> shapes = List.of(new Circle(2), new Rectangle(3, 4));
        for (Shape s : shapes) {
            System.out.printf("%s area = %.2f%n", s, area(s));
        }
    }
}
