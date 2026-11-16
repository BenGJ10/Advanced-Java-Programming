package functional_programming;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

// Used when you want you to take any data type as input and return a value of any data type
public class FunctionDemo {
    public static void main(String[] args) {
        // A function that takes a string as input and returns its modified version (uppercase)
        Function<String, String> convertToUpperCase = (str) -> str.toUpperCase();
        List<String> strings = Arrays.asList("hello", "world", "functional", "programming", "java");
        System.out.println("Original List: " + strings);
        List<String> output = strings.stream().map(convertToUpperCase).toList();
        System.out.println("Modified List: " + output);

        System.out.println();

        // A function that takes a string as input and returns its length
        Function<String, Integer> getStringLength = (str) -> str.length();
        List<String> stringList = Arrays.asList("Hello", "World", "Functional", "Programming", "Java");
        for(String str: stringList){
            System.out.println("Length of \"" + str + "\" is: " + getStringLength.apply(str));
        }

        System.out.println();

        // .identity() method returns a function that always returns its input argument
        Function<String, String> identityFunction = Function.identity();
        List<String> identityList = Arrays.asList("Hello", "World", "Functional", "Programming", "Java");
        for(String str: identityList){
            System.out.println("Identity of \"" + str + "\" is: " + identityFunction.apply(str));
        }

        System.out.println();
        
        // It has two default methods: andThen() and compose()
        // andThen() method returns a composed function that first applies this function to its input, and then applies the after function to the result
        // compose() method returns a composed function that first applies the before function to its input, and then applies this function to the result
        Function<Integer, Integer> multiplyBy2 = (number) -> number * 2;
        Function<Integer, Integer> add10 = (number) -> number + 10;

        System.out.println("Multiply by 2 and then add 10: " + multiplyBy2.andThen(add10).apply(5)); // Output: 20
        System.out.println("Add 10 and then multiply by 2: " + multiplyBy2.compose(add10).apply(5)); // Output: 30
    }
}
