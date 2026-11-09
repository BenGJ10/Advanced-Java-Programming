package oops.polymorphism;

public class Ben extends Person {
    
    public Ben(){
        super("Ben", "coding");
    }

    @Override
    public void doActivity() {
        super.doActivity();
        System.out.println("Ben is doing something different!");
    }
    
}
