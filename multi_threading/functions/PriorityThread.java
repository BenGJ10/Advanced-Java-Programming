package multi_threading.functions;

public class PriorityThread implements Runnable{
    private final String name;

    public PriorityThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for(int i = 1; i <= 5; i++){
            System.out.println("Thread " + name + " is running. Iteration: " + i);
            try {
                // Sleep for a short duration to simulate some work being done by the thread.
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
