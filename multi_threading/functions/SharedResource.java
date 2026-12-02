package multi_threading.functions;

public class SharedResource {
    private int data;
    private boolean isDataAvailable = false;

    // `synchronized` is a keyword in Java that is used to control access to a method or a block of code by multiple threads.
    // When a method is declared as synchronized, it means that only one thread can execute that method at a time for a given instance of the class. 
    // This is crucial in multi-threaded environments to prevent race conditions and ensure data consistency.


    // The produce method is synchronized to ensure that only one thread can produce data at a time.
    // It checks if data is already available, and if so, it waits until the consumer consumes the data. 
    // Once the data is produced, it sets the flag to true and notifies all waiting threads.
    public synchronized void produce(int value) {
        while (isDataAvailable) {
            try {
                // waits for the consumer to consume data if data is already available
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        data = value;
        System.out.println("Produced: " + data);
        isDataAvailable = true;
        
        // notify() wakes up one thread that is waiting on this object's monitor (in this case, the consumer thread).
        notify();
    }

    // The consume method is synchronized to ensure that only one thread can consume data at a time.
    // It checks if data is available, and if not, it waits until the producer produces the data. 
    // Once the data is consumed, it sets the flag to false and notifies all waiting threads.
    public synchronized int consume() {
        while (!isDataAvailable) {
            try {
                // waits for the producer to produce data if none is available
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        isDataAvailable = false;
        // notify() wakes up one thread that is waiting on this object's monitor (in this case, the producer thread).
        notify();
        System.out.println("Consumed: " + data);
        return data;
    }
}
