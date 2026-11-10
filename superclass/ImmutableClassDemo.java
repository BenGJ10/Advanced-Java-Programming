package superclass;

import superclass.dto.PaymentDTO;

public class ImmutableClassDemo {
    public static void main(String[] args) {
        // To make development easier, we can use the record class to create an immutable class.
        // We don't need to write getters, setters, or constructors. The record class automatically generates them for us.
        
        PaymentDTO paymentDTO = new PaymentDTO(100.0, "Credit Card", true);
        System.out.println("Payment Amount: " + paymentDTO.amount());
        System.out.println("Payment Method: " + paymentDTO.paymentMethod());
        System.out.println("Is Payment Completed: " + paymentDTO.isCompleted());
    }
}
