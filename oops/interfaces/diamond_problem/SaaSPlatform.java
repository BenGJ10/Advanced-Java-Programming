package oops.interfaces.diamond_problem;

public interface SaaSPlatform {
    void login();

    default void logout() {
        System.out.println("SaaSPlatform logout");
    }

    void deployApplication();
}
