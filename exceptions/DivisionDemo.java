package exceptions;

import java.util.Scanner;

public class DivisionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Division division = new Division();
        
        try {
            String num1, num2;
            System.out.print("Enter the first number: ");
            num1 = scanner.nextLine();
            System.out.print("Enter the second number: ");
            num2 = scanner.nextLine();
            
            double result = division.divide(num1, num2);
            System.out.println("The result is: " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
        } finally {
            scanner.close();
        }
    }   
}
