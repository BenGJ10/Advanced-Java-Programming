package oops.interfaces.fundamentals;

public class InterfaceImplementation1 implements InterfaceExample {

    @Override
    public String getDetails() {
        return "This is an implementation of the getDetails method.";
    }

    @Override
    public int getPhoneNumber() {
        return 1234567890;
    }
    
    @Override 
    public String getInfo() {
        return "This is an overridden default method in the implementation class.";
    }
}
