package oops.interfaces.java8;

public interface LatestInterface {
    
    String getLatestData();

    int getLatestCount();

    // Private method -> strictly for internal use within the interface
    private void logInfo(String info) {
        System.out.println("Logging info: " + info);
    }

    // Default method
    default void getLatestInfo() {
        logInfo("Fetching latest info");
        System.out.println("Default implementation of getLatestInfo");
    }

    // Static method -> can be called without an instance of the interface
    static void displayStaticInfo() {
        System.out.println("Static method in LatestInterface");
    }
}
