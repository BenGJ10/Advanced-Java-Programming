package oops.interfaces.diamond_problem;

public interface ECommerce {
    void login();
    
    default void logout() {
        System.out.println("ECommerce logout");
    }

    void processOrder();
}
