package oops.interfaces.fundamentals;

public interface Main {
    static void main(String[] args) {
        InterfaceExample example = new InterfaceImplementation1();
        System.out.println(example.getDetails());
        System.out.println(example.getPhoneNumber());
        System.out.println(example.getInfo());
        System.out.println(InterfaceExample.getLocality());
    }
}
