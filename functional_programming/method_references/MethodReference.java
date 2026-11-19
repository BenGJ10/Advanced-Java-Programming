package functional_programming.method_references;

import java.util.List;

public class MethodReference {
    public static void main(String[] args) {
        // We don't need to create a lambda expression to call the performAddition method if it is already defined.
        //  We can use a method reference instead.
        ArithmeticOperation methodReference = MethodReference::performAddition;
        methodReference.performOperation(10, 20);

        // We can also use a instance method reference to call the performSubtraction method.
        MethodReference methodReferenceInstance = new MethodReference();
        methodReference = methodReferenceInstance::performSubtraction;
        methodReference.performOperation(30, 15);


        // Example of Class Method Reference
        var players = List.of("Messi", "Ronaldo", "Neymar", "Mbappe");
        
        // Using a lambda expression to print the players (consumer)
        players.forEach(player -> System.out.println(player));

        // As we have a method that matches the signature of the Consumer interface, we can use a method reference instead of a lambda expression.
        players.forEach(System.out::println);
    }


    // A method developed before Java 8, which can be used as a method reference
    public static int performAddition(int a, int b){
        System.out.println("Performing addition of " + a + " and " + b);
        System.out.println("Addition result: " + (a + b));
        return a + b;
    }

    public int performSubtraction(int a, int b){
        System.out.println("Performing subtraction of " + a + " and " + b);
        System.out.println("Subtraction result: " + (a - b));
        return a - b;
    }
}
