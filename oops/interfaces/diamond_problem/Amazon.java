package oops.interfaces.diamond_problem;

public interface Amazon extends ECommerce, SaaSPlatform {
    @Override
    default void login() {
        System.out.println("Amazon login");
    }    

    @Override 
    default void logout() {
        System.out.println("Amazon logout");
        // Or we can call the logout method of ECommerce and SaaSPlatform interfaces
        // ECommerce.super.logout();
        // SaaSPlatform.super.logout();
    }
}
