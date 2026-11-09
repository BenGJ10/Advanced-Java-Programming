package inputs;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class NumericalOps {
    public static void main(String[] args) throws IOException {
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(reader);
        System.out.println("Enter a number: ");
        
        String input = bf.readLine();
        if(input == null || input.isEmpty()) {
            System.out.println("No input provided.");
            bf.close();
            return;
        }
        
        if(input.matches(".*[a-zA-Z]+.*")) {
            System.out.println("Invalid input. Please enter a valid number.");
            bf.close();
            return;
        }
        
        int number = Integer.parseInt(input);

        if(number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }

        if (isPrime(number)) {
            System.out.println(number + " is prime.");
        } else {
            System.out.println(number + " is not prime.");
        }

        bf.close();
    }

    private static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
