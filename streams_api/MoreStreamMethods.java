package streams_api;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MoreStreamMethods {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Example of using the reduce() method to reduce the elements in the stream to a single value
        int sumOfEvenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, Integer::sum);
        System.out.println("Sum of even numbers: " + sumOfEvenNumbers);

        Optional<Integer> maxNumber = numbers.stream()
                .reduce(Integer::max);        
        maxNumber.ifPresent(max -> System.out.println("Max number: " + max));


        // Example of using the collect() method to collect the elements in the stream into a List
        List<String> departments = Arrays.asList("HR", "Finance", "Software", "Sales", "Marketing", "Operations", "Legal", "Admin", "Support", "R&D");
        List<String> filteredDepartments = departments.stream()
                .filter(word -> word.startsWith("S"))
                .collect(Collectors.toList());
        filteredDepartments.forEach(System.out::println);

        
        // Example of using collectingAndThen() to collect the elements in the stream into a List and then perform an additional operation on the result
        List<String> upperCaseDepartments = departments.stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    list.replaceAll(String::toUpperCase);
                    return list;
                }));
        upperCaseDepartments.forEach(System.out::println);
    }
}
