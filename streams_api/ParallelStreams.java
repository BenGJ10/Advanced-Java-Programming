package streams_api;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ParallelStreams {
    public static void main(String[] args) {
        Stream<Integer> stream = Stream.iterate(1, n -> n + 1).limit(100).parallel();
        long startTime = System.currentTimeMillis();
        System.out.println(stream.map(num -> {
            try{
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return num * 2;
        }).collect(Collectors.toList()));
        long endTime = System.currentTimeMillis();
        
        System.out.println("Time taken: " + (endTime - startTime) + " ms");

        // Without parallel() the time taken was: 1215 ms
        // With parallel() the time taken was: 162 ms
    }
}
