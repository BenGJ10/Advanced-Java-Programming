package functional_programming;

import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;

// BiFunctional interfaces accept two arguments and produce a result. 
// It is a functional interface that represents a function that takes two arguments of types T and U, and returns a result of type R.
public class BiFunctionalDemo {
    public static void main(String[] args) {
        BiPredicate<Integer, Integer> isSumEven = (num1, num2) -> (num1 + num2) % 2 == 0;
        System.out.println("Is the sum of 3 and 5 even? " + isSumEven.test(3, 5));

        BinaryOperator<Double> calculatePower = (base, exponent) -> Math.pow(base, exponent);
        System.out.println("2 raised to the power of 3 is: " + calculatePower.apply(2.0, 3.0));

        BiConsumer<String, Integer> printNameAndAge = (name, age) -> System.out.println("Yo soy " + name + " y tengo " + age + " años.");
        printNameAndAge.accept("Pedri", 23);

        BinaryOperator<Integer> maxOfTwoNumbers = BinaryOperator.maxBy((num1, num2) -> Integer.compare(num1, num2));
        System.out.println("The maximum of 10 and 20 is: " + maxOfTwoNumbers.apply(10, 20));

        BinaryOperator<Integer> minOfTwoNumbers = BinaryOperator.minBy((num1, num2) -> Integer.compare(num1, num2));
        System.out.println("The minimum of 10 and 20 is: " + minOfTwoNumbers.apply(10, 20));
    }
}
