package functional_programming;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

// Used when you want to test a condition on an object and return a boolean value
public class PredicateDemo {
    public static void main(String[] args) {
        // Predicate to check if a number is even
        Predicate<Integer> isEven = (number) -> number % 2 == 0;
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        for(int number: numbers){
            if(isEven.negate().test(number)){
                System.out.println(number + " is odd.");
            } else if (isEven.test(number)){
                System.out.println(number + " is even.");
            }
        }
        

        // Predicate to check if a string is of a certain length
        Predicate<String> isLengthGreaterThan5 = (str) -> str.length() > 5;
        
        List<String> strings = Arrays.asList("Hello", "World", "Functional", "Programming", "Java");
        for(String str: strings){
            if(isLengthGreaterThan5.test(str)){
                System.out.println(str + " is longer than 5 characters.");
            } else {
                System.out.println(str + " is not longer than 5 characters.");
            }
        }

        // Predicate to check if a number is positive
        Predicate<Integer> isPositive = (number) -> number > 0;
        List<Integer> mixedNumbers = Arrays.asList(-10, -5, 0, 5, 10);
        for(int number: mixedNumbers){
            if(isPositive.and(isEven).test(number)){
                System.out.println(number + " is positive and even.");
            } else if(isPositive.test(number)){
                System.out.println(number + " is positive but not even.");
            } else {
                System.out.println(number + " is not positive but is even.");
            }
        }
    }    
}
