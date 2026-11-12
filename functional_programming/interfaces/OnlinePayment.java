package functional_programming.interfaces;

@FunctionalInterface 
public interface OnlinePayment extends Payment {
    /*
     * Even though this interface extends Payment, it can still be a functional interface because
     * it inherits the single abstract method pay(int amount) from Payment.
     * Therefore, it does not declare any additional abstract methods of its own.    
     */
    void pay(int amount);
}
