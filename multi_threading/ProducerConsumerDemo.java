package multi_threading;

import multi_threading.functions.SharedResource;

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        // Producer -> should wait till consumer consumes the data
        // Consumer -> should wait till producer produces the data

        SharedResource sharedResource = new SharedResource();

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                sharedResource.produce(i);
                try {
                    Thread.sleep(500); // Simulate time taken to produce data
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                sharedResource.consume();
                try {
                    Thread.sleep(500); // Simulate time taken to consume data
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        consumer.start();
    }
}
