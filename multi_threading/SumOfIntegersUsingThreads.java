package multi_threading;

import multi_threading.functions.SumUsingThreads;

public class SumOfIntegersUsingThreads {
    public static void main(String[] args) {
        /*
         * This program calculates the sum of all integers from 0 to Integer.MAX_VALUE using multiple threads.
         * It measures the time taken to perform the calculation and prints the result along with the time taken.
         */
        
        long startTime = System.currentTimeMillis();        
        long sum = 0;
        
        SumUsingThreads thread1 = new SumUsingThreads(0, Integer.MAX_VALUE / 2);
        SumUsingThreads thread2 = new SumUsingThreads(Integer.MAX_VALUE / 2 + 1, Integer.MAX_VALUE);
        thread1.start();
        thread2.start();

        // If we don't wait for the threads to finish, we might get an incorrect sum because the main thread could finish before the worker threads complete their execution.
        // Use a try catch block to handle InterruptedException when calling join() on the threads.
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sum = thread1.getSum() + thread2.getSum();

        System.out.println("Sum of integers from 0 to " + (Integer.MAX_VALUE) + " is: " + sum);
        
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken to calculate the sum: " + (endTime - startTime) + " milliseconds");
        // The total time is around 300 milliseconds on my machine. The time taken may vary based on the machine's performance and current load.
    }
}
