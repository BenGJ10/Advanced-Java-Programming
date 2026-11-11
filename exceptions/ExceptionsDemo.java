package exceptions;

import java.util.Scanner;
import java.util.logging.Logger;

public class ExceptionsDemo {

    private static Logger logger = Logger.getLogger(ExceptionsDemo.class.getName());
    public static void main(String[] args) {
        // ArrayIndexOutOfBoundsException
        try {
            int[] arr = new int[]{1,2,3,4,5,6,7};
            System.out.println(arr[1]);  // This will print 2
            System.out.println(arr[10]); // This will throw ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            logger.severe("ArrayIndexOutOfBoundsException caught: " + e.getMessage());
        } catch (Exception e) {
            logger.severe("Exception caught: " + e.getMessage());
        } finally {
            logger.info("Finally block executed.");
        }

        // try block can be made without catch or finally block.. using try with resources
        try (Scanner scanner = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println("You entered: " + number);
        }            
    }
}
