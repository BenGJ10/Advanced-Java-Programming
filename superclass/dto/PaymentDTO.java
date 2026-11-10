package superclass.dto;

public record PaymentDTO(double amount, String paymentMethod, boolean isCompleted) {
    // To make development easier, we can use the record class to create an immutable class.
    // We don't need to write getters, setters, or constructors. The record class automatically generates them for us.   
    // toString(), hashCode(), and equals() methods are automatically generated for us.
}
