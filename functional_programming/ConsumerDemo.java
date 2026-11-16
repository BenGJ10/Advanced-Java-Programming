package functional_programming;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

// A consumer is a functional interface that takes a single argument and returns no result.
//  It is used to perform operations on the given argument without returning any value.
public class ConsumerDemo {
    public static void main(String[] args) {

        // Consumer that takes a String and prints it to the console
        Consumer<String> consumeAndDisplay = (str) -> System.out.println(str);
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        for(String name : names) consumeAndDisplay.accept(name);

        // Consumer that takes an Integer and prints its square to the console
        Consumer<Integer> consumeAndSquare = (n) -> System.out.println(n * n);
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.forEach(consumeAndSquare);
    } 
}
