import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

// 17 Nov 2026 - Custom functional interfaces and BiFunction

@FunctionalInterface
interface Greeter {
    void greet();
}

@FunctionalInterface
interface Adder {
    int add(int a, int b);
}

@FunctionalInterface
interface EvenChecker {
    boolean isEven(int n);
}

public class LambdaBasics {

    public static void main(String[] args) {
        Greeter greeter = () -> System.out.println("Welcome to Java lambdas");
        greeter.greet();

        Consumer<String> hello = name -> System.out.println("Hello, " + name);
        hello.accept("Trainee");

        Adder adder = (a, b) -> a + b;
        System.out.println("Sum: " + adder.add(12, 30));

        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        System.out.println("Product: " + multiply.apply(6, 7));

        EvenChecker checker = n -> n % 2 == 0;
        System.out.println("Is 14 even? " + checker.isEven(14));

        Function<Integer, Integer> square = n -> n * n;
        Function<Integer, Integer> plusOne = n -> n + 1;
        System.out.println("Square of 9: " + square.apply(9));
        System.out.println("(5 + 1)^2 = " + plusOne.andThen(square).apply(5));

        BiFunction<Integer, Integer, Integer> maxOf = (a, b) -> {
            if (a > b) {
                return a;
            }
            return b;
        };
        System.out.println("Max of 40 and 25: " + maxOf.apply(40, 25));
    }
}
