package oops.interfaces.java8;

public class LIImplementation implements LatestInterface {
    
    @Override
    public String getLatestData() {
        return "Latest data from LIImplementation";
    }

    @Override
    public int getLatestCount() {
        return 42;
    }   

    // Overriding the default method from LatestInterface
    @Override 
    // We cannot use `default` keyword here because this is an implementation class, not an interface
    public void getLatestInfo() {
        System.out.println("Overridden implementation of getLatestInfo in LIImplementation");
    }    

}
