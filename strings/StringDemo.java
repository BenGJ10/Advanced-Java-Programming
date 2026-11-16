package strings;

public class StringDemo {
    public static void main(String[] args) {

        // intern() method -> creates a new string object in the string pool if it doesn't already exist, otherwise returns the reference to the existing string in the pool.
        String str1 = new String("Hello").intern();
        String str2 = "Hello";
        System.out.println("Is str1 == str2? " + (str1 == str2)); // true


        // Comparing Strings
        str1 = "java";
        str2 = "JAVA";
        System.out.println("\nCompare java to JAVA: " + str1.equals(str2)); // false because equals() is case-sensitive
        System.out.println("Compare java to JAVA (ignore case): " + str1.equalsIgnoreCase(str2));
        

        // String sorting comparison
        String fruit1 = "apple";
        String fruit2 = "banana";
        String fruit3 = "apple";
        
        System.out.println("\nCompare apple to banana: " + fruit1.compareTo(fruit2)); // negative value because "apple" comes before "banana"
        System.out.println("Compare banana to apple: " + fruit2.compareTo(fruit1)); // positive value because "banana" comes after "apple"
        System.out.println("Compare apple to apple: " + fruit1.compareTo(fruit3)); // 0 because both strings are equal


        // Converting to uppercase and lowercase
        // Java internally created two new string objects in the string pool for "HELLO WORLD!" and "hello world!"; because strings are immutable.
        String text = "Hello World!";
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());

        // Searching for values in a string
        String sentence = "The quick brown fox jumps over the lazy dog";
        System.out.println("\nIndex of 'fox': " + sentence.indexOf("fox")); // 16
        System.out.println("Does the sentence contain 'lazy'? " + sentence.contains("lazy")); // true
        System.out.println("Does the sentence start with 'The'? " + sentence.startsWith("The")); // true
        System.out.println("Does the sentence end with 'dog'? " + sentence.endsWith("dog")); // true

        // Pattern matching with regular expressions
        String email = "bengj10@gmail.com";
        String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        System.out.println("\nIs the email valid? " + email.matches(emailPattern)); // true

        // String splitting and joining
        String[] words = sentence.split(" ");
        System.out.print("\nWords in the sentence: ");
        for (String word : words) System.out.print(word + " ");
        System.out.println();

        String joinedSentence = String.join("-", words);
        System.out.println("Joined sentence: " + joinedSentence); // The quick brown fox jumps

        // Using the format() method to format strings
        String name = "John";
        int age = 30;
        String formattedString = String.format("My name is %s and I am %d years old.", name, age);
        System.out.println("\n" + formattedString); // My name is John and I am 30 years old.
    }
}
