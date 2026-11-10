package superclass.entity;

import java.time.LocalDate;
import java.util.UUID;

public class BillDetails {
    String billNumber;
    String billDate;

    public BillDetails() {
        this.billNumber = UUID.randomUUID().toString();
        this.billDate = LocalDate.now().toString();
    }    

    public String getBillNumber() {
        return billNumber;
    }

    public String getBillDate() {
        return billDate;
    }

    // This method is used to create a deep copy of the BillDetails object.
    @Override 
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
