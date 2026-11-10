package superclass;

import java.util.List;

public class VarDemo {
    public static void main(String[] args) {
        // Using var to declare a variable
        var message = "Hello, World!";
        System.out.println(message);

        // Using var with a collection
        var numbers = List.of(1, 2, 3, 4, 5);
        System.out.println(numbers);

        /*
        * We cannot use var for class fields, method parameters, or return types. 
        * It can only be used for local variables with an initializer. 
        */

    }
}
