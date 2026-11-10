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

        // Record Class methods
        Class recordClass = paymentDTO.getClass();
        System.out.println("Record Class Name: " + recordClass.getName());

        // We can use RecordClassComponents to get the components of the record class.
        var recordComponents = recordClass.getRecordComponents();
        System.out.println("Record Class Components: ");
        for (var component : recordComponents) {
            System.out.println("Component Name: " + component.getName());
        }
    }
}
