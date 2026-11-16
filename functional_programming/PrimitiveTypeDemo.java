package functional_programming;

import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntUnaryOperator;

// We can use primitive types in functional programming to improve performance and reduce memory overhead.
public class PrimitiveTypeDemo {
    public static void main(String[] args) {
        IntPredicate isEven = (n) -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));

        IntToDoubleFunction intToDouble = (n) -> (double) n;
        System.out.println("Convert 5 to double: " + intToDouble.applyAsDouble(5));

        IntConsumer printInt = (n) -> System.out.println("The number is: " + n);
        printInt.accept(10);

        IntUnaryOperator square = (n) -> n * n;
        System.out.println("The square of 6 is: " + square.applyAsInt(6));
        
        IntBinaryOperator add = (a, b) -> a + b;
        System.out.println("The sum of 3 and 5 is: " + add.applyAsInt(3, 5));

        IntSupplier randomIntSupplier = () -> (int) (Math.random() * 100);
        System.out.println("Random integer: " + randomIntSupplier.getAsInt());

    }
}
