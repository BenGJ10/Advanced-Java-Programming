package oops.inheritance.casting;

public class Dog extends Animal {
    
    @Override
    public String makeSound() {
        return "Woof!";
    }

    @Override
    public String move() {  
        return "The dog runs";
    }

    public String fetch() {
        return "The dog fetches the ball";
    }
}
