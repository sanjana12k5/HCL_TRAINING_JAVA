import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

// 19 Nov 2026 - Optional

public class OptionalExample {

    static Map<Integer, String> users = new HashMap<>();

    static Optional<String> findUser(int id) {
        return Optional.ofNullable(users.get(id));
    }

    public static void main(String[] args) {
        users.put(1, "ravi@example.com");
        users.put(2, "sneha@example.com");

        Optional<String> found = findUser(1);
        Optional<String> missing = findUser(9);

        System.out.println("isPresent (1): " + found.isPresent());
        System.out.println("isEmpty (9): " + missing.isEmpty());

        found.ifPresent(email -> System.out.println("Found: " + email));
        missing.ifPresentOrElse(
                email -> System.out.println("Found: " + email),
                () -> System.out.println("User 9 not found"));

        System.out.println("orElse: " + missing.orElse("guest@example.com"));
        System.out.println("orElseGet: " + missing.orElseGet(() -> "generated@example.com"));

        String domain = found.map(e -> e.substring(e.indexOf('@') + 1)).orElse("unknown");
        System.out.println("map -> domain: " + domain);

        boolean isExample = found.filter(e -> e.endsWith("example.com")).isPresent();
        System.out.println("filter -> example.com? " + isExample);

        try {
            missing.orElseThrow(() -> new IllegalArgumentException("No user with id 9"));
        } catch (IllegalArgumentException ex) {
            System.out.println("orElseThrow: " + ex.getMessage());
        }
    }
}
