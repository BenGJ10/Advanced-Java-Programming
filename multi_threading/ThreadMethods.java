package multi_threading;

import multi_threading.functions.PriorityThread;

public class ThreadMethods {
    public static void main(String[] args) throws InterruptedException {
        
        // The main thread is the thread that is created by the Java Virtual Machine (JVM) when a Java program starts. 
        // It is responsible for executing the main method of the program. In this code, we are demonstrating some basic methods of the Thread class in Java.
        Thread currentThread = Thread.currentThread();
        System.out.println("Current thread name is: " + currentThread.getName() + " and its ID is: " + currentThread.threadId());

        Thread t1 = new Thread();
        Thread t2 = new Thread();
        Thread t3 = new Thread();

        // Setting names for the threads to make it easier to identify them in the output.
        t3.setName("DemoThread");

        System.out.println("Thread 1 name is: " + t1.getName() + " and its ID is: " + t1.threadId());
        System.out.println("Thread 2 name is: " + t2.getName() + " and its ID is: " + t2.threadId());
        System.out.println("Thread 3 name is: " + t3.getName() + " and its ID is: " + t3.threadId());

        System.out.println("\nStarting the threads...\n");
        long startTime = System.currentTimeMillis();
        for(int i = 0; i < 5; i++){
            System.out.println("Hello from the main thread! Iteration: " + (i + 1));            
            // The sleep method is used to pause the execution of the current thread for a specified amount of time.
            Thread.sleep(1000);
            
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Total time taken: " + (endTime - startTime) + " ms");


        // ThreadPriority Demo
        // In Java, each thread has a priority that helps the thread scheduler decide when each thread should run.
        // The priority of a thread can be set using the setPriority() method, and it can be retrieved using the getPriority() method. 
        // The priority is an integer value between Thread.MIN_PRIORITY (1) and Thread.MAX_PRIORITY (10), with Thread.NORM_PRIORITY (5) being the default priority.
        System.out.println("\nThread Priority Demo:");
        Thread thread1 = new Thread(new PriorityThread("Thread 1"));
        Thread thread2 = new Thread(new PriorityThread("Thread 2"));
        Thread thread3 = new Thread(new PriorityThread("Thread 3"));

        thread1.setPriority(Thread.MIN_PRIORITY); // Setting the priority of thread1 to the minimum value (1)
        thread2.setPriority(Thread.NORM_PRIORITY); // Setting the priority of thread2 to the normal value (5)
        thread3.setPriority(Thread.MAX_PRIORITY); // Setting the priority of thread3 to the maximum value (10)

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
