package streams_api;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class StreamMethods {
    // The Stream interface provides several methods that can be used to perform various operations on streams.
    // Some of the commonly used methods are:
    // 1. forEach(): This method is used to perform an action for each element in the stream.
    // 2. map(): This method is used to transform the elements in the stream.
    // 3. flatMap(): This method is used to transform the elements in the stream into a new stream.
    // 4. filter(): This method is used to filter the elements in the stream based on a given condition.
    // 5. limit(): This method is used to limit the number of elements in the stream.
    // 6. skip(): This method is used to skip the first n elements in the stream.
    // 7. sorted(): This method is used to sort the elements in the stream.
    // 8. reduce(): This method is used to reduce the elements in the stream to a single value.
    // 9. collect(): This method is used to collect the elements in the stream into a collection.


    public static void main(String[] args) {
        List<String> employees = Arrays.asList("John", "Ben", "Jack", "Will", "Thomas");

        // Stream operations doesn't mutate the original data source. Instead, they produce a new stream with the transformed data.
        // Example of using the map() method to transform the elements in the stream.
        employees.stream()                
                .map(employee -> employee.toUpperCase())
                .map(employee -> "Mr." + employee)
                .forEach(System.out::println);
        
        // Example of using the filter() method to filter the elements in the stream based on a given condition.
        employees.stream()
                .map(employee -> employee.toUpperCase())
                .filter(employee -> employee.startsWith("J"))
                .forEach(System.out::println);  
        
        // Example of using the limit() method to limit the number of elements in the stream.        
        Stream.generate(new Random()::nextInt)
                .limit(10)
                .forEach(System.out::println);
        
        // Example of using the skip() method to skip the first n elements in the stream.
        employees.stream()
                .map(employee -> employee.toUpperCase())
                .sorted(Collections.reverseOrder())
                .skip(2)
                .forEach(System.out::println);
    }   
}
