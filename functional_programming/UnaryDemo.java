package functional_programming;

import java.util.function.UnaryOperator;

// UnaryOperator is a functional interface that takes a single argument and returns a result of the same type. It is a specialization of Function for the case where the input and output types are the same.
public class UnaryDemo {
    public static void main(String[] args) {
        UnaryOperator<Integer> u = (n) -> n * n;
        System.out.println("Square of 5 is: " + u.apply(5));

        UnaryOperator<String> u2 = (s) -> s.toUpperCase();
        System.out.println("Uppercase of 'hello' is: " + u2.apply("hello"));
    }   
}
