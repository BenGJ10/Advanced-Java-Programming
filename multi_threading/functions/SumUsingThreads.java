package multi_threading.functions;

public class SumUsingThreads extends Thread {
    private int startIdx;
    private int endIdx;
    private long sum;

    public SumUsingThreads(int startIdx, int endIdx) {
        this.startIdx = startIdx;
        this.endIdx = endIdx;
    }

    @Override 
    public void run() {
        for(long i = startIdx; i <= endIdx; i++) {
            sum += i;
        }
    }
    
    public long getSum() {
        return sum;
    }
}
