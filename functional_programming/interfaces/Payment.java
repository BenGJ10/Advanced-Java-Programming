package functional_programming.interfaces;

@FunctionalInterface
public interface Payment {
    void pay(int amount);

    // We can also default and static methods in a functional interface, which do not count as abstract methods.
    default void printPaymentDetails(int amount) {
        System.out.println("Payment details: [Amount: Rs." + amount + "] paid successfully.");
    }

    static void printPaymentMethod() {
        System.out.println("Payment method: Online Payment");
    }

}
