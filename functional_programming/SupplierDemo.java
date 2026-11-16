package functional_programming;

import java.time.LocalDate;
import java.util.function.Supplier;

// Supplier is a functional interface that represents a supplier of results. 
// It has a single abstract method get() that takes no arguments and returns a result of type T.
public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<Integer> getCurrentYear = () -> LocalDate.now().getYear();
        Supplier<String> getCurrentDay = () -> LocalDate.now().getDayOfWeek().name();
        System.out.println("Current Year: " + getCurrentYear.get());
        System.out.println("Current Day: " + getCurrentDay.get());
    }
}
