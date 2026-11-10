package superclass;

import superclass.entity.Payment;

public class OverridenDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        Payment payment1 = new Payment(100, "Credit Card", true);
        Payment payment2 = new Payment(100, "Credit Card", true);

        System.out.println(payment1);
        System.out.println(payment2);

        System.out.println("Hash Code of payment1: " + payment1.hashCode());
        System.out.println("Hash Code of payment2: " + payment2.hashCode());
        
        System.out.println("payment1 equals payment2: " + payment1.equals(payment2));

        Payment payment3 = (Payment) payment1.clone();
        System.out.println("\nCloned Payment: " + payment3);
        payment3.setPaymentMethod("Paytm");
        System.out.println("After modifying the cloned payment method:");
        System.out.println("Original Payment: " + payment1);
        System.out.println("Modified Cloned Payment: " + payment3);
        
    }
}
