package functional_programming;

import functional_programming.interfaces.Payment;

public class LambdaDemo {
    public static void main(String[] args) {        
        // Approach 1: Using a lambda expression to implement the Payment interface
        Payment payment = (amount) -> System.out.println("Paying: Rs." + amount);
        processPayment(payment, 1000);

        // Approach 2: Using a lambda expression to implement the Payment interface
        processPayment((amount) -> System.out.println("Paying: Rs." + amount), 2000);

        // Approach 3: Using a lambda expression to implement the Payment interface; multi-line lambda expression
        processPayment((amount) -> {
            System.out.println("Paying: Rs." + amount);
            System.out.println("Don't quit the payment process, please wait for a while...");
        }, 3000);
    }

    static void processPayment(Payment payment, int amount) {
        payment.pay(amount);
        payment.printPaymentDetails(amount);        
    }
}
