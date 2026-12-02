package multi_threading;

public class SumOfIntegers {
    public static void main(String[] args) {
        /*
         * This program calculates the sum of all integers from 0 to Integer.MAX_VALUE without using multiple threads.
         * It measures the time taken to perform the calculation and prints the result along with the time taken.
         */
        long startTime = System.currentTimeMillis();
        
        long sum = 0;
        for (long i = 0; i <= Integer.MAX_VALUE; i++) {
            sum += i;
        }

        System.out.println("Sum of integers from 0 to " + (Integer.MAX_VALUE) + " is: " + sum);
        
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken to calculate the sum: " + (endTime - startTime) + " milliseconds");
        // The total time is around 700 milliseconds on my machine. The time taken may vary based on the machine's performance and current load.
    }
}
