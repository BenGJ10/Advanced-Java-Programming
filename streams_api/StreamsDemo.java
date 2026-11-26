package streams_api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String[] args) {
        List<String> departments = Arrays.asList("HR", "Finance", "IT", "Marketing", "Sales");

        // Using streams to print all department names
        // All the elements in a normal stream are processed sequentially, one after the other.
        Stream<String> departmentStream = departments.stream();
        departmentStream.forEach(System.out::println);

        // To invoke the stream in parallel, we can use the parallelStream() method. 
        // This allows multiple threads to process the elements concurrently.
        // WATCH OUT for the order of execution, as the output may not be in the same order as the input list.
        Stream<String> parallelDepartmentStream = departments.parallelStream();
        parallelDepartmentStream.forEach(System.out::println);

        
        // Using streams to print all payment types
        // The sorted() method is used to sort the elements in the stream.
        String[] paymentTypes = {"Credit Card", "Debit Card", "PayPal", "Bank Transfer"};
        Stream<String> paymentTypeStream = Arrays.stream(paymentTypes);
        paymentTypeStream.sorted().forEach(System.out::println);


        // To get a empty stream, we can use the Stream.empty() method. This is useful when we want to create a stream that has no elements.
        Stream<String> emptyStream = Stream.empty();


        // To print an infinite stream, we can use the Stream.generate() method.
        // This method takes a Supplier functional interface as an argument and generates an infinite stream of elements.
        // Stream.generate(new Random()::nextInt).forEach(System.out::println);

    }
}
