package superclass;

import superclass.entity.Payment;

public class CloneVariations {
    
    public static void main(String[] args) throws CloneNotSupportedException {
        Payment payment1 = new Payment(100, "Credit Card", true);
        Payment payment2 = (Payment) payment1.clone();

        System.out.println("Checking if the two Payment objects are the same instance: " + (payment1 == payment2));
        
        // `Shallow Cloning`: Creates a new object but does not clone the objects referenced by the original object.
        // This will output true because the BillDetails object is not cloned, and both payment1 and payment2 reference the same BillDetails object.
        System.out.println("Checking if the BillDetails objects are the same instance: " + (payment1.getBillDetails() == payment2.getBillDetails()));
    

        // `Deep Cloning`: Creates a new object and also clones the objects referenced by the original object.
        // In this case, we would need to implement a deep clone method in the Payment class to ensure that the BillDetails object is also cloned. The current implementation of clone() in Payment class does not perform deep cloning, so the BillDetails object will be the same instance in both payment1 and payment2.
        // This will output false because the BillDetails object is cloned, and payment1 and payment2 reference different BillDetails objects.
        System.out.println("Checking if the BillDetails objects are the same instance: " + (payment1.getBillDetails() == payment2.getBillDetails()));

    }
}
