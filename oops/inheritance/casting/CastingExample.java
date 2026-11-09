package oops.inheritance.casting;

public class CastingExample {
    public static void main(String[] args) {

        // Example of upcasting
        Animal myDog = new Dog();
        myDog.makeSound(); // Output: Woof!
        myDog.move();      // Output: The dog runs
        // myDog.fetch();  Compile-time error: fetch() is not defined in Animal class

        // Example of downcasting
        if (myDog instanceof Dog specificDog) {
            // Dog specificDog = (Dog) myDog; // Downcasting old way
            specificDog.fetch(); // Output: The dog fetches the ball
        } else {
            System.out.println("The object is not an instance of Dog");
        }

    }
}
