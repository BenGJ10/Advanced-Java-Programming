package functional_programming;

import java.util.Scanner;

import functional_programming.interfaces.ArithmeticOperation;

public class SimpleCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)){
            System.out.print("Enter first number: ");
            int num1 = scanner.nextInt();
            System.out.print("Enter second number: ");
            int num2 = scanner.nextInt();

            ArithmeticOperation addition = (a, b) -> a + b;
            ArithmeticOperation subtraction = (a, b) -> a - b;
            ArithmeticOperation multiplication = (a, b) -> a * b;
            ArithmeticOperation division = (a, b) -> {
                if (b == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                return a / b;
            };

            System.out.println("Addition: " + addition.operate(num1, num2));
            System.out.println("Subtraction: " + subtraction.operate(num1, num2));
            System.out.println("Multiplication: " + multiplication.operate(num1, num2));
            System.out.println("Division: " + division.operate(num1, num2));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }    
    }
}
