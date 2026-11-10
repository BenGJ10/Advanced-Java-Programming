package superclass.entity;

import java.util.Objects;

public class Payment implements Cloneable {
    
    int amount;
    String paymentMethod;
    boolean transactionStatus;
    BillDetails billDetails;

    public Payment(){
        this.amount = 0;
        this.paymentMethod = "N/A";
        this.transactionStatus = false;
        this.billDetails = new BillDetails();
    }

    public Payment(int amount, String paymentMethod, boolean transactionStatus) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionStatus = transactionStatus;
        this.billDetails = new BillDetails();
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public BillDetails getBillDetails() {
        return billDetails;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }    

    @Override 
    public int hashCode() {
        return Objects.hash(this.amount, this.paymentMethod, this.transactionStatus,
            this.billDetails);
    }

    @Override 
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || this.getClass() != obj.getClass()) return false;
        
        Payment payment = (Payment) obj;
        return this.amount == payment.amount &&
               Objects.equals(this.paymentMethod, payment.paymentMethod) &&
               this.transactionStatus == payment.transactionStatus
               && Objects.equals(this.billDetails, payment.billDetails);

    }

    @Override
    public String toString() {
        return "Payment{" +
                "amount=" + amount +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", transactionStatus=" + transactionStatus +
                '}';
    }
    
    @Override 
    public Object clone() throws CloneNotSupportedException {
        Payment clonedPayment = (Payment) super.clone();
        
        // Deep Cloning: Creates a new object and also clones the objects referenced by the original object.
        clonedPayment.billDetails = (BillDetails) this.billDetails.clone();
        return clonedPayment;
    }
}
